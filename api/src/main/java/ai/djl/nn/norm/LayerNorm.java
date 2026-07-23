/*
 * Copyright 2021 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.nn.norm;

import ai.djl.Device;
import ai.djl.MalformedModelException;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.internal.NDArrayEx;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.AbstractBlock;
import ai.djl.nn.Parameter;
import ai.djl.training.ParameterStore;
import ai.djl.util.PairList;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;

/**
 * Layer normalization works by normalizing the values of input data for each input sample to have
 * mean of 0 and variance of 1. Since this may alter the representation of a layer, two parameters
 * (\ (\gamma\) and \(\beta\)) are learned along the normalization process to respectively scale and
 * shift the normalized output (activations) to have any mean and variance so the network can
 * utilize non-linear transformations such as sigmoid function as described in the <a
 * href="https://arxiv.org/abs/1607.06450">paper</a>. During backpropagation, both \(\gamma\) and
 * \(\beta\) parameters are included following the chain-rule in derivation.
 *
 * <p>Citing the abstract of the paper: "Training state-of-the-art, deep neural networks is
 * computationally expensive. One way to reduce the training time is to normalize the activities of
 * the neurons. A recently introduced technique called batch normalization uses the distribution of
 * the summed input to a neuron over a mini-batch of training cases to compute a mean and variance
 * which are then used to normalize the summed input to that neuron on each training case. This
 * significantly reduces the training time in feed-forward neural networks. However, the effect of
 * batch normalization is dependent on the mini-batch size and it is not obvious how to apply it to
 * recurrent neural networks. In this paper, we transpose batch normalization into layer
 * normalization by computing the mean and variance used for normalization from all of the summed
 * inputs to the neurons in a layer on a single training case. Like batch normalization, we also
 * give each neuron its own adaptive bias and gain which are applied after the normalization but
 * before the non-linearity. Unlike batch normalization, layer normalization performs exactly the
 * same computation at training and test times. It is also straightforward to apply to recurrent
 * neural networks by computing the normalization statistics separately at each time step. Layer
 * normalization is very effective at stabilizing the hidden state dynamics in recurrent networks.
 * Empirically, we show that layer normalization can substantially reduce the training time compared
 * with previously published techniques."
 */
public class LayerNorm extends AbstractBlock {

    protected float epsilon;

    protected Shape normalizedShape;

    protected boolean center;

    protected boolean scale;

    protected int[] axis;

    protected Parameter gamma;

    protected Parameter beta;

    @SuppressWarnings("this-escape")
    protected LayerNorm(Builder builder) {
        epsilon = builder.epsilon;
        scale = builder.scale;
        center = builder.center;
        axis = builder.axis;
        // make gamma trainable if scale
        gamma = addParameter(Parameter.builder().setName("gamma").setType(Parameter.Type.GAMMA).optRequiresGrad(scale).build());
        // make beta trainable if center
        beta = addParameter(Parameter.builder().setName("beta").setType(Parameter.Type.BETA).optRequiresGrad(center).build());
    }

    public static NDList layerNorm(NDArray input, Shape normalizedShape, NDArray gamma, NDArray beta, float eps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected NDList forwardInternal(ParameterStore parameterStore, NDList inputs, boolean training, PairList<String, Object> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Shape[] getOutputShapes(Shape[] inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void beforeInitialize(Shape... inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void prepare(Shape[] inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void saveMetadata(DataOutputStream os) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void loadMetadata(byte loadVersion, DataInputStream is) throws IOException, MalformedModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct a {@link LayerNorm}.
     */
    public static class Builder {

        private float epsilon = 1E-5f;

        // private Shape normalizedShape;
        private boolean scale = true;

        private boolean center = true;

        private int[] axis;

        protected Builder() {
        }

        public Builder axis(int... axis) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optCenter(boolean val) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optScale(boolean val) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optEpsilon(float val) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public LayerNorm build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
