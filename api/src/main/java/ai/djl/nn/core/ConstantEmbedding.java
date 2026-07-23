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
package ai.djl.nn.core;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.AbstractBlock;
import ai.djl.training.ParameterStore;
import ai.djl.util.PairList;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Optional;

/**
 * An {@link AbstractIndexedEmbedding} that always returns a constant value.
 */
@SuppressWarnings("rawtypes")
public class ConstantEmbedding extends AbstractBlock implements AbstractIndexedEmbedding {

    protected NDArray embedding;

    /**
     * Constructs a constant embedding with the given constant.
     *
     * <p>The constant is assumed to be a fixed value, and starts out as frozen. To unfreeze, use
     * {@link ai.djl.nn.Block#freezeParameters(boolean)}.
     *
     * @param embedding the value to return for all embeddings
     */
    @SuppressWarnings("this-escape")
    public ConstantEmbedding(NDArray embedding) {
        this.embedding = embedding;
        freezeParameters(true);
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
    public void saveParameters(DataOutputStream os) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void loadParameters(NDManager manager, DataInputStream is) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<?> unembed(long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] encode(Object input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object decode(byte[] byteArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long embed(Object item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray embed(NDManager manager, Object[] items) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasItem(Object item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
