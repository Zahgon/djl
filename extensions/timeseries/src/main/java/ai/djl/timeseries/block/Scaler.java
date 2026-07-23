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

import ai.djl.ndarray.types.Shape;
import ai.djl.nn.AbstractBlock;
import ai.djl.util.Preconditions;

/**
 * An abstract class used to scale data.
 */
public abstract class Scaler extends AbstractBlock {

    private static final byte VERSION = 1;

    protected int dim;

    protected boolean keepDim;

    Scaler(ScalerBuilder<?> builder) {
        super(VERSION);
        dim = builder.dim;
        keepDim = builder.keepDim;
    }

    @Override
    public Shape[] getOutputShapes(Shape[] inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A builder to extend for all classes extend the {@link Scaler}.
     *
     * @param <T> the concrete builder type
     */
    public abstract static class ScalerBuilder<T extends ScalerBuilder<T>> {

        protected int dim;

        protected boolean keepDim;

        public T setDim(int dim) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optKeepDim(boolean keepDim) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected void validate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected abstract T self();
    }
}
