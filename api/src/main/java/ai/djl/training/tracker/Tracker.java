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

/**
 * A {@code Tracker} represents a hyperparameter that changes gradually through the training
 * process.
 *
 * @see <a href="https://d2l.djl.ai/chapter_optimization/lr-scheduler.html">For tracking learning
 *     rates, the D2L chapter on learning rate scheduling</a>
 */
public interface Tracker extends ParameterTracker {

    /**
     * Fetches the value after the given number of steps/updates.
     *
     * @param numUpdate the total number of steps/updates
     * @return this {@code Builder}
     */
    float getNewValue(int numUpdate);

    @Override
    default float getNewValue(String parameterId, int numUpdate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static FactorTracker.Builder factor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static WarmUpTracker.Builder warmUp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static MultiFactorTracker.Builder multiFactor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CosineTracker.Builder cosine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CyclicalTracker.Builder cyclical() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Tracker fixed(float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
