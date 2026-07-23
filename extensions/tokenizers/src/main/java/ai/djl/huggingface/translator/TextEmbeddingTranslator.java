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
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.index.NDIndex;
import ai.djl.ndarray.types.Shape;
import ai.djl.translate.ArgumentsUtil;
import ai.djl.translate.Batchifier;
import ai.djl.translate.Translator;
import ai.djl.translate.TranslatorContext;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * The translator for Huggingface text embedding model.
 */
public class TextEmbeddingTranslator implements Translator<String, float[]> {

    private static final int[] AXIS = { -2 };

    private HuggingFaceTokenizer tokenizer;

    private Batchifier batchifier;

    private boolean normalize;

    private String pooling;

    private boolean includeTokenTypes;

    private boolean int32;

    private String dense;

    private String denseActivation;

    private String layerNorm;

    private NDList denseModel;

    private NDList layerNormModel;

    TextEmbeddingTranslator(Builder builder) {
        this.tokenizer = builder.tokenizer;
        this.batchifier = builder.batchifier;
        this.pooling = builder.pooling;
        this.normalize = builder.normalize;
        this.includeTokenTypes = builder.includeTokenTypes;
        this.int32 = builder.int32;
        this.dense = builder.dense;
        this.denseActivation = builder.denseActivation;
        this.layerNorm = builder.layerNorm;
    }

    @Override
    public Batchifier getBatchifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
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
    public float[] processOutput(TranslatorContext ctx, NDList list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<float[]> batchProcessOutput(TranslatorContext ctx, NDList list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    NDArray processEmbedding(NDList list, NDArray attentionMask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static NDArray meanPool(NDArray embeddings, NDArray attentionMask, boolean sqrt) {
        long[] shape = embeddings.getShape().getShape();
        attentionMask = attentionMask.expandDims(-1).broadcast(shape);
        NDArray inputAttentionMaskSum = attentionMask.sum(AXIS);
        NDArray clamp = inputAttentionMaskSum.clip(1e-9f, 1e12f);
        NDArray prod = embeddings.mul(attentionMask);
        NDArray sum = prod.sum(AXIS);
        if (sqrt) {
            return sum.div(clamp.sqrt());
        }
        return sum.div(clamp);
    }

    private static NDArray maxPool(NDArray embeddings, NDArray inputAttentionMask) {
        long[] shape = embeddings.getShape().getShape();
        inputAttentionMask = inputAttentionMask.expandDims(-1).broadcast(shape);
        inputAttentionMask = inputAttentionMask.eq(0);
        embeddings = embeddings.duplicate();
        // Set padding tokens to large negative value
        embeddings.set(inputAttentionMask, -1e9);
        return embeddings.max(AXIS, false);
    }

    private static NDArray weightedMeanPool(NDArray embeddings, NDArray attentionMask) {
        long[] shape = embeddings.getShape().getShape();
        NDArray weight = embeddings.getManager().arange(1, shape[0] + 1);
        weight = weight.expandDims(-1).broadcast(shape);
        attentionMask = attentionMask.expandDims(-1).broadcast(shape).mul(weight);
        NDArray maskSum = attentionMask.sum(AXIS);
        NDArray embeddingSum = embeddings.mul(attentionMask).sum(AXIS);
        return embeddingSum.div(maskSum);
    }

    private static NDArray lastTokenPool(NDArray embeddings, NDArray attentionMask) {
        long sum = attentionMask.get(":, -1").sum().getLong();
        if (sum == attentionMask.getShape().get(0)) {
            // left padding
            return embeddings.get(":, -1");
        }
        long sequenceLength = attentionMask.sum(new int[] { 1 }).getLong() - 1;
        long batchSize = embeddings.getShape().get(0);
        embeddings = embeddings.get(":, " + sequenceLength);
        NDArray index = embeddings.getManager().arange(batchSize);
        return embeddings.get(index);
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

        HuggingFaceTokenizer tokenizer;

        Batchifier batchifier = Batchifier.STACK;

        boolean normalize = true;

        String pooling = "mean";

        boolean includeTokenTypes;

        boolean int32;

        String dense;

        String denseActivation;

        String layerNorm;

        Builder(HuggingFaceTokenizer tokenizer) {
            this.tokenizer = tokenizer;
        }

        public Builder optBatchifier(Batchifier batchifier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optNormalize(boolean normalize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optPoolingMode(String poolingMode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optIncludeTokenTypes(boolean includeTokenTypes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optInt32(boolean int32) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optDense(String dense) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optDenseActivation(String denseActivation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optLayerNorm(String layerNorm) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void configure(Map<String, ?> arguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TextEmbeddingTranslator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
