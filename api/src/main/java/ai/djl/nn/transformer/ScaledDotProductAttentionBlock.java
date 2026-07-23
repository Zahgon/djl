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
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.AbstractBlock;
import ai.djl.nn.Block;
import ai.djl.nn.core.Linear;
import ai.djl.nn.norm.Dropout;
import ai.djl.training.ParameterStore;
import ai.djl.util.PairList;

/**
 * A Block implementing scaled product attention according to <a
 * href="https://arxiv.org/abs/1706.03762">Vaswani et. al.</a>.
 *
 * <p>Abbreviations used:
 *
 * <ul>
 *   <li>E = embedding size
 *   <li>B = batch size
 *   <li>N = number of attention heads
 *   <li>F = "from" sequence length (key/value sequence), the input sequence
 *   <li>T = "to" sequence length (query sequence), e.g. the length of the output sequence
 *   <li>S = a sequence length, either F or T
 *   <li>H = Attention head size (= E / N)
 * </ul>
 *
 * <p>In many use cases F=T. For self attention, the input is equal to the output.
 *
 * <p>This block can process input in four forms:
 *
 * <ul>
 *   <li>Input size one: [Values] = [(B, F, E)], only input is used as key, query and value
 *       (unmasked self attention), e.g. BERT
 *   <li>Input size two: [Values, Mask] = [(B, F, E), (B, F, F)], first input is used as key, query
 *       and value, masked self attention
 *   <li>Input size three: [Keys, Queries, Values] = [(B, F, E), (B, T, E), (B, F, E)], inputs are
 *       interpreted as keys, queries and values, unmasked attention
 *   <li>Input size four: [Keys, Queries, Values, Mask] = [(B, F, E), (B, T, E), (B, F, E), (B, T,
 *       F)], inputs are interpreted as keys, queries, values and an attention mask, full masked
 *       attention.
 * </ul>
 *
 * <p>Attention masks must contain a 1 for positions to keep and a 0 for positions to mask.
 */
// We name local variables for tensor dimensions as in the paper and the reference code.
// While against the general code style, it makes things much easier readable here.
@SuppressWarnings({ "LocalVariableName", "PMD.LocalVariableNamingConventions", "ParameterName", "PMD.FormalParameterNamingConventions" })
public final class ScaledDotProductAttentionBlock extends AbstractBlock {

    private static final byte VERSION = 1;

    /**
     * Size of the Word-/Token-embeddings we use the attention on.
     */
    private int embeddingSize;

    /**
     * Number of attention heads.
     */
    private int headCount;

    /**
     * Pointwise Linear projection of the keys.
     */
    private Linear keyProjection;

    /**
     * Pointwise Linear projection of the queries.
     */
    private Linear queryProjection;

    /**
     * Pointwise Linear projection of the values.
     */
    private Linear valueProjection;

    /**
     * Pointwise Linear projection of the results.
     */
    private Linear resultProjection;

    /**
     * Dropout operation to be applied after probability calculation.
     */
    private Dropout attentionProbsDropout;

    private ScaledDotProductAttentionBlock(Builder builder) {
        super(VERSION);
        this.embeddingSize = builder.embeddingSize;
        this.headCount = builder.headCount;
        this.keyProjection = addChildBlock("keyProjection", buildProjection());
        this.queryProjection = addChildBlock("queryProjection", buildProjection());
        this.valueProjection = addChildBlock("valueProjection", buildProjection());
        this.resultProjection = addChildBlock("resultProjection", buildProjection());
        this.attentionProbsDropout = addChildBlock("probabilityDropout", Dropout.builder().optRate(builder.attentionProbsDropoutProb).build());
    }

    /**
     * Helper method to build a pointwise linear projection for the current embedding size.
     *
     * @return a linear projection with bias and an output size equal to the embedding size.
     */
    private Linear buildProjection() {
        return Linear.builder().setUnits(embeddingSize).optBias(true).build();
    }

    public Linear getKeyProjection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Linear getQueryProjection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Linear getValueProjection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Linear getResultProjection() {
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

    /**
     * Utility function to reshape and transpose an input of the shape (B, S, E) into (B, N, S, H).
     *
     * @param projection projected embeddings
     * @param B batch size
     * @param S sequence length
     * @param N number of attention heads
     * @param H size of attention heads
     * @return the reshaped input
     */
    private NDArray createAttentionHeadsFromEmbeddings(NDArray projection, long B, long S, long N, long H) {
        // Reshape projection to sequence & heads: (B, S, E) -> (B, S, N, H)
        NDArray sequenceAndHeads = projection.reshape(B, S, N, H);
        // Switch sequence idx & head index, so we have sequences of heads at the end
        return sequenceAndHeads.transpose(0, 2, 1, 3);
    }

    @Override
    protected NDList forwardInternal(ParameterStore parameterStore, NDList inputs, boolean training, PairList<String, Object> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A builder for {@link ScaledDotProductAttentionBlock}s.
     */
    public static final class Builder {

        private int embeddingSize;

        private int headCount;

        private float attentionProbsDropoutProb = 0.1f;

        private Builder() {
        }

        public Builder setEmbeddingSize(int embeddingSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setHeadCount(int headCount) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optAttentionProbsDropoutProb(float attentionProbsDropoutProb) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ScaledDotProductAttentionBlock build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
