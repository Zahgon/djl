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
package ai.djl.timeseries.transform;

import ai.djl.ndarray.NDArray;
import java.util.ArrayList;
import java.util.List;

/**
 * Sampler used for prediction.
 */
public class PredictionSplitSampler extends InstanceSampler {

    private boolean allowEmptyInterval;

    /**
     * Constructs a new instance of {@code PredictionSplitSampler}.
     *
     * @param axis the axis of the time series length
     * @param minPast minimal pastime length
     * @param minFuture minimal future time length
     * @param allowEmptyInterval whether allow to output an empty {@link NDArray}
     */
    public PredictionSplitSampler(int axis, int minPast, int minFuture, boolean allowEmptyInterval) {
        super(axis, minPast, minFuture);
        this.allowEmptyInterval = allowEmptyInterval;
    }

    @Override
    public List<Integer> call(NDArray ts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PredictionSplitSampler newTestSplitSampler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PredictionSplitSampler newValidationSplitSampler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
