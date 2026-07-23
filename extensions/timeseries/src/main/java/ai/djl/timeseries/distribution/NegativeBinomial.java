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
import ai.djl.ndarray.NDManager;
import ai.djl.util.Preconditions;

/**
 * Negative binomial distribution.
 *
 * <p>The distribution of the number of successes in a sequence of independent Bernoulli trials.
 *
 * <p>Two arguments for this distribution. {@code total_count} non-negative number of negative
 * Bernoulli trials to stop, {@code logits} Event log-odds for probabilities of success
 */
public final class NegativeBinomial extends Distribution {

    private NDArray totalCount;

    private NDArray logits;

    NegativeBinomial(Builder builder) {
        totalCount = builder.distrArgs.get("total_count");
        logits = builder.distrArgs.get("logits");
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

    private NDArray logSigmoid(NDArray x) {
        return x.mul(-1).exp().add(1).getNDArrayInternal().rdiv(1).log();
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
