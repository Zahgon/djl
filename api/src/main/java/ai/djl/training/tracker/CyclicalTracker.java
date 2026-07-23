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
package ai.djl.training.tracker;

import ai.djl.util.Preconditions;

/**
 * {@code CyclicalTracker} is an implementation of {@link Tracker} which is a policy of learning
 * rate adjustment that increases the learning rate off a base value in a cyclical nature, as
 * detailed in the paper <a href="https://arxiv.org/abs/1506.01186">Cyclical Learning Rates for
 * Training Neural Networks</a>.
 */
public class CyclicalTracker implements Tracker {

    private float baseValue;

    private float maxValue;

    private int stepSizeUp;

    private int stepSizeDown;

    private int totalSize;

    private float stepRatio;

    private ScaleFunction scaleFunction;

    private boolean scaleModeCycle;

    /**
     * Creates a new instance of {@code CyclicalTracker}.
     *
     * @param builder the builder to create a new instance of {@code CyclicalTracker}
     */
    public CyclicalTracker(Builder builder) {
        this.baseValue = builder.baseValue;
        this.maxValue = builder.maxValue;
        this.stepSizeUp = builder.stepSizeUp;
        this.stepSizeDown = builder.stepSizeDown > 0 ? builder.stepSizeDown : builder.stepSizeUp;
        this.totalSize = this.stepSizeUp + this.stepSizeDown;
        this.stepRatio = (float) this.stepSizeUp / this.totalSize;
        if (builder.scaleFunction != null) {
            this.scaleFunction = builder.scaleFunction;
            this.scaleModeCycle = builder.scaleModeCycle;
        } else {
            switch(builder.mode) {
                case TRIANGULAR:
                    this.scaleFunction = new TriangularScaleFunction();
                    this.scaleModeCycle = true;
                    break;
                case TRIANGULAR2:
                    this.scaleFunction = new Triangular2ScaleFunction();
                    this.scaleModeCycle = true;
                    break;
                case EXP_RANGE:
                    this.scaleFunction = new ExpRangeScaleFunction(builder.gamma);
                    this.scaleModeCycle = false;
                    break;
                default:
                    throw new UnsupportedOperationException("Unsupported Cyclical mode.");
            }
        }
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public float getNewValue(int numUpdate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct an {@link CyclicalTracker} object.
     */
    public static final class Builder {

        private float baseValue = 0.001f;

        private float maxValue = 0.006f;

        private int stepSizeUp = 2000;

        private int stepSizeDown;

        private CyclicalMode mode = CyclicalMode.TRIANGULAR;

        private ScaleFunction scaleFunction;

        private boolean scaleModeCycle = true;

        private float gamma = 1f;

        private Builder() {
        }

        public Builder optBaseValue(float baseValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optMaxValue(float maxValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optStepSizeUp(int stepSizeUp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optStepSizeDown(int stepSizeDown) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optMode(CyclicalMode mode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optGamma(float gamma) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optScaleFunction(ScaleFunction scaleFunction) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optScaleModeCycle(boolean scaleModeCycle) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CyclicalTracker build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * {@code CyclicalTracker} provides three predefined cyclical modes and can be selected by this
     * enum.
     *
     * <ul>
     *   <li>TRIANGULAR: A basic triangular cycle without amplitude scaling.
     *   <li>TRIANGULAR2: A basic triangular cycle that scales initial amplitude by half each cycle.
     *   <li>EXP_RANGE: A cycle that scales initial amplitude by (gamma<sup>cycleIterations</sup>)
     *       at each cycle iteration.
     * </ul>
     */
    public enum CyclicalMode {

        TRIANGULAR, TRIANGULAR2, EXP_RANGE
    }

    /**
     * {@code ScaleFunction} is an interface to implement a custom scale function.
     */
    public interface ScaleFunction {

        /**
         * Custom scaling policy. Return value has to satisfy 0&lt;=func(steps)&lt;=1 for all
         * steps&gt;1.
         *
         * @param steps current cycles if {@code scaleModeCycle} is true; input update number if it
         *     is false
         * @return scale ratio
         */
        float func(int steps);
    }

    private static final class TriangularScaleFunction implements ScaleFunction {

        @Override
        public float func(int steps) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class Triangular2ScaleFunction implements ScaleFunction {

        @Override
        public float func(int steps) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class ExpRangeScaleFunction implements ScaleFunction {

        float gamma;

        ExpRangeScaleFunction(float gamma) {
            this.gamma = gamma;
        }

        @Override
        public float func(int steps) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
