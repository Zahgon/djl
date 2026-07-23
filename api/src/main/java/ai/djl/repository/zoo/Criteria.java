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
package ai.djl.repository.zoo;

import ai.djl.Application;
import ai.djl.Device;
import ai.djl.MalformedModelException;
import ai.djl.nn.Block;
import ai.djl.translate.DefaultTranslatorFactory;
import ai.djl.translate.Translator;
import ai.djl.translate.TranslatorFactory;
import ai.djl.util.JsonUtils;
import ai.djl.util.Progress;
import com.google.gson.Gson;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The {@code Criteria} class contains search criteria to look up a {@link ZooModel}.
 *
 * <p>Criteria follows Builder pattern. See {@link Builder} for detail. In DJL's builder convention,
 * the methods start with {@code set} are required fields, and {@code opt} for optional fields.
 *
 * <p>Examples
 *
 * <pre>
 * Criteria&lt;Image, Classifications&gt; criteria = Criteria.builder()
 *         .setTypes(Image.class, Classifications.class) // defines input and output data type
 *         .optTranslator(ImageClassificationTranslator.builder().setSynsetArtifactName("synset.txt").build())
 *         .optModelUrls("file:///var/models/my_resnet50") // search models in specified path
 *         .optModelName("resnet50") // specify model file prefix
 *         .build();
 * </pre>
 *
 * <p>See <a href="https://docs.djl.ai/master/docs/load_model.html#criteria-class">Model loading</a>
 * for more detail.
 *
 * @param <I> the model input type
 * @param <O> the model output type
 */
public class Criteria<I, O> {

    private Application application;

    private Class<I> inputClass;

    private Class<O> outputClass;

    private String engine;

    private Device device;

    private String groupId;

    private String artifactId;

    private ModelZoo modelZoo;

    private Map<String, String> filters;

    private Map<String, Object> arguments;

    private Map<String, String> options;

    private TranslatorFactory factory;

    private Block block;

    private String modelName;

    private Progress progress;

    private List<ModelLoader> resolvedLoaders;

    Criteria(Builder<I, O> builder) {
        this.application = builder.application;
        this.inputClass = builder.inputClass;
        this.outputClass = builder.outputClass;
        this.engine = builder.engine;
        this.device = builder.device;
        this.groupId = builder.groupId;
        this.artifactId = builder.artifactId;
        this.modelZoo = builder.modelZoo;
        this.filters = builder.filters;
        this.arguments = builder.arguments;
        this.options = builder.options;
        this.factory = builder.factory;
        this.block = builder.block;
        this.modelName = builder.modelName;
        this.progress = builder.progress;
    }

