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
package ai.djl.training.evaluator;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.types.DataType;
import ai.djl.util.Pair;
import java.util.stream.IntStream;

/**
 * {@code TopKAccuracy} is an {@link Evaluator} that computes the accuracy of the top k predictions.
 *
 * <p>{@code TopKAccuracy} differs from {@link AbstractAccuracy} in that it considers the prediction
 * to be `True` as long as the ground truth label is in the top K predicated labels. If `top_k = 1`,
 * then {@code TopKAccuracy} is identical to {@code Accuracy}.
 */
public class TopKAccuracy extends AbstractAccuracy {

    private int topK;

    /**
     * Creates a {@code TopKAccuracy} instance.
     *
     * @param name the accuracy name, default "Top_K_Accuracy"
     * @param topK the value of K
     */
    public TopKAccuracy(String name, int topK) {
        super(name);
        if (topK > 1) {
            this.topK = topK;
        } else {
            throw new IllegalArgumentException("Please use TopKAccuracy with topK more than 1");
        }
    }

    /**
     * Creates an instance of {@code TopKAccuracy} evaluator that computes topK accuracy across axis
     * 1 along the 0th index.
     *
     * @param topK the value of K
     */
    public TopKAccuracy(int topK) {
        this("Top_" + topK + "_Accuracy", topK);
    }

    @Override
    protected Pair<Long, NDArray> accuracyHelper(NDList labels, NDList predictions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
