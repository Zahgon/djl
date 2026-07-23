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
package ai.djl.pytorch.engine;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.index.NDArrayIndexer;
import ai.djl.ndarray.index.NDIndex;
import ai.djl.ndarray.index.dim.NDIndexBooleans;
import ai.djl.ndarray.index.full.NDIndexFullPick;
import ai.djl.ndarray.index.full.NDIndexFullSlice;
import ai.djl.ndarray.index.full.NDIndexFullTake;
import ai.djl.ndarray.types.Shape;
import ai.djl.pytorch.jni.JniUtils;
import java.util.Stack;

/**
 * The {@link NDArrayIndexer} used by the {@link PtNDArray}.
 */
public class PtNDArrayIndexer extends NDArrayIndexer {

    private PtNDManager manager;

    PtNDArrayIndexer(PtNDManager manager) {
        this.manager = manager;
    }

    @Override
    public NDArray get(NDArray array, NDIndexFullPick fullPick) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray get(NDArray array, NDIndexFullTake fullTake) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray get(NDArray array, NDIndexFullSlice fullSlice) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray get(NDArray array, NDIndex index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(NDArray array, NDIndex index, Object data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(NDArray array, NDIndexFullSlice fullSlice, NDArray value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(NDArray array, NDIndexBooleans indices, NDArray value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(NDArray array, NDIndexFullSlice fullSlice, Number value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
