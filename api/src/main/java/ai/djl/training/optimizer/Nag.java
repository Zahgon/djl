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
import ai.djl.util.Preconditions;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * {@code Nag} is a Nesterov accelerated gradient optimizer.
 *
 * <p>This optimizer updates each weight by:<br>
 * \( state = momentum * state + grad + wd *weight\)<br>
 * \( weight = weight - (lr * (grad + momentum * state))<br>
 */
public class Nag extends Optimizer {

    private ParameterTracker learningRateTracker;

    private float momentum;

    private Map<String, Map<Device, NDArray>> momentumStates;

    /**
     * Creates a new instance of {@code Nag} optimizer.
     *
     * @param builder the builder to create a new instance of {@code Nag} optimizer
     */
    protected Nag(Builder builder) {
        super(builder);
        learningRateTracker = builder.learningRateTracker;
        momentum = builder.momentum;
        momentumStates = new ConcurrentHashMap<>();
    }

    @Override
    public void update(String parameterId, NDArray weight, NDArray grad) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct an {@link Nag} object.
     */
    public static final class Builder extends OptimizerBuilder<Builder> {

        ParameterTracker learningRateTracker;

        float momentum;

        Builder() {
        }

        public Builder setLearningRateTracker(ParameterTracker learningRateTracker) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setMomentum(float momentum) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Builder self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Nag build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
