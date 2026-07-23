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
package ai.djl.nn.norm;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.training.ParameterStore;
import ai.djl.translate.Batchifier;
import ai.djl.translate.StackBatchifier;
import ai.djl.util.PairList;

/**
 * {@link GhostBatchNorm} is similar to {@link BatchNorm} except that it splits a batch into a
 * smaller sub-batches aka <em>ghost batches</em>, and normalize them individually to have a mean of
 * 0 and variance of 1 and finally concatenate them again to a single batch. Each of the
 * mini-batches contains a virtualBatchSize samples.
 *
 * @see <a href="https://arxiv.org/abs/1705.08741">Ghost Normalization Paper</a>
 */
public class GhostBatchNorm extends BatchNorm {

    private int virtualBatchSize;

    private Batchifier batchifier;

    protected GhostBatchNorm(Builder builder) {
        super(builder);
        this.virtualBatchSize = builder.virtualBatchSize;
        this.batchifier = new StackBatchifier();
    }

    @Override
    protected NDList forwardInternal(ParameterStore parameterStore, NDList inputs, boolean training, PairList<String, Object> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected NDList[] split(NDList list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected NDList batchify(NDList[] subBatches) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected NDList squeezeExtraDimensions(NDList batch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct a {@link GhostBatchNorm}.
     */
    public static class Builder extends BatchNorm.BaseBuilder<Builder> {

        private int virtualBatchSize = 128;

        Builder() {
        }

        public Builder optVirtualBatchSize(int virtualBatchSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public GhostBatchNorm build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
