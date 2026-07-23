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
package ai.djl.training.dataset;

import ai.djl.Device;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.translate.Batchifier;
import ai.djl.translate.Pipeline;
import ai.djl.translate.Transform;
import ai.djl.translate.TranslateException;
import ai.djl.util.Pair;
import ai.djl.util.Progress;
import ai.djl.util.RandomUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * RandomAccessDataset represent the dataset that support random access reads. i.e. it could access
 * a specific data item given the index.
 *
 * <p>Almost all datasets in DJL extend, either directly or indirectly, {@link RandomAccessDataset}.
 *
 * @see <a href="https://docs.djl.ai/master/docs/development/how_to_use_dataset.html">The guide to
 *     implementing a custom dataset</a>
 */
public abstract class RandomAccessDataset implements Dataset {

    protected Sampler sampler;

    protected Batchifier dataBatchifier;

    protected Batchifier labelBatchifier;

    protected Pipeline pipeline;

    protected Pipeline targetPipeline;

    protected int prefetchNumber;

    protected long limit;

    protected Device device;

    RandomAccessDataset() {
    }

    /**
     * Creates a new instance of {@link RandomAccessDataset} with the given necessary
     * configurations.
     *
     * @param builder a builder with the necessary configurations
     */
    public RandomAccessDataset(BaseBuilder<?> builder) {
        this.sampler = builder.getSampler();
        this.dataBatchifier = builder.dataBatchifier;
        this.labelBatchifier = builder.labelBatchifier;
        this.pipeline = builder.pipeline;
        this.targetPipeline = builder.targetPipeline;
        this.prefetchNumber = builder.prefetchNumber;
        this.limit = builder.limit;
        this.device = builder.device;
    }

    /**
     * Gets the {@link Record} for the given index from the dataset.
     *
     * @param manager the manager used to create the arrays
     * @param index the index of the requested data item
     * @return a {@link Record} that contains the data and label of the requested data item
     * @throws IOException if an I/O error occurs
     */
    public abstract Record get(NDManager manager, long index) throws IOException;

    @Override
    public Iterable<Batch> getData(NDManager manager) throws IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterable<Batch> getData(NDManager manager, ExecutorService executorService) throws IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterable<Batch> getData(NDManager manager, Sampler sampler) throws IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterable<Batch> getData(NDManager manager, Sampler sampler, ExecutorService executorService) throws IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the number of records available to be read in this {@code Dataset}.
     *
     * @return the number of records available to be read in this {@code Dataset}
     */
    protected abstract long availableSize();

    public RandomAccessDataset[] randomSplit(int... ratio) throws IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RandomAccessDataset subDataset(int fromIndex, int toIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RandomAccessDataset subDataset(List<Long> subIndices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <K> RandomAccessDataset subDataset(List<K> recordKeys, List<K> subRecordKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <K> RandomAccessDataset subDataset(Map<K, Long> indicesOfRecordKeys, List<K> subRecordKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected RandomAccessDataset newSubDataset(int[] indices, int from, int to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected RandomAccessDataset newSubDataset(List<Long> subIndices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Pair<Number[][], Number[][]> toArray(NDManager manager) throws IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Number[] flattenRecord(NDList data) {
        NDList flattened = new NDList(data.stream().map(NDArray::flatten).collect(Collectors.toList()));
        if (flattened.isEmpty()) {
            // NOPMD
            return null;
        }
        if (flattened.size() == 1) {
            return flattened.get(0).toArray();
        }
        return NDArrays.concat(flattened).toArray();
    }

    private static void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }

    /**
     * The Builder to construct a {@link RandomAccessDataset}.
     */
    public abstract static class BaseBuilder<T extends BaseBuilder<T>> {

        protected Sampler sampler;

        protected Batchifier dataBatchifier = Batchifier.STACK;

        protected Batchifier labelBatchifier = Batchifier.STACK;

        protected Pipeline pipeline;

        protected Pipeline targetPipeline;

        protected int prefetchNumber = 2;

        protected long limit = Long.MAX_VALUE;

        protected Device device;

        public Sampler getSampler() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T setSampling(int batchSize, boolean random) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T setSampling(int batchSize, boolean random, boolean dropLast) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T setSampling(Sampler sampler) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optDataBatchifier(Batchifier dataBatchifier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optLabelBatchifier(Batchifier labelBatchifier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optPipeline(Pipeline pipeline) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T addTransform(Transform transform) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optTargetPipeline(Pipeline targetPipeline) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T addTargetTransform(Transform transform) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optPrefetchNumber(int prefetchNumber) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optDevice(Device device) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optLimit(long limit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Returns this {code Builder} object.
         *
         * @return this {@code BaseBuilder}
         */
        protected abstract T self();
    }

    private static final class SubDataset extends RandomAccessDataset {

        private RandomAccessDataset dataset;

        private int[] indices;

        private int from;

        private int to;

        public SubDataset(RandomAccessDataset dataset, int[] indices, int from, int to) {
            this.dataset = dataset;
            this.indices = indices;
            this.from = from;
            this.to = to;
            this.sampler = dataset.sampler;
            this.dataBatchifier = dataset.dataBatchifier;
            this.labelBatchifier = dataset.labelBatchifier;
            this.pipeline = dataset.pipeline;
            this.targetPipeline = dataset.targetPipeline;
            this.prefetchNumber = dataset.prefetchNumber;
            this.device = dataset.device;
            limit = Long.MAX_VALUE;
        }

        @Override
        public Record get(NDManager manager, long index) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected long availableSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void prepare(Progress progress) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class SubDatasetByIndices extends RandomAccessDataset {

        private RandomAccessDataset dataset;

        private List<Long> subIndices;

        public SubDatasetByIndices(RandomAccessDataset dataset, List<Long> subIndices) {
            this.dataset = dataset;
            this.subIndices = subIndices;
            this.sampler = dataset.sampler;
            this.dataBatchifier = dataset.dataBatchifier;
            this.labelBatchifier = dataset.labelBatchifier;
            this.pipeline = dataset.pipeline;
            this.targetPipeline = dataset.targetPipeline;
            this.prefetchNumber = dataset.prefetchNumber;
            this.device = dataset.device;
            limit = Long.MAX_VALUE;
        }

        @Override
        public Record get(NDManager manager, long index) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected long availableSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void prepare(Progress progress) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
