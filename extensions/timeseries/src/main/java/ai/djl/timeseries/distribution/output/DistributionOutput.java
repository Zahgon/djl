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
package ai.djl.timeseries.distribution.output;

import ai.djl.ndarray.NDList;
import ai.djl.timeseries.distribution.Distribution;
import ai.djl.util.PairList;

/**
 * A class to construct a distribution given the output of a network.
 */
public abstract class DistributionOutput {

    protected PairList<String, Integer> argsDim;

    private float valueInSupport;

    public float getValueInSupport() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ArgProj getArgsProj() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ArgProj getArgsProj(String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String[] getArgsArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert arguments to the right shape and domain. The domain depends on the type of
     * distribution, while the correct shape is obtained by reshaping the trailing axis in such a
     * way that the returned tensors define a distribution of the right event_shape.
     *
     * <p>This function is usually used as the lambda of the Lambda block.
     *
     * @param arrays the arguments
     * @return converted arguments
     */
    public abstract NDList domainMap(NDList arrays);

    /**
     * Return the associated {@code DistributionBuilder}, given the collection of constructor
     * arguments and, optionally, a scale tensor.
     *
     * @return the associated {@code DistributionBuilder}
     */
    public abstract Distribution.DistributionBuilder<?> distributionBuilder();
}
