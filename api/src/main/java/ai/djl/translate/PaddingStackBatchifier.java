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
package ai.djl.translate;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.index.NDIndex;
import ai.djl.ndarray.types.Shape;
import java.util.ArrayList;
import java.util.List;

/**
 * The padding stack batchifier is a {@link StackBatchifier} that also pads elements to reach the
 * same length.
 */
public final class PaddingStackBatchifier implements Batchifier {

    private static final long serialVersionUID = 1L;

    @SuppressWarnings("serial")
    private List<Integer> arraysToPad;

    @SuppressWarnings("serial")
    private List<Integer> dimsToPad;

    private transient List<NDArraySupplier> paddingSuppliers;

    @SuppressWarnings("serial")
    private List<Integer> paddingSizes;

    private boolean includeValidLengths;

    private PaddingStackBatchifier(Builder builder) {
        arraysToPad = builder.arraysToPad;
        dimsToPad = builder.dimsToPad;
        paddingSuppliers = builder.paddingSuppliers;
        paddingSizes = builder.paddingSizes;
        includeValidLengths = builder.includeValidLengths;
    }

    @Override
    public NDList batchify(NDList[] inputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList[] unbatchify(NDList inputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList[] split(NDList list, int numOfSlices, boolean evenSplit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long findMaxSize(NDList[] inputs, int arrayIndex, int dimIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long[] padArrays(NDList[] inputs, int arrayIndex, int dimIndex, NDArray padding, long maxSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PaddingStackBatchifier.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder to build a {@link PaddingStackBatchifier}.
     */
    public static final class Builder {

        private List<Integer> arraysToPad;

        private List<Integer> dimsToPad;

        private List<NDArraySupplier> paddingSuppliers;

        private List<Integer> paddingSizes;

        private boolean includeValidLengths;

        private Builder() {
            arraysToPad = new ArrayList<>();
            dimsToPad = new ArrayList<>();
            paddingSuppliers = new ArrayList<>();
            paddingSizes = new ArrayList<>();
        }

        public Builder optIncludeValidLengths(boolean includeValidLengths) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addPad(int array, int dim, NDArraySupplier supplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addPad(int array, int dim, NDArraySupplier supplier, int paddingSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public PaddingStackBatchifier build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
