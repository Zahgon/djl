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
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.translate.Batchifier;
import java.util.List;

/**
 * A {@code Batch} is used to hold multiple items (data and label pairs) from a {@link Dataset}.
 *
 * <p>When training and performing inference, it is often more efficient to run multiple items
 * through a network simultaneously rather than one at a time. For this reason, much of the API is
 * oriented around the {@code Batch} class.
 *
 * <p>In a {@code Batch}, data and label are each an {@link NDList}. The data {@link NDList}
 * represents the data for each input in the batch. The number of {@link ai.djl.ndarray.NDArray}s in
 * the NDList is based on the number of different kinds of inputs, not the batch size. Similarly,
 * the label {@link NDList} represents the labels for each kind of output.
 *
 * <p>For example, an Image Question and Answer dataset has two inputs: an image and a question. In
 * this case, the data in the {@code Batch} will be an {@link NDList} containing an NCHW image
 * {@link ai.djl.ndarray.NDArray} and an NTC question {@link ai.djl.ndarray.NDArray}. The label will
 * be an {@link NDList} containing only an NTC answer {@link ai.djl.ndarray.NDArray}.
 *
 * <p>In order to differentiate a batch vs a single record (despite them both consisting of two
 * {@link NDList}s), we have the {@link Batch} and the {@link Record} respectively.
 */
public class Batch implements AutoCloseable {

    private NDManager manager;

    private NDList data;

    private NDList labels;

    private Batchifier dataBatchifier;

    private Batchifier labelBatchifier;

    private int size;

    private long progress;

    private long progressTotal;

    private List<?> indices;

    /**
     * Creates a new instance of {@code Batch} with the given manager, data and labels.
     *
     * @param manager the manager for the {@code Batch}
     * @param data the {@link NDList} containing the data
     * @param labels the {@link NDList} containing the labels
     * @param size (batchSize) the number of {@link Record}s in the batch
     * @param dataBatchifier the {@link Batchifier} that is used to split data
     * @param labelBatchifier the {@link Batchifier} that is used for split labels
     * @param progress the progress of the batch if it is part of some kind of iteration like a
     *     dataset iteration. Returns 0 if there is no iteration.
     * @param progressTotal the total or end value for the progress of the batch if it is part of
     */
    public Batch(NDManager manager, NDList data, NDList labels, int size, Batchifier dataBatchifier, Batchifier labelBatchifier, long progress, long progressTotal) {
        this.manager = manager;
        this.manager.setName("batch");
        data.attach(manager);
        labels.attach(manager);
        this.data = data;
        this.labels = labels;
        this.size = size;
        this.dataBatchifier = dataBatchifier;
        this.labelBatchifier = labelBatchifier;
        this.progress = progress;
        this.progressTotal = progressTotal;
    }

    /**
     * Creates a new instance of {@code Batch} with the given manager, data and labels.
     *
     * @param manager the manager for the {@code Batch}
     * @param data the {@link NDList} containing the data
     * @param labels the {@link NDList} containing the labels
     * @param size (batchSize) the number of {@link Record}s in the batch
     * @param dataBatchifier the {@link Batchifier} that is used to split data
     * @param labelBatchifier the {@link Batchifier} that is used for split labels
     * @param progress the progress of the batch if it is part of some kind of iteration like a
     *     dataset iteration. Returns 0 if there is no iteration.
     * @param progressTotal the total or end value for the progress of the batch if it is part of
     * @param indices the indices used to extract the data and labels
     */
    public Batch(NDManager manager, NDList data, NDList labels, int size, Batchifier dataBatchifier, Batchifier labelBatchifier, long progress, long progressTotal, List<?> indices) {
        this.manager = manager;
        this.manager.setName("batch");
        data.attach(manager);
        labels.attach(manager);
        this.data = data;
        this.labels = labels;
        this.size = size;
        this.dataBatchifier = dataBatchifier;
        this.labelBatchifier = labelBatchifier;
        this.progress = progress;
        this.progressTotal = progressTotal;
        this.indices = indices;
    }

    public NDManager getManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDList getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDList getLabels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getProgress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getProgressTotal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Batch[] split(Device[] devices, boolean evenSplit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private NDList[] split(NDList list, Batchifier batchifier, int numOfSlices, boolean evenSplit) {
        if (batchifier == null) {
            throw new IllegalStateException("Split can only be called on a batch containing a batchifier");
        }
        return batchifier.split(list, numOfSlices, evenSplit);
    }

    public List<?> getIndices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
