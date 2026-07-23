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

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.index.NDIndex;
import ai.djl.translate.Batchifier;
import ai.djl.translate.TranslateException;
import ai.djl.util.Progress;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.stream.Stream;

/**
 * {@code ArrayDataset} is an implementation of {@link RandomAccessDataset} that consist entirely of
 * large {@link NDArray}s. It is recommended only for datasets small enough to fit in memory that
 * come in array formats. Otherwise, consider directly using the {@link RandomAccessDataset}
 * instead.
 *
 * <p>There can be multiple data and label {@link NDArray}s within the dataset. Each sample will be
 * retrieved by indexing each {@link NDArray} along the first dimension.
 *
 * <p>The following is an example of how to use ArrayDataset:
 *
 * <pre>
 *     ArrayDataset dataset = new ArrayDataset.Builder()
 *                              .setData(data1, data2)
 *                              .optLabels(labels1, labels2, labels3)
 *                              .setSampling(20, false)
 *                              .build();
 * </pre>
 *
 * <p>Suppose you get a {@link Batch} from {@code trainer.iterateDataset(dataset)} or {@code
 * dataset.getData(manager)}. In the data of this batch, it will be an NDList with one NDArray for
 * each data input. In this case, it would be 2 arrays. Similarly, the labels would have 3 arrays.
 *
 * @see Dataset
 */
public class ArrayDataset extends RandomAccessDataset {

    protected NDArray[] data;

    protected NDArray[] labels;

    /**
     * Creates a new instance of {@code ArrayDataset} with the arguments in {@link Builder}.
     *
     * @param builder a builder with the required arguments
     */
    public ArrayDataset(BaseBuilder<?> builder) {
        super(builder);
        if (builder instanceof Builder) {
            Builder builder2 = (Builder) builder;
            data = builder2.data;
            labels = builder2.labels;
            // check data and labels have the same size
            long size = data[0].size(0);
            if (Stream.of(data).anyMatch(array -> array.size(0) != size)) {
                throw new IllegalArgumentException("All the NDArray must have the same length!");
            }
            if (labels != null && Stream.of(labels).anyMatch(array -> array.size(0) != size)) {
                throw new IllegalArgumentException("All the NDArray must have the same length!");
            }
        }
    }

    ArrayDataset() {
    }

    @Override
    protected long availableSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Record get(NDManager manager, long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Batch getByIndices(NDManager manager, long... indices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Batch getByRange(NDManager manager, long fromIndex, long toIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected RandomAccessDataset newSubDataset(int[] indices, int from, int to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected RandomAccessDataset newSubDataset(List<Long> subIndices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterable<Batch> getData(NDManager manager, Sampler sampler, ExecutorService executorService) throws IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void prepare(Progress progress) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct an {@link ArrayDataset}.
     */
    public static final class Builder extends BaseBuilder<Builder> {

        private NDArray[] data;

        private NDArray[] labels;

        @Override
        protected Builder self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setData(NDArray... data) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optLabels(NDArray... labels) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ArrayDataset build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class SubDataset extends ArrayDataset {

        private ArrayDataset dataset;

        private int[] indices;

        private int from;

        private int to;

        public SubDataset(ArrayDataset dataset, int[] indices, int from, int to) {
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
        public Record get(NDManager manager, long index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Batch getByIndices(NDManager manager, long... indices) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Batch getByRange(NDManager manager, long fromIndex, long toIndex) {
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

    private static final class SubDatasetByIndices extends ArrayDataset {

        private ArrayDataset dataset;

        private List<Long> subIndices;

        public SubDatasetByIndices(ArrayDataset dataset, List<Long> subIndices) {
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
        public Record get(NDManager manager, long index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Batch getByIndices(NDManager manager, long... indices) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Batch getByRange(NDManager manager, long fromIndex, long toIndex) {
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
