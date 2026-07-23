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
package ai.djl.modality.cv.translator;

import ai.djl.Model;
import ai.djl.modality.cv.Image;
import ai.djl.modality.cv.transform.CenterCrop;
import ai.djl.modality.cv.transform.CenterFit;
import ai.djl.modality.cv.transform.Normalize;
import ai.djl.modality.cv.transform.Pad;
import ai.djl.modality.cv.transform.Resize;
import ai.djl.modality.cv.transform.ResizeShort;
import ai.djl.modality.cv.transform.ToTensor;
import ai.djl.modality.cv.util.NDImageUtils;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.types.Shape;
import ai.djl.translate.ArgumentsUtil;
import ai.djl.translate.Batchifier;
import ai.djl.translate.Pipeline;
import ai.djl.translate.Transform;
import ai.djl.translate.Translator;
import ai.djl.translate.TranslatorContext;
import ai.djl.util.Utils;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * Built-in {@code Translator} that provides default image pre-processing.
 *
 * @param <T> the output object type
 */
public abstract class BaseImageTranslator<T> implements Translator<Image, T> {

    private static final float[] MEAN = { 0.485f, 0.456f, 0.406f };

    private static final float[] STD = { 0.229f, 0.224f, 0.225f };

    protected Pipeline pipeline;

    private Image.Flag flag;

    private Batchifier batchifier;

    protected int width;

    protected int height;

    /**
     * Constructs an ImageTranslator with the provided builder.
     *
     * @param builder the data to build with
     */
    public BaseImageTranslator(BaseBuilder<?> builder) {
        flag = builder.flag;
        pipeline = builder.pipeline;
        batchifier = builder.batchifier;
        width = builder.width;
        height = builder.height;
    }

    @Override
    public Batchifier getBatchifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList processInput(TranslatorContext ctx, Image input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A builder to extend for all classes extending the {@link BaseImageTranslator}.
     *
     * @param <T> the concrete builder type
     */
    @SuppressWarnings("rawtypes")
    public abstract static class BaseBuilder<T extends BaseBuilder> {

        protected int width = 224;

        protected int height = 224;

        protected Image.Flag flag = Image.Flag.COLOR;

        protected Pipeline pipeline;

        protected Batchifier batchifier = Batchifier.STACK;

        public T optFlag(Image.Flag flag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T setPipeline(Pipeline pipeline) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T setImageSize(int width, int height) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T addTransform(Transform transform) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optBatchifier(Batchifier batchifier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected abstract T self();

        protected void validate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected void configPreProcess(Map<String, ?> arguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected void configPostProcess(Map<String, ?> arguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A Builder to construct a {@code ImageClassificationTranslator}.
     */
    @SuppressWarnings("rawtypes")
    public abstract static class ClassificationBuilder<T extends BaseBuilder> extends BaseBuilder<T> {

        protected SynsetLoader synsetLoader;

        public T optSynsetArtifactName(String synsetArtifactName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optSynsetUrl(String synsetUrl) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optSynset(List<String> synset) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected void validate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected void configPostProcess(Map<String, ?> arguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    protected static final class SynsetLoader {

        private String synsetFileName;

        private URL synsetUrl;

        private List<String> synset;

        public SynsetLoader(List<String> synset) {
            this.synset = synset;
        }

        public SynsetLoader(URL synsetUrl) {
            this.synsetUrl = synsetUrl;
        }

        public SynsetLoader(String synsetFileName) {
            this.synsetFileName = synsetFileName;
        }

        public List<String> load(Model model) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
