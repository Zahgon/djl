/*
 * Copyright 2022 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
import ai.djl.modality.Classifications;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.translate.ArgumentsUtil;
import ai.djl.translate.Batchifier;
import ai.djl.translate.Translator;
import ai.djl.translate.TranslatorContext;
import ai.djl.util.JsonUtils;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * The translator for Huggingface text classification model.
 */
public class TextClassificationTranslator implements Translator<String, Classifications> {

    private HuggingFaceTokenizer tokenizer;

    private boolean includeTokenTypes;

    private boolean int32;

    private Batchifier batchifier;

    private PretrainedConfig config;

    TextClassificationTranslator(HuggingFaceTokenizer tokenizer, boolean includeTokenTypes, boolean int32, Batchifier batchifier) {
        this.tokenizer = tokenizer;
        this.includeTokenTypes = includeTokenTypes;
        this.int32 = int32;
        this.batchifier = batchifier;
    }

    @Override
    public Batchifier getBatchifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void prepare(TranslatorContext ctx) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList processInput(TranslatorContext ctx, String input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList batchProcessInput(TranslatorContext ctx, List<String> inputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Classifications processOutput(TranslatorContext ctx, NDList list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Classifications> batchProcessOutput(TranslatorContext ctx, NDList list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Classifications toClassifications(NDList list) {
        NDArray logits = list.get(0);
        int size = config.id2label.size();
        if ("multi_label_classification".equals(config.problemType) || size == 1) {
            logits = logits.getNDArrayInternal().sigmoid();
        } else if ("single_label_classification".equals(config.problemType) || size > 1) {
            logits = logits.softmax(0);
        }
        long[] indices = logits.argSort(-1, false).toLongArray();
        float[] buf = logits.toFloatArray();
        List<String> classes = new ArrayList<>(size);
        List<Double> probabilities = new ArrayList<>(size);
        for (long l : indices) {
            int index = Math.toIntExact(l);
            classes.add(config.id2label.get(String.valueOf(index)));
            probabilities.add((double) buf[index]);
        }
        return new Classifications(classes, probabilities);
    }

    public static Builder builder(HuggingFaceTokenizer tokenizer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder(HuggingFaceTokenizer tokenizer, Map<String, ?> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder for token classification translator.
     */
    public static final class Builder {

        private HuggingFaceTokenizer tokenizer;

        private boolean includeTokenTypes;

        private boolean int32;

        private Batchifier batchifier = Batchifier.STACK;

        Builder(HuggingFaceTokenizer tokenizer) {
            this.tokenizer = tokenizer;
        }

        public Builder optIncludeTokenTypes(boolean includeTokenTypes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optInt32(boolean int32) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optBatchifier(Batchifier batchifier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void configure(Map<String, ?> arguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TextClassificationTranslator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
