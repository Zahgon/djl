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

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * {@code MultiFactorTracker} is an implementation of {@link Tracker} which returns piecewise
 * constant values for fixed numbers of steps. multiplicative factor, at an uneven interval of
 * steps, until it reaches a specified stop value.
 *
 * @see <a
 *     href="https://d2l.djl.ai/chapter_optimization/lr-scheduler.html#multi-factor-scheduler">For
 *     tracking learning rates, this section in the D2L chapter on learning rate scheduling</a>
 */
public class MultiFactorTracker implements Tracker {

    private static final Logger logger = LoggerFactory.getLogger(FactorTracker.class);

    private float baseValue;

    private int[] steps;

    private float factor;

    private int stepIndex;

    /**
     * Creates a new instance of {@code MultiFactorTracker}.
     *
     * @param builder the builder to create a new instance of {@code MultiFactorTracker}
     */
    public MultiFactorTracker(Builder builder) {
        this.baseValue = builder.baseValue;
        this.steps = builder.steps;
        this.factor = builder.factor;
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public float getNewValue(int numUpdate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct an {@link MultiFactorTracker} object.
     */
    public static final class Builder {

        float baseValue;

        int[] steps;

        float factor = 1;

        private Builder() {
        }

        public Builder setBaseValue(float baseValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setSteps(int[] steps) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optFactor(float factor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public MultiFactorTracker build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
