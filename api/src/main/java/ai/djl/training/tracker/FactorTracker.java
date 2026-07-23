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
package ai.djl.training.tracker;

import ai.djl.util.Preconditions;

/**
 * {@code FactorTracker} is an implementation of {@link Tracker} which is updated by a
 * multiplicative factor.
 *
 * @see <a href="https://d2l.djl.ai/chapter_optimization/lr-scheduler.html#factor-tracker">For
 *     tracking learning rates, this section in the D2L chapter on learning rate scheduling</a>
 */
public class FactorTracker implements Tracker {

    private float baseValue;

    private float factor;

    private int maxUpdates;

    /**
     * Creates a new instance of {@code FactorTracker}.
     *
     * @param builder the builder to create a new instance of {@code FactorTracker}
     */
    public FactorTracker(Builder builder) {
        this.baseValue = builder.baseValue;
        this.factor = builder.factor;
        this.maxUpdates = builder.maxUpdates;
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public float getNewValue(int numUpdate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct an {@link FactorTracker} object.
     */
    public static final class Builder {

        private float baseValue;

        private float factor;

        Float min;

        Integer maxUpdates;

        private Builder() {
        }

        public Builder setBaseValue(float baseValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setFactor(float factor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optMinValue(float min) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optMaxUpdates(int maxUpdates) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public FactorTracker build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