    public boolean isDownloaded() throws IOException, ModelNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void downloadModel() throws ModelNotFoundException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZooModel<I, O> loadModel() throws IOException, ModelNotFoundException, MalformedModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Application getApplication() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<I> getInputClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<O> getOutputClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEngine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Device getDevice() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getGroupId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getArtifactId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelZoo getModelZoo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getArguments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TranslatorFactory getTranslatorFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Block getBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getModelName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Progress getProgress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Builder<I, O> toBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder<?, ?> builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<ModelLoader> resolveModelLoaders() throws ModelNotFoundException {
        if (inputClass == null || outputClass == null) {
            throw new IllegalArgumentException("inputClass and outputClass are required.");
        }
        Logger logger = LoggerFactory.getLogger(ModelZoo.class);
        logger.debug("Loading model with {}", this);
        List<ModelZoo> list = new ArrayList<>();
        if (modelZoo != null) {
            logger.debug("Searching model in specified model zoo: {}", modelZoo.getGroupId());
            if (groupId != null && !modelZoo.getGroupId().equals(groupId)) {
                throw new ModelNotFoundException("groupId conflict with ModelZoo criteria." + modelZoo.getGroupId() + " v.s. " + groupId);
            }
            Set<String> supportedEngine = modelZoo.getSupportedEngines();
            if (engine != null && !supportedEngine.contains(engine)) {
                throw new ModelNotFoundException("ModelZoo doesn't support specified engine: " + engine);
            }
            list.add(modelZoo);
        } else {
            for (ModelZoo zoo : ModelZoo.listModelZoo()) {
                if (groupId != null && !zoo.getGroupId().equals(groupId)) {
                    // filter out ModelZoo by groupId
                    logger.debug("Ignore ModelZoo {} by groupId: {}", zoo.getGroupId(), groupId);
                    continue;
                }
                Set<String> supportedEngine = zoo.getSupportedEngines();
                if (engine != null && !supportedEngine.contains(engine)) {
                    logger.debug("Ignore ModelZoo {} by engine: {}", zoo.getGroupId(), engine);
                    continue;
                }
                list.add(zoo);
            }
        }
        List<ModelLoader> loaders = new ArrayList<>();
        for (ModelZoo zoo : list) {
            String loaderGroupId = zoo.getGroupId();
            for (ModelLoader loader : zoo.getModelLoaders()) {
                Application app = loader.getApplication();
                String loaderArtifactId = loader.getArtifactId();
                logger.debug("Checking ModelLoader: {}", loader);
                if (artifactId != null && !artifactId.equals(loaderArtifactId)) {
                    // filter out by model loader artifactId
                    logger.debug("artifactId mismatch for ModelLoader: {}:{}", loaderGroupId, loaderArtifactId);
                    continue;
                }
                if (application != Application.UNDEFINED && app != Application.UNDEFINED && !app.matches(application)) {
                    // filter out ModelLoader by application
                    logger.debug("application mismatch for ModelLoader: {}:{}", loaderGroupId, loaderArtifactId);
                    continue;
                }
                loaders.add(loader);
            }
        }
        if (loaders.isEmpty()) {
            throw new ModelNotFoundException("No model matching the criteria is found.");
        }
        return loaders;
    }

    /**
     * A Builder to construct a {@code Criteria}.
     */
    public static final class Builder<I, O> {

        Application application;

        Class<I> inputClass;

        Class<O> outputClass;

        String engine;

        Device device;

        String groupId;

        String artifactId;

        ModelZoo modelZoo;

        Map<String, String> filters;

        Map<String, Object> arguments;

        Map<String, String> options;

        TranslatorFactory factory;

        Block block;

        String modelName;

        Progress progress;

        Translator<I, O> translator;

        Builder() {
            application = Application.UNDEFINED;
        }

        @SuppressWarnings("unchecked")
        private Builder(Class<I> inputClass, Class<O> outputClass, Builder<?, ?> parent) {
            this.inputClass = inputClass;
            this.outputClass = outputClass;
            application = parent.application;
            engine = parent.engine;
            device = parent.device;
            groupId = parent.groupId;
            artifactId = parent.artifactId;
            modelZoo = parent.modelZoo;
            filters = parent.filters;
            arguments = parent.arguments;
            options = parent.options;
            factory = parent.factory;
            block = parent.block;
            modelName = parent.modelName;
            progress = parent.progress;
            translator = (Translator<I, O>) parent.translator;
        }

        public <P, Q> Builder<P, Q> setTypes(Class<P> inputClass, Class<Q> outputClass) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<I, O> optApplication(Application application) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<I, O> optEngine(String engine) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<I, O> optDevice(Device device) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<I, O> optGroupId(String groupId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<I, O> optArtifactId(String artifactId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<I, O> optModelUrls(String modelUrls) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<I, O> optModelPath(Path modelPath) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<I, O> optModelZoo(ModelZoo modelZoo) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<I, O> optFilters(Map<String, String> filters) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<I, O> optFilter(String key, String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<I, O> optBlock(Block block) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<I, O> optModelName(String modelName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<I, O> optArguments(Map<String, Object> arguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<I, O> optArgument(String key, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<I, O> optOptions(Map<String, String> options) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<I, O> optOption(String key, String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<I, O> optTranslator(Translator<I, O> translator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<I, O> optTranslatorFactory(TranslatorFactory factory) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<I, O> optProgress(Progress progress) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Criteria<I, O> build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
