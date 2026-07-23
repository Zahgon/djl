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
package ai.djl.training.tracker;

/**
 * Polynomial decay {@link Tracker}.
 *
 * @see Tracker
 */
public class PolynomialDecayTracker implements Tracker {

    private float baseValue;

    private float endLearningRate;

    private int decaySteps;

    private float power;

    /**
     * Builds a PolynomialDecayTracker.
     *
     * @param builder parameters
     */
    public PolynomialDecayTracker(Builder builder) {
        if (Float.isNaN(builder.endLearningRate)) {
            throw new IllegalArgumentException("End learning rate is not set.");
        }
        if (builder.decaySteps <= 0) {
            throw new IllegalArgumentException("Decay steps is not set.");
        }
        this.baseValue = builder.baseValue;
        this.endLearningRate = builder.endLearningRate;
        this.decaySteps = builder.decaySteps;
        this.power = builder.power;
    }

    @Override
    public float getNewValue(int numUpdate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for PolynomialDecayTracker.
     */
    public static final class Builder {

        private float baseValue;

        private float endLearningRate = Float.NaN;

        private int decaySteps = -1;

        private float power = 1f;

        private Builder() {
        }

        public Builder setBaseValue(float baseValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setEndLearningRate(float endLearningRate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setDecaySteps(int decaySteps) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optPower(float power) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public PolynomialDecayTracker build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
