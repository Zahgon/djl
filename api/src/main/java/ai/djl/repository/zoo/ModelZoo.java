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
package ai.djl.repository.zoo;

import ai.djl.Application;
import ai.djl.MalformedModelException;
import ai.djl.repository.MRL;
import ai.djl.repository.Repository;
import ai.djl.util.ClassLoaderUtils;
import ai.djl.util.JsonUtils;
import ai.djl.util.Utils;
import com.google.gson.reflect.TypeToken;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.GZIPInputStream;

/**
 * An interface represents a collection of models.
 */
public abstract class ModelZoo {

    public static final URI DJL_REPO_URL = URI.create(Utils.getEnvOrSystemProperty("DJL_REPO_URL", "https://mlrepo.djl.ai/"));

    private static final Logger logger = LoggerFactory.getLogger(ModelZoo.class);

    private static final Map<String, ModelZoo> MODEL_ZOO_MAP = new ConcurrentHashMap<>();

    private static final long ONE_DAY = Duration.ofDays(1).toMillis();

    private static ModelZooResolver resolver;

    private Map<String, ModelLoader> modelLoaders = new ConcurrentHashMap<>();

    static {
        ServiceLoader<ZooProvider> providers = ServiceLoader.load(ZooProvider.class);
        for (ZooProvider provider : providers) {
            registerModelZoo(provider);
        }
    }

    /**
     * Returns the global unique identifier of the {@code ModelZoo}.
     *
     * <p>We recommend to use reverse DNS name as your model zoo group ID to make sure it's not
     * conflict with other ModelZoos.
     *
     * @return the global unique identifier of the {@code ModelZoo}
     */
    public abstract String getGroupId();

    public Collection<ModelLoader> getModelLoaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelLoader getModelLoader(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns all supported engine names.
     *
     * @return all supported engine names
     */
    public abstract Set<String> getSupportedEngines();

    protected final void addModel(MRL mrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void addModel(ModelLoader loader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setModelZooResolver(ModelZooResolver resolver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void registerModelZoo(ZooProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Collection<ModelZoo> listModelZoo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ModelZoo getModelZoo(String groupId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean hasModelZoo(String groupId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <I, O> ZooModel<I, O> loadModel(Criteria<I, O> criteria) throws IOException, ModelNotFoundException, MalformedModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<Application, List<MRL>> listModels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<Application, List<MRL>> listModels(Criteria<?, ?> criteria) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Map<String, Map<String, Object>> listModels(Repository repo, Application app) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
