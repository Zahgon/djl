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
import ai.djl.modality.nlp.EmbeddingOutput;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.nn.Activation;
import ai.djl.translate.ArgumentsUtil;
import ai.djl.translate.TranslateException;
import ai.djl.translate.Translator;
import ai.djl.translate.TranslatorContext;
import java.io.IOException;
import java.io.InputStream;
import java.nio.FloatBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * The translator handles sparse retrieval for Huggingface text embedding model.
 */
public class SparseRetrievalTranslator implements Translator<String, EmbeddingOutput> {

    private static final String[] SPECIAL_TOKENS = { "cls_token", "eos_token", "pad_token", "unk_token" };

    private HuggingFaceTokenizer tokenizer;

    private TextEmbeddingTranslator translator;

    private boolean includeTokenTypes;

    private boolean int32;

    private boolean returnDenseEmbedding;

    private Set<Long> unusedTokens;

    private String sparseLinear;

    private NDList sparseLinearModel;

    SparseRetrievalTranslator(Builder builder) {
        this.tokenizer = builder.tokenizer;
        this.translator = builder.baseBuilder.build();
        this.includeTokenTypes = builder.baseBuilder.includeTokenTypes;
        this.int32 = builder.baseBuilder.int32;
        this.returnDenseEmbedding = builder.returnDenseEmbedding;
        this.sparseLinear = builder.sparseLinear;
        Encoding encoding = tokenizer.encode(SPECIAL_TOKENS);
        unusedTokens = Arrays.stream(encoding.getIds()).boxed().collect(Collectors.toSet());
    }

    @Override
    public void prepare(TranslatorContext ctx) throws Exception {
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
    public EmbeddingOutput processOutput(TranslatorContext ctx, NDList list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<EmbeddingOutput> batchProcessOutput(TranslatorContext ctx, NDList list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder(HuggingFaceTokenizer tokenizer, Map<String, ?> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder for question answering translator.
     */
    public static final class Builder {

        HuggingFaceTokenizer tokenizer;

        TextEmbeddingTranslator.Builder baseBuilder;

        boolean returnDenseEmbedding;

        String sparseLinear;

        Builder(HuggingFaceTokenizer tokenizer) {
            this.tokenizer = tokenizer;
            baseBuilder = TextEmbeddingTranslator.builder(tokenizer);
            sparseLinear = "sparse_linear.safetensors";
        }

        public Builder optReturnDenseEmbedding(boolean returnDenseEmbedding) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optSparseLinear(String sparseLinear) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void configure(Map<String, ?> arguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SparseRetrievalTranslator build() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
