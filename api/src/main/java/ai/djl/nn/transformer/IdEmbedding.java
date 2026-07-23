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

import ai.djl.Device;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.AbstractBlock;
import ai.djl.nn.Block;
import ai.djl.nn.Parameter;
import ai.djl.training.ParameterStore;
import ai.djl.util.PairList;
import java.util.Collections;

/**
 * An Embedding from integer ids to float vectors. Output shape is the input shape + one dimension
 * for the embedding. E.g. If input shape is (-1, 128), embedding size is 1024, then the output
 * shape is (-1, 128, 1024)
 */
public final class IdEmbedding extends AbstractBlock {

    private static final String EMBEDDING_PARAM_NAME = "embedding";

    private int dictionarySize;

    private int embeddingSize;

    private Parameter embedding;

    private IdEmbedding(Builder builder) {
        this.dictionarySize = builder.dictionarySize;
        this.embeddingSize = builder.embeddingSize;
        this.embedding = addParameter(Parameter.builder().setName(EMBEDDING_PARAM_NAME).setType(Parameter.Type.WEIGHT).optShape(new Shape(dictionarySize, embeddingSize)).build());
    }

    @Override
    public Shape[] getOutputShapes(Shape[] inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected NDList forwardInternal(ParameterStore ps, NDList inputs, boolean training, PairList<String, Object> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray probabilities(ParameterStore parameterStore, NDArray input, boolean training) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray getValue(ParameterStore ps, Device device, boolean training) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void initializeChildBlocks(NDManager manager, DataType dataType, Shape... inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct an {@link IdEmbedding} type of {@link Block}.
     */
    public static final class Builder {

        private int dictionarySize;

        private int embeddingSize;

        public Builder setDictionarySize(final int dictionarySize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setEmbeddingSize(final int embeddingSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public IdEmbedding build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
