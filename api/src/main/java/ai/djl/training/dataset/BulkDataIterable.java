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
package ai.djl.training.dataset;

import ai.djl.Device;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.translate.Batchifier;
import ai.djl.translate.Pipeline;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ExecutorService;

/**
 * BulkDataIterable specializes DataIterable in using {@link ArrayDataset#getByRange(NDManager,
 * long, long)} or {@link ArrayDataset#getByIndices(NDManager, long...)} to create {@link Batch}
 * instances more efficiently.
 */
public class BulkDataIterable extends DataIterable {

    /**
     * Creates a new instance of {@code BulkDataIterable} with the given parameters.
     *
     * @param dataset the dataset to iterate on
     * @param manager the manager to create the arrays
     * @param sampler a sampler to sample data with
     * @param dataBatchifier a batchifier for data
     * @param labelBatchifier a batchifier for labels
     * @param pipeline the pipeline of transforms to apply on the data
     * @param targetPipeline the pipeline of transforms to apply on the labels
     * @param executor an {@link ExecutorService}
     * @param preFetchNumber the number of samples to prefetch
     * @param device the {@link Device}
     */
    public BulkDataIterable(ArrayDataset dataset, NDManager manager, Sampler sampler, Batchifier dataBatchifier, Batchifier labelBatchifier, Pipeline pipeline, Pipeline targetPipeline, ExecutorService executor, int preFetchNumber, Device device) {
        super(dataset, manager, sampler, dataBatchifier, labelBatchifier, pipeline, targetPipeline, executor, preFetchNumber, device);
    }

    @Override
    protected Batch fetch(List<Long> indices, int progress) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isRange(List<Long> indices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
