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
package ai.djl.translate;

import ai.djl.engine.EngineException;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import java.util.Arrays;
import java.util.stream.LongStream;

/**
 * {@code StackBatchifier} is used to merge a list of samples to form a mini-batch of NDArray(s).
 * The is default {@link Batchifier} for data loading.
 */
public class StackBatchifier implements Batchifier {

    private static final long serialVersionUID = 1L;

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

    /**
     * Splits an {@code NDArray} into the given number of slices along the given batch axis.
     *
     * <p>Usually used for data parallelism where each slice is sent to one device (i.e. GPU).
     *
     * @param array a batch of {@code NDArray}
     * @param numOfSlices the number of desired slices
     * @param evenSplit whether to force all slices to have the same number of elements
     * @return an NDList even if `numOfSlice` is 1
     */
    private NDList split(NDArray array, int numOfSlices, boolean evenSplit) {
        int batchSize = Math.toIntExact(array.size(0));
        if (batchSize < numOfSlices) {
            throw new IllegalArgumentException("Batch size(" + batchSize + ") is less then slice number(" + numOfSlices + ").");
        }
        if (evenSplit && batchSize % numOfSlices != 0) {
            throw new IllegalArgumentException("data with shape " + batchSize + " cannot be evenly split into " + numOfSlices + ". Use a batch size that's multiple of " + numOfSlices + " or set even_split=true to allow" + " uneven partitioning of data.");
        }
        if (evenSplit) {
            return array.split(numOfSlices);
        }
        int step = (int) Math.ceil((double) batchSize / numOfSlices);
        long[] indices = LongStream.range(1, numOfSlices).map(i -> i * step).toArray();
        return array.split(indices);
    }
}
