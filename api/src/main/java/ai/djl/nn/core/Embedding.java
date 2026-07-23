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
package ai.djl.nn.core;

import ai.djl.Device;
import ai.djl.MalformedModelException;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.Shape;
import ai.djl.ndarray.types.SparseFormat;
import ai.djl.nn.AbstractBlock;
import ai.djl.nn.Block;
import ai.djl.nn.Parameter;
import ai.djl.training.ParameterStore;
import ai.djl.util.PairList;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Optional;

/**
 * An Embedding block map a collection of items to 1-Dimensional representative {@link NDArray}s.
 *
 * @param <T> the type of item that should be embedded and map to the array
 */
public abstract class Embedding<T> extends AbstractBlock implements AbstractIndexedEmbedding<T> {

    private static final byte VERSION = 6;

    protected int numEmbeddings;

    protected int embeddingSize;

    protected SparseFormat sparseFormat;

    protected AbstractIndexedEmbedding<T> fallthroughEmbedding;

    protected Parameter embedding;

    @SuppressWarnings("this-escape")
    protected Embedding(BaseBuilder<T, ?> baseBuilder) {
        super(VERSION);
        embeddingSize = baseBuilder.embeddingSize;
        numEmbeddings = baseBuilder.numEmbeddings != 0 ? baseBuilder.numEmbeddings : 1;
        sparseFormat = baseBuilder.sparseFormat;
        embedding = addParameter(Parameter.builder().setName("embedding").setType(Parameter.Type.WEIGHT).build());
        if (baseBuilder.fallthrough != null && baseBuilder.defaultItem != null) {
            throw new IllegalArgumentException("You can not specify both a fallthrough and a defaultItem");
        } else if (baseBuilder.fallthrough != null) {
            fallthroughEmbedding = baseBuilder.fallthrough;
        } else if (baseBuilder.defaultItem != null) {
            fallthroughEmbedding = new DefaultItem(baseBuilder.defaultItem);
        } else if (baseBuilder.useDefault) {
            fallthroughEmbedding = new DefaultEmbedding();
        }
        inputShapes = new Shape[] { new Shape(-1) };
    }

    /**
     * Constructs a pretrained embedding.
     *
     * @param embedding the embedding array
     */
    protected Embedding(NDArray embedding) {
        this(embedding, SparseFormat.DENSE);
    }

    /**
     * Constructs a pretrained embedding.
     *
     * <p>Because it is created with preTrained data, it is created as a frozen block. If you with
     * to update it, call {@link Block#freezeParameters(boolean)}.
     *
     * @param embedding the embedding array
     * @param format whether to compute row sparse gradient in the backward calculation
     */
    @SuppressWarnings("this-escape")
    protected Embedding(NDArray embedding, SparseFormat format) {
        super(VERSION);
        numEmbeddings = Math.toIntExact(embedding.getShape().get(0));
        embeddingSize = Math.toIntExact(embedding.getShape().get(1));
        this.sparseFormat = format;
        this.embedding = addParameter(Parameter.builder().setName("embedding").setType(Parameter.Type.WEIGHT).build());
        this.embedding.setArray(embedding);
        inputShapes = new Shape[] { new Shape(-1) };
        freezeParameters(true);
    }

    @Override
    public void prepare(Shape[] inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Shape[] getOutputShapes(Shape[] inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected NDList forwardInternal(ParameterStore parameterStore, NDList inputs, boolean training, PairList<String, Object> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void saveParameters(DataOutputStream os) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void loadParameters(NDManager manager, DataInputStream is) throws IOException, MalformedModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray embed(NDManager manager, T[] items) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList embedding(NDArray input, NDArray weight, SparseFormat sparse) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct a {@link Embedding} type of {@link Block}.
     *
     * @param <T> the type of object to embed
     */
    public abstract static class BaseBuilder<T, B extends BaseBuilder<T, B>> {

        protected Class<T> embeddingType;

        protected int numEmbeddings;

        protected int embeddingSize;

        protected boolean useDefault = true;

        protected T defaultItem;

        protected AbstractIndexedEmbedding<T> fallthrough;

        protected SparseFormat sparseFormat = SparseFormat.DENSE;

        protected BaseBuilder() {
        }

        public Class<T> getEmbeddingType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Creates a new {@link BaseBuilder} with the specified embedding type.
         *
         * @param embeddingType the embedding class
         * @return a new {@link BaseBuilder} class with the specified embedding type
         */
        protected abstract B setType(Class<T> embeddingType);

        public B setEmbeddingSize(int embeddingSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public B optNumEmbeddings(int numEmbeddings) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public B optUseDefault(boolean useDefault) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public B optDefaultItem(T defaultItem) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public B optFallthrough(AbstractIndexedEmbedding<T> fallthrough) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public B optSparseFormat(SparseFormat sparseFormat) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Returns this {code Builder} object.
         *
         * @return this {@code BaseBuilder}
         */
        protected abstract B self();
    }

    protected class DefaultEmbedding implements AbstractIndexedEmbedding<T> {

        @Override
        public byte[] encode(T input) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public T decode(byte[] byteArray) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean hasItem(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NDArray embed(NDManager manager, T[] items) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public long embed(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Optional<T> unembed(long index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    protected class DefaultItem implements AbstractIndexedEmbedding<T> {

        private T defaultItem;

        public DefaultItem(T defaultItem) {
            this.defaultItem = defaultItem;
        }

        @Override
        public byte[] encode(T input) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public T decode(byte[] byteArray) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean hasItem(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings("unchecked")
        public NDArray embed(NDManager manager, T[] items) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public long embed(T item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Optional<T> unembed(long index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
