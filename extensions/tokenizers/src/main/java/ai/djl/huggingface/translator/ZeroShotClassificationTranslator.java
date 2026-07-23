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

import ai.djl.Model;
import ai.djl.ModelException;
import ai.djl.huggingface.tokenizers.Encoding;
import ai.djl.huggingface.tokenizers.HuggingFaceTokenizer;
import ai.djl.inference.Predictor;
import ai.djl.modality.nlp.translator.ZeroShotClassificationInput;
import ai.djl.modality.nlp.translator.ZeroShotClassificationOutput;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.index.NDIndex;
import ai.djl.translate.ArgumentsUtil;
import ai.djl.translate.Batchifier;
import ai.djl.translate.NoBatchifyTranslator;
import ai.djl.translate.NoopTranslator;
import ai.djl.translate.TranslateException;
import ai.djl.translate.TranslatorContext;
import ai.djl.util.JsonUtils;
import ai.djl.util.Pair;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * The translator for Huggingface zero-shot-classification model.
 */
public class ZeroShotClassificationTranslator implements NoBatchifyTranslator<ZeroShotClassificationInput, ZeroShotClassificationOutput> {

    private static final Logger logger = LoggerFactory.getLogger(ZeroShotClassificationTranslator.class);

    private HuggingFaceTokenizer tokenizer;

    private int entailmentId;

    private int contradictionId;

    private boolean tokenTypeId;

    private boolean int32;

    private Predictor<NDList, NDList> predictor;

    ZeroShotClassificationTranslator(HuggingFaceTokenizer tokenizer, boolean tokenTypeId, boolean int32) {
        this.tokenizer = tokenizer;
        this.tokenTypeId = tokenTypeId;
        this.int32 = int32;
    }

    ZeroShotClassificationTranslator(HuggingFaceTokenizer tokenizer, boolean tokenTypeId, boolean int32, int entailmentId, int contradictionId) {
        this(tokenizer, tokenTypeId, int32);
        this.entailmentId = entailmentId;
        this.contradictionId = contradictionId;
    }

    @Override
    public void prepare(TranslatorContext ctx) throws IOException, ModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList processInput(TranslatorContext ctx, ZeroShotClassificationInput input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("PMD.LambdaCanBeMethodReference")
    public ZeroShotClassificationOutput processOutput(TranslatorContext ctx, NDList list) throws TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String applyTemplate(String template, String arg) {
        int pos = template.indexOf("{}");
        if (pos == -1) {
            return template + arg;
        }
        int len = template.length();
        return template.substring(0, pos) + arg + template.substring(pos + 2, len);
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
    public static final class Builder {

        private HuggingFaceTokenizer tokenizer;

        private boolean tokenTypeId;

        private boolean int32;

        private int entailmentId = 2;

        private int contradictionId;

        Builder(HuggingFaceTokenizer tokenizer) {
            this.tokenizer = tokenizer;
        }

        public Builder optTokenTypeId(boolean tokenTypeId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optInt32(boolean int32) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optEntailmentId(int entailmentId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optContradictionId(int contradictionId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void configure(Map<String, ?> arguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ZeroShotClassificationTranslator build() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
