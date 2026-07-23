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
package ai.djl.training.optimizer;

import ai.djl.Device;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.internal.NDArrayEx;
import ai.djl.training.tracker.ParameterTracker;
import ai.djl.training.tracker.Tracker;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * The {@code RMSProp} {@link Optimizer}.
 *
 * <p>Two versions of RMSProp are implemented.
 *
 * <p>If `centered = False`, the algorithm described in
 * http://www.cs.toronto.edu/~tijmen/csc321/slides/lecture_slides_lec6.pdf by Tieleman and Hinton,
 * 2012 is used.
 *
 * <p>If `centered = True`, the algorithm described in http://arxiv.org/pdf/1308.0850v5.pdf
 * (38)-(45) by Alex Graves, 2013 is used instead.
 *
 * <p>Default version is `centered = False`.
 *
 * <p>If `centered = False`:
 *
 * <p>RMSProp updates the weights using:<br>
 * <br>
 * \( var = rho * var + (1 - rho) * grad^2 \)<br>
 * \( weight -= learning_rate * (sqrt(v) + epsilon) \)<br>
 * <br>
 * If `centered = True`: \( mean = rho * mean + (1 - rho) * grad \)<br>
 * \( var = rho * var + (1 - rho) * grad^2 \)<br>
 * \( mom = mom^2 - lr * grad / sqrt(var - mean^2) + epsilon \)<br>
 * \( weight = mean / (sqrt(var) + epsilon) \)<br>
 * <br>
 * Grad represents the gradient, mean and var are the 1st and 2nd order moment estimates (mean and
 * variance), and mom is the momentum.
 *
 * @see <a href="https://d2l.djl.ai/chapter_optimization/rmsprop.html">The D2L chapter on
 *     RMSProp</a>
 */
public class RmsProp extends Optimizer {

    private ParameterTracker learningRateTracker;

    private float rho;

    private float momentum;

    private float epsilon;

    private boolean centered;

    private Map<String, Map<Device, NDArray>> means;

    private Map<String, Map<Device, NDArray>> variances;

    private Map<String, Map<Device, NDArray>> momentums;

    /**
     * Creates a new instance of {@code RMSProp} optimizer.
     *
     * @param builder the builder to create a new instance of {@code Adam} optimizer
     */
    protected RmsProp(Builder builder) {
        super(builder);
        learningRateTracker = builder.learningRateTracker;
        rho = builder.rho;
        momentum = builder.momentum;
        epsilon = builder.epsilon;
        centered = builder.centered;
        means = new ConcurrentHashMap<>();
        variances = new ConcurrentHashMap<>();
        momentums = new ConcurrentHashMap<>();
    }

    @Override
    public void update(String parameterId, NDArray weight, NDArray grad) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct an {@link RmsProp} object.
     */
    public static final class Builder extends OptimizerBuilder<Builder> {

        private ParameterTracker learningRateTracker = Tracker.fixed(0.001f);

        private float rho = 0.9f;

        private float momentum = 0.9f;

        private float epsilon = 1e-8f;

        private boolean centered;

        Builder() {
        }

        @Override
        protected Builder self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optLearningRateTracker(ParameterTracker learningRateTracker) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optRho(float rho) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optMomentum(float momentum) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optEpsilon(float epsilon) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optCentered(boolean centered) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RmsProp build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
