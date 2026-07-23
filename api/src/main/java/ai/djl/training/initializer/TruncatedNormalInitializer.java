/*
 * Copyright 2020 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.training.initializer;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.index.NDIndex;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;

/**
 * Naive implementation of a truncated normal initializer. Simply samples from a normal distribution
 * and throws away anything outside two standard deviations.
 *
 * @see <a
 *     href="https://en.wikipedia.org/wiki/Truncated_normal_distribution">https://en.wikipedia.org/wiki/Truncated_normal_distribution</a>
 */
@SuppressWarnings("unused")
public class TruncatedNormalInitializer implements Initializer {

    private final float sigma;

    /**
     * Creates an instance of {@code TruncatedNormalInitializer} with a default sigma of 0.01.
     */
    public TruncatedNormalInitializer() {
        this(0.01f);
    }

    /**
     * Creates a TruncatedNormalInitializer initializer.
     *
     * @param sigma the standard deviation of the truncated normal distribution. Values outside
     *     (-2σ, 2σ) will be rejected.
     */
    public TruncatedNormalInitializer(final float sigma) {
        this.sigma = sigma;
    }

    @Override
    public NDArray initialize(final NDManager baseManager, final Shape shape, final DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
