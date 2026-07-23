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
package ai.djl.timeseries.block;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.AbstractBlock;
import ai.djl.training.ParameterStore;
import ai.djl.util.PairList;
import java.util.ArrayList;
import java.util.List;

/**
 * Embed a sequence of categorical features.
 */
public class FeatureEmbedder extends AbstractBlock {

    private List<Integer> cardinalities;

    private List<Integer> embeddingDims;

    private List<FeatureEmbedding> embedders;

    private int numFeatures;

    FeatureEmbedder(Builder builder) {
        cardinalities = builder.cardinalities;
        embeddingDims = builder.embeddingDims;
        numFeatures = cardinalities.size();
        embedders = new ArrayList<>();
        for (int i = 0; i < cardinalities.size(); i++) {
            embedders.add(createEmbedding(i, cardinalities.get(i), embeddingDims.get(i)));
        }
    }

    @Override
    protected NDList forwardInternal(ParameterStore parameterStore, NDList inputs, boolean training, PairList<String, Object> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Shape[] getOutputShapes(Shape[] inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void initializeChildBlocks(NDManager manager, DataType dataType, Shape... inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private FeatureEmbedding createEmbedding(int i, int c, int d) {
        FeatureEmbedding embedding = FeatureEmbedding.builder().setNumEmbeddings(c).setEmbeddingSize(d).build();
        addChildBlock(String.format("cat_%d_embedding", i), embedding);
        return embedding;
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder to construct a {@link FeatureEmbedder} type of {@link ai.djl.nn.Block}.
     */
    public static final class Builder {

        private List<Integer> cardinalities;

        private List<Integer> embeddingDims;

        public Builder setCardinalities(List<Integer> cardinalities) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setEmbeddingDims(List<Integer> embeddingDims) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public FeatureEmbedder build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
