/*
 * Copyright 2019 Amazon.com, Inc. or its affiliates. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"). You may not use this file except in compliance
 * with the License. A copy of the License is located at
 *
 * http://aws.amazon.com/apache2.0/
 *
 * or in the "license" file accompanying this file. This file is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES
 * OR CONDITIONS OF ANY KIND, either express or implied. See the License for the specific language governing permissions
 * and limitations under the License.
 */
package ai.djl.engine;

import ai.djl.Device;
import ai.djl.Model;
import ai.djl.ndarray.NDManager;
import ai.djl.nn.SymbolBlock;
import ai.djl.training.GradientCollector;
import ai.djl.training.LocalParameterServer;
import ai.djl.training.ParameterServer;
import ai.djl.training.optimizer.Optimizer;
import ai.djl.util.Ec2Utils;
import ai.djl.util.RandomUtils;
import ai.djl.util.Utils;
import ai.djl.util.cuda.CudaUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.io.InputStream;
import java.lang.management.MemoryUsage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.Properties;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/**
 * The {@code Engine} interface is the base of the provided implementation for DJL.
 *
 * <p>Any engine-specific functionality should be provided through this class. In general, it should
 * contain methods to detect information about the usable machine hardware and to create a new
 * {@link NDManager} and {@link Model}.
 *
 * @see <a href="https://docs.djl.ai/master/docs/engine.html">Engine Guide</a>
 * @see EngineProvider
 * @see <a href="https://docs.djl.ai/master/docs/development/cache_management.html">The guide on
 *     resource and engine caching</a>
 */
public abstract class Engine {

    private static final Logger logger = LoggerFactory.getLogger(Engine.class);

    private static final Map<String, EngineProvider> ALL_ENGINES = new ConcurrentHashMap<>();

    private static final String DEFAULT_ENGINE = initEngine();

    private static final Pattern PATTERN = Pattern.compile("KEY|TOKEN|PASSWORD", Pattern.CASE_INSENSITIVE);

    private Device defaultDevice;

    // use object to check if it's set
    private Integer seed;

    private static synchronized String initEngine() {
        ServiceLoader<EngineProvider> loaders = ServiceLoader.load(EngineProvider.class);
        for (EngineProvider provider : loaders) {
            registerEngine(provider);
        }
        if (ALL_ENGINES.isEmpty()) {
            logger.debug("No engine found from EngineProvider");
            return null;
        }
        String def = System.getProperty("ai.djl.default_engine");
        String defaultEngine = Utils.getenv("DJL_DEFAULT_ENGINE", def);
        boolean aarch64 = "aarch64".equals(System.getProperty("os.arch"));
        if (defaultEngine == null || defaultEngine.isEmpty()) {
            int rank = Integer.MAX_VALUE;
            for (EngineProvider provider : ALL_ENGINES.values()) {
                if (aarch64 && "MXNet".equals(provider.getEngineName())) {
                    // exclude MXNet on aarch64 machine
                    continue;
                }
                if (provider.getEngineRank() < rank) {
                    defaultEngine = provider.getEngineName();
                    rank = provider.getEngineRank();
                }
            }
        } else if (!ALL_ENGINES.containsKey(defaultEngine)) {
            throw new EngineException("Unknown default engine: " + defaultEngine);
        }
        logger.debug("Found default engine: {}", defaultEngine);
        Ec2Utils.callHome(defaultEngine);
        return defaultEngine;
    }

    /**
     * Returns the alternative {@code engine} if available.
     *
     * @return the alternative {@code engine}
     */
    public abstract Engine getAlternativeEngine();

    /**
     * Returns the name of the Engine.
     *
     * @return the name of the engine
     */
    public abstract String getEngineName();

    /**
     * Return the rank of the {@code Engine}.
     *
     * @return the rank of the engine
     */
    public abstract int getRank();

    public static String getDefaultEngineName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Engine getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean hasEngine(String engineName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void registerEngine(EngineProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Set<String> getAllEngines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Engine getEngine(String engineName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the version of the deep learning engine.
     *
     * @return the version number of the deep learning engine
     */
    public abstract String getVersion();

    /**
     * Returns whether the engine has the specified capability.
     *
     * @param capability the capability to retrieve
     * @return {@code true} if the engine has the specified capability
     */
    public abstract boolean hasCapability(String capability);

    public Device defaultDevice() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Device[] getDevices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Device[] getDevices(int maxGpus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getGpuCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SymbolBlock newSymbolBlock(NDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Constructs a new model.
     *
     * @param name the model name
     * @param device the device that the model will be loaded onto
     * @return a new Model instance using the network defined in block
     */
    public abstract Model newModel(String name, Device device);

    /**
     * Creates a new top-level {@link NDManager}.
     *
     * <p>{@code NDManager} will inherit default {@link Device}.
     *
     * @return a new top-level {@code NDManager}
     */
    public abstract NDManager newBaseManager();

    /**
     * Creates a new top-level {@link NDManager} with specified {@link Device}.
     *
     * @param device the default {@link Device}
     * @return a new top-level {@code NDManager}
     */
    public abstract NDManager newBaseManager(Device device);

    public GradientCollector newGradientCollector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParameterServer newParameterServer(Optimizer optimizer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRandomSeed(int seed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getSeed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getDjlVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("PMD.SystemPrintln")
    public static void debugEnvironment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void print(String key, Object value) {
        if (PATTERN.matcher(key).find()) {
            value = "*********";
        }
        // NOPMD
        System.out.println(key + ": " + value);
    }
}
