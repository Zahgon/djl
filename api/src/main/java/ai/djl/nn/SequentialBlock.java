/*
 * Copyright 2019 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.nn;

import ai.djl.MalformedModelException;
import ai.djl.inference.streaming.StreamingBlock;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.training.ParameterStore;
import ai.djl.util.PairList;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * {@code SequentialBlock} is a {@link Block} whose children form a chain of blocks with each child
 * block feeding its output to the next. The output of the last child is returned as the output of
 * the {@code SequentialBlock}.
 *
 * <p>{@code SequentialBlock} has no direct parameters.
 */
public class SequentialBlock extends AbstractBlock implements StreamingBlock {

    private static final byte VERSION = 3;

    private boolean returnIntermediate;

    /**
     * Creates an empty sequential block. Use {@code add} and {@code addAll} to add blocks to be
     * executed in sequence.
     */
    public SequentialBlock() {
        super(VERSION);
    }

    public SequentialBlock addAll(Block... blocks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SequentialBlock addAll(Collection<Block> blocks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SequentialBlock add(Block block) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SequentialBlock add(Function<NDList, NDList> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SequentialBlock add(Function<NDList, NDList> f, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SequentialBlock addSingleton(Function<NDArray, NDArray> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SequentialBlock addSingleton(Function<NDArray, NDArray> f, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeLastBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void replaceLastBlock(Block block) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isReturnIntermediate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SequentialBlock setReturnIntermediate(boolean returnIntermediate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected NDList forwardInternal(ParameterStore parameterStore, NDList inputs, boolean training, PairList<String, Object> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected NDList forwardInternal(ParameterStore parameterStore, NDList data, NDList labels, PairList<String, Object> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<NDList> forwardStreamIter(ParameterStore parameterStore, NDList inputs, boolean training, PairList<String, Object> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void initializeChildBlocks(NDManager manager, DataType dataType, Shape... inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Shape[] getOutputShapes(Shape[] inputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void saveMetadata(DataOutputStream os) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void loadMetadata(byte loadVersion, DataInputStream is) throws IOException, MalformedModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final class StreamIterator implements Iterator<NDList> {

        private int childIndex;

        private ParameterStore parameterStore;

        private NDList current;

        private boolean training;

        private StreamIterator(ParameterStore parameterStore, NDList inputs, boolean training) {
            this.parameterStore = parameterStore;
            this.current = inputs;
            this.training = training;
            childIndex = 0;
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NDList next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
