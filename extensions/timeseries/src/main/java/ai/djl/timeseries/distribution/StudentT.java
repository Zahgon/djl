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
import ai.djl.ndarray.NDManager;
import ai.djl.util.Preconditions;

/**
 * Student's t-test distribution.
 *
 * <p>Three arguments for this distribution. {@code mu} mean of the distribution, {@code sigma} the
 * standard deviations (scale), {@code nu} degrees of freedom.
 */
public class StudentT extends Distribution {

    private NDArray mu;

    private NDArray sigma;

    private NDArray nu;

    StudentT(Builder builder) {
        mu = builder.distrArgs.get("mu");
        sigma = builder.distrArgs.get("sigma");
        nu = builder.distrArgs.get("nu");
    }

    @Override
    public NDArray logProb(NDArray target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray sample(int numSamples) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray mean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder to construct a {@code NegativeBinomial}.
     */
    public static final class Builder extends DistributionBuilder<Builder> {

        @Override
        public Distribution build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Builder self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
