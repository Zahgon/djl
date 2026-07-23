/*
 * Copyright 2020 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.basicmodelzoo.cv.classification;

import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Activation;
import ai.djl.nn.Block;
import ai.djl.nn.Blocks;
import ai.djl.nn.SequentialBlock;
import ai.djl.nn.convolutional.Conv2d;
import ai.djl.nn.norm.Dropout;
import ai.djl.nn.pooling.Pool;

/**
 * NiN uses convolutional layers with window shapes of 11×11 , 5×5 , and 3×3 , and the corresponding
 * numbers of output channels are the same as in AlexNet. Each NiN block is followed by a maximum
 * pooling layer with a stride of 2 and a window shape of 3×3 .
 *
 * <p>The conventional convolutional layer uses linear filters followed by a nonlinear activation
 * function to scan the input.
 *
 * <p>NiN model from the "Network In Network" http://arxiv.org/abs/1312.4400 paper.
 *
 * @see <a href="https://d2l.djl.ai/chapter_convolutional-modern/nin.html">The D2L chapter on
 *     NiN</a>
 */
public final class NiN {

    private NiN() {
    }

    public static Block niN(Builder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NiN.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SequentialBlock niNBlock(int numChannels, Shape kernelShape, Shape strideShape, Shape paddingShape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct a {@link NiN} object.
     */
    public static final class Builder {

        int numLayers = 4;

        int[] numChannels = { 96, 256, 384, 10 };

        float dropOutRate = 0.5f;

        Builder() {
        }

        public NiN.Builder setDropOutRate(float dropOutRate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public NiN.Builder setNumChannels(int[] numChannels) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Block build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
