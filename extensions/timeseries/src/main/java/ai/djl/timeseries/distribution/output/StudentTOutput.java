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

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.timeseries.distribution.Distribution;
import ai.djl.timeseries.distribution.StudentT;
import ai.djl.util.PairList;

/**
 * {@code StudentTOutput} is a {@link DistributionOutput} for the Student's t-test distribution.
 */
public class StudentTOutput extends DistributionOutput {

    /**
     * Construct a negative binomial output with two arguments, {@code mu} and {@code sigma}.
     */
    public StudentTOutput() {
        argsDim = new PairList<>(3);
        argsDim.add("mu", 1);
        argsDim.add("sigma", 1);
        argsDim.add("nu", 1);
    }

    @Override
    public NDList domainMap(NDList arrays) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Distribution.DistributionBuilder<?> distributionBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
