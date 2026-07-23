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
package ai.djl.mxnet.engine;

import ai.djl.mxnet.jna.JnaUtils;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.training.GradientCollector;

/**
 * {@code MxGradientCollector} is the MXNet implementation of {@link GradientCollector}.
 */
public final class MxGradientCollector implements GradientCollector {

    /**
     * Constructs an {@code MxGradientCollector} and enables training data collection for
     * backpropogation.
     */
    MxGradientCollector() {
        boolean prevRecordingState = setRecording(true);
        if (prevRecordingState) {
            throw new IllegalStateException("Autograd Recording is already set to True. " + "Please create autograd using try with resource ");
        }
        boolean prevTrainingState = setTraining(true);
        if (prevTrainingState) {
            throw new IllegalStateException("Autograd Training is already set to True. " + "Please create autograd using try with resource ");
        }
    }

    public static boolean isRecording() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isTraining() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean setRecording(boolean isRecording) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean setTraining(boolean isTraining) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Symbol getSymbol(NDManager manager, NDArray array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void backward(NDArray array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Computes the gradients of the NDArray w.r.t variables.
     *
     * @param array the target/head array to run backward on
     * @param retainGraph whether to retain the computation graph for another backward pass on the
     *     same graph. By default the computation history is cleared.
     */
    private void backward(NDArray array, boolean retainGraph) {
        JnaUtils.autogradBackward(new NDList(array), retainGraph ? 1 : 0);
    }

    @Override
    public void zeroGradients() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
