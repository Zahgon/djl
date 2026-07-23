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
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/**
 * An {@code Optimizer} updates the weight parameters to minimize the loss function. {@code
 * Optimizer} is an abstract class that provides the base implementation for optimizers.
 *
 * @see <a href="https://d2l.djl.ai/chapter_optimization/index.html">The D2L chapters on
 *     optimization algorithms</a>
 */
public abstract class Optimizer {

    protected float rescaleGrad;

    protected float clipGrad;

    private float weightDecays;

    private int beginNumUpdate;

    private int numUpdate;

    private Map<String, Integer> updateCounts = new ConcurrentHashMap<>();

    /**
     * Creates a new instance of {@code Optimizer}.
     *
     * @param builder the builder used to create an instance of {@code Optimizer}
     */
    public Optimizer(OptimizerBuilder<?> builder) {
        this.rescaleGrad = builder.rescaleGrad;
        this.weightDecays = builder.weightDecays;
        this.clipGrad = builder.clipGrad;
        this.beginNumUpdate = builder.beginNumUpdate;
    }

    public static Sgd.Builder sgd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Nag.Builder nag() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Adam.Builder adam() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AdamW.Builder adamW() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RmsProp.Builder rmsprop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Adagrad.Builder adagrad() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Adadelta.Builder adadelta() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected float getWeightDecay() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int updateCount(String parameterId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Updates the parameters according to the gradients.
     *
     * @param parameterId the parameter to be updated
     * @param weight the weights of the parameter
     * @param grad the gradients
     */
    public abstract void update(String parameterId, NDArray weight, NDArray grad);

    protected NDArray withDefaultState(Map<String, Map<Device, NDArray>> state, String key, Device device, Function<String, NDArray> defaultFunction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct an {@link Optimizer}.
     */
    @SuppressWarnings("rawtypes")
    public abstract static class OptimizerBuilder<T extends OptimizerBuilder> {

        private float rescaleGrad = 1.0f;

        private float weightDecays;

        private float clipGrad = -1;

        private int beginNumUpdate;

        protected OptimizerBuilder() {
        }

        public T setRescaleGrad(float rescaleGrad) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optWeightDecays(float weightDecays) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optClipGrad(float clipGrad) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optBeginNumUpdate(int beginNumUpdate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected abstract T self();
    }
}
