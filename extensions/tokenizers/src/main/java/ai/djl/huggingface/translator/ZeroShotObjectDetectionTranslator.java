/*
 * Copyright 2025 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.huggingface.translator;

import ai.djl.huggingface.tokenizers.Encoding;
import ai.djl.huggingface.tokenizers.HuggingFaceTokenizer;
import ai.djl.modality.cv.Image;
import ai.djl.modality.cv.VisionLanguageInput;
import ai.djl.modality.cv.output.BoundingBox;
import ai.djl.modality.cv.output.DetectedObjects;
import ai.djl.modality.cv.output.Rectangle;
import ai.djl.modality.cv.translator.BaseImagePreProcessor;
import ai.djl.modality.cv.translator.BaseImageTranslator;
import ai.djl.modality.cv.translator.BaseImageTranslator.BaseBuilder;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.translate.ArgumentsUtil;
import ai.djl.translate.NoBatchifyTranslator;
import ai.djl.translate.TranslateException;
import ai.djl.translate.Translator;
import ai.djl.translate.TranslatorContext;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * The translator for Huggingface zero-shot-object-detection model.
 */
public class ZeroShotObjectDetectionTranslator implements NoBatchifyTranslator<VisionLanguageInput, DetectedObjects> {

    private HuggingFaceTokenizer tokenizer;

    private BaseImageTranslator<?> imageProcessor;

    private boolean int32;

    private float threshold;

    ZeroShotObjectDetectionTranslator(HuggingFaceTokenizer tokenizer, BaseImageTranslator<?> imageProcessor, boolean int32, float threshold) {
        this.tokenizer = tokenizer;
        this.imageProcessor = imageProcessor;
        this.int32 = int32;
        this.threshold = threshold;
    }

    @Override
    public NDList processInput(TranslatorContext ctx, VisionLanguageInput input) throws TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DetectedObjects processOutput(TranslatorContext ctx, NDList list) throws TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder(HuggingFaceTokenizer tokenizer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder(HuggingFaceTokenizer tokenizer, Map<String, ?> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder for zero-shot classification translator.
     */
    public static final class Builder extends BaseBuilder<Builder> {

        private HuggingFaceTokenizer tokenizer;

        private boolean int32;

        private float threshold = 0.2f;

        Builder(HuggingFaceTokenizer tokenizer) {
            this.tokenizer = tokenizer;
        }

        @Override
        protected Builder self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optThreshold(float threshold) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optInt32(boolean int32) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void configure(Map<String, ?> arguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ZeroShotObjectDetectionTranslator build() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
