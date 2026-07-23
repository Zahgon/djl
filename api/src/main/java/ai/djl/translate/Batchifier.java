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

import ai.djl.ndarray.NDList;
import ai.djl.util.ClassLoaderUtils;
import java.io.Serializable;
import java.util.Arrays;
import java.util.stream.IntStream;

/**
 * An interface for different strategies to convert between {@link ai.djl.training.dataset.Record}
 * {@link NDList}s and {@link ai.djl.training.dataset.Batch} {@link NDList}.
 *
 * <p>Different implementations of {@code Batchifier} represent different ways of creating batches.
 * The most common would be the {@link StackBatchifier} that batchifies by creating a new batch axis
 * as axis 0. Another implementation could be a concatenated batchifier for sequence elements that
 * will concatenate the data elements along the time axis.
 */
public interface Batchifier extends Serializable {

    Batchifier STACK = new StackBatchifier();

    static Batchifier fromString(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts an array of {@link ai.djl.training.dataset.Record} {@link NDList}s into a combined
     * {@link ai.djl.training.dataset.Batch} NDList.
     *
     * <p>The size of the input array is the batch size. The data in each of the {@link NDList} are
     * assumed to be the same, and are batched together to form one batched {@link NDList}.
     *
     * @param inputs the input array of {@link NDList} where each element is a
     * @return the batchified {@link NDList}
     */
    NDList batchify(NDList[] inputs);

    /**
     * Splits a combined {@link ai.djl.training.dataset.Batch} {@link NDList} into it's constituent
     * {@link ai.djl.training.dataset.Record} {@link NDList}s.
     *
     * <p>This reverses the {@link #batchify(NDList[]) batchify} operation.
     *
     * @param inputs the {@link NDList} that needs to be 'unbatchified'
     * @return an array of NDLists, of size equal to batch size, where each NDList is one element
     *     from the batch of inputs
     */
    NDList[] unbatchify(NDList inputs);

    default NDList[] split(NDList list, int numOfSlices, boolean evenSplit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
