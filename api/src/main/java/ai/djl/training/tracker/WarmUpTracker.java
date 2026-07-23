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

import ai.djl.TrainingDivergedException;

/**
 * A {@code WarmUpTracker} applies a simple warm-up before executing a main {@link Tracker}.
 *
 * @see <a href="https://d2l.djl.ai/chapter_optimization/lr-scheduler.html#warmup">For tracking
 *     learning rates, this section in the D2L chapter on learning rate scheduling</a>
 */
public final class WarmUpTracker implements Tracker {

    Tracker mainTracker;

    int warmUpSteps;

    float warmUpBeginValue;

    float warmUpFinalValue;

    Mode warmUpMode;

    /**
     * A tracker returns a new value based on the number of updates that have been performed.
     *
     * @param builder the builder that configures tracker options
     */
    WarmUpTracker(Builder builder) {
        this.mainTracker = builder.mainTracker;
        this.warmUpSteps = builder.warmUpSteps;
        this.warmUpBeginValue = builder.warmUpBeginValue;
        this.warmUpMode = builder.warmUpMode;
        this.warmUpFinalValue = mainTracker.getNewValue(0);
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    float getWarmUpValue(int numUpdate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public float getNewValue(int numUpdate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void checkValue(float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct a {@link WarmUpTracker}.
     */
    @SuppressWarnings("rawtypes")
    public static final class Builder {

        Tracker mainTracker;

        int warmUpSteps;

        float warmUpBeginValue;

        Mode warmUpMode = Mode.LINEAR;

        private Builder() {
        }

        public Builder setMainTracker(Tracker mainTracker) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optWarmUpSteps(int warmUpSteps) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optWarmUpBeginValue(float warmUpBeginValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optWarmUpMode(Mode warmUpMode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public WarmUpTracker build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An enum that enumerates the types of warm-up modes for a {@link WarmUpTracker}.
     */
    public enum Mode {

        LINEAR, CONSTANT
    }
}
