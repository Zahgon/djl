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
package ai.djl.timeseries.distribution;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.timeseries.distribution.output.DistributionOutput;
import ai.djl.training.loss.Loss;

/**
 * {@code DistributionLoss} calculates loss for a given distribution.
 *
 * <p>Distribution Loss is calculated by {@link Distribution#logProb(NDArray)} at label point
 */
public class DistributionLoss extends Loss {

    private DistributionOutput distrOutput;

    /**
     * Calculates Distribution Loss between the label and distribution.
     *
     * @param name the name of the loss
     * @param distrOutput the {@link DistributionOutput} to construct the target distribution
     */
    public DistributionLoss(String name, DistributionOutput distrOutput) {
        super(name);
        this.distrOutput = distrOutput;
    }

    @Override
    public NDArray evaluate(NDList labels, NDList predictions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
