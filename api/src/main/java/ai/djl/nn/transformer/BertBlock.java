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
package ai.djl.nn.transformer;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.index.NDIndex;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.AbstractBlock;
import ai.djl.nn.Activation;
import ai.djl.nn.Block;
import ai.djl.nn.Parameter;
import ai.djl.nn.core.Linear;
import ai.djl.nn.norm.BatchNorm;
import ai.djl.nn.norm.Dropout;
import ai.djl.training.ParameterStore;
import ai.djl.util.PairList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Implements the core bert model (without next sentence and masked language task) of bert.
 *
 * <p>This closely follows the original <a href="https://arxiv.org/abs/1810.04805">Devlin et.
 * al.</a> paper and its reference implementation.
 */
// We name local variables for tensor dimensions as in the paper and the reference code.
// While against the general code style, it makes things much easier readable here.
@SuppressWarnings({ "LocalFinalVariableName", "PMD.LocalVariableNamingConventions", "ParameterName", "PMD.FormalParameterNamingConventions" })
public final class BertBlock extends AbstractBlock {

    private static final byte VERSION = 1;

    private static final String PARAM_POSITION_EMBEDDING = "positionEmbedding";

    private int embeddingSize;

    private int tokenDictionarySize;

    private int typeDictionarySize;

    private IdEmbedding tokenEmbedding;

    private IdEmbedding typeEmbedding;

    private Parameter positionEmebdding;

    private BatchNorm embeddingNorm;

    private Dropout embeddingDropout;

    private List<TransformerEncoderBlock> transformerEncoderBlocks;

    private Linear pooling;

    private BertBlock(Builder builder) {
        super(VERSION);
        this.embeddingSize = builder.embeddingSize;
        // embedding for the input tokens
        this.tokenEmbedding = addChildBlock("tokenEmbedding", new IdEmbedding.Builder().setEmbeddingSize(builder.embeddingSize).setDictionarySize(builder.tokenDictionarySize).build());
        this.tokenDictionarySize = builder.tokenDictionarySize;
        // embedding for the position
        this.positionEmebdding = addParameter(Parameter.builder().setName(PARAM_POSITION_EMBEDDING).setType(Parameter.Type.WEIGHT).optShape(new Shape(builder.maxSequenceLength, builder.embeddingSize)).build());
        // embedding for the input types
        this.typeEmbedding = addChildBlock("typeEmbedding", new IdEmbedding.Builder().setEmbeddingSize(builder.embeddingSize).setDictionarySize(builder.typeDictionarySize).build());
        this.typeDictionarySize = builder.typeDictionarySize;
        // normalizer for the embeddings
        this.embeddingNorm = addChildBlock("embeddingNorm", BatchNorm.builder().optAxis(2).build());
        // dropout to apply after embedding normalization
        this.embeddingDropout = addChildBlock("embeddingDropout", Dropout.builder().optRate(builder.hiddenDropoutProbability).build());
        // the transformer blocks
        this.transformerEncoderBlocks = new ArrayList<>(builder.transformerBlockCount);
        for (int i = 0; i < builder.transformerBlockCount; ++i) {
            this.transformerEncoderBlocks.add(addChildBlock("transformer_" + i, new TransformerEncoderBlock(builder.embeddingSize, builder.attentionHeadCount, builder.hiddenSize, 0.1f, Activation::gelu)));
        }
        // add projection for pooling layer
        this.pooling = addChildBlock("poolingProjection", Linear.builder().setUnits(builder.embeddingSize).optBias(true).build());
    }

    public IdEmbedding getTokenEmbedding() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getEmbeddingSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTokenDictionarySize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTypeDictionarySize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Shape[] getOutputShapes(Shape[] inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void initializeChildBlocks(NDManager manager, DataType dataType, Shape... inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray createAttentionMaskFromInputMask(NDArray ids, NDArray mask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected NDList forwardInternal(ParameterStore ps, NDList inputs, boolean training, PairList<String, Object> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct a {@link BertBlock} type of {@link Block}.
     */
    public static final class Builder {

        int tokenDictionarySize;

        int typeDictionarySize = 16;

        int embeddingSize = 768;

        int transformerBlockCount = 12;

        int attentionHeadCount = 12;

        int hiddenSize = 4 * embeddingSize;

        float hiddenDropoutProbability = 0.1f;

        // float attentionDropoutProbability = 0.1f;
        int maxSequenceLength = 512;

        // float initializerRange = 0.02f;
        private Builder() {
        }

        public Builder setTokenDictionarySize(int tokenDictionarySize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optTypeDictionarySize(int typeDictionarySize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optEmbeddingSize(int embeddingSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optTransformerBlockCount(int transformerBlockCount) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optAttentionHeadCount(int attentionHeadCount) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optHiddenSize(int hiddenSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optHiddenDropoutProbability(float hiddenDropoutProbability) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optMaxSequenceLength(int maxSequenceLength) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder nano() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder micro() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder base() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder large() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BertBlock build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
