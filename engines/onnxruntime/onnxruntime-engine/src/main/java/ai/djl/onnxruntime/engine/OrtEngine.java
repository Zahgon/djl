/*
 * Copyright 2020 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.onnxruntime.engine;

import ai.djl.Device;
import ai.djl.Model;
import ai.djl.engine.Engine;
import ai.djl.engine.StandardCapabilities;
import ai.djl.ndarray.NDManager;
import ai.onnxruntime.OrtEnvironment;
import ai.onnxruntime.OrtException;
import ai.onnxruntime.OrtLoggingLevel;
import ai.onnxruntime.OrtSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The {@code OrtEngine} is an implementation of the {@link Engine} based on the <a
 * href="https://microsoft.github.io/onnxruntime/">ONNX Runtime Deep Learning Library</a>.
 *
 * <p>To get an instance of the {@code OrtEngine} when it is not the default Engine, call {@link
 * Engine#getEngine(String)} with the Engine name "OnnxRuntime".
 */
public final class OrtEngine extends Engine {

    private static final Logger logger = LoggerFactory.getLogger(OrtEngine.class);

    public static final String ENGINE_NAME = "OnnxRuntime";

    static final int RANK = 10;

    private OrtEnvironment env;

    private Engine alternativeEngine;

    private boolean initialized;

    private OrtEngine() {
        // init OrtRuntime
        OrtEnvironment.ThreadingOptions options = new OrtEnvironment.ThreadingOptions();
        try {
            Integer interOpThreads = Integer.getInteger("ai.djl.onnxruntime.num_interop_threads");
            Integer intraOpsThreads = Integer.getInteger("ai.djl.onnxruntime.num_threads");
            if (interOpThreads != null) {
                options.setGlobalInterOpNumThreads(interOpThreads);
            }
            if (intraOpsThreads != null) {
                options.setGlobalIntraOpNumThreads(intraOpsThreads);
            }
            OrtLoggingLevel logging = OrtLoggingLevel.ORT_LOGGING_LEVEL_WARNING;
            String name = OrtEnvironment.DEFAULT_NAME;
            this.env = OrtEnvironment.getEnvironment(logging, name, options);
        } catch (OrtException e) {
            options.close();
            throw new AssertionError("Failed to config OrtEnvironment", e);
        }
    }

    static Engine newInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    OrtEnvironment getEnv() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Engine getAlternativeEngine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getEngineName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getRank() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasCapability(String capability) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Model newModel(String name, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDManager newBaseManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDManager newBaseManager(Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
