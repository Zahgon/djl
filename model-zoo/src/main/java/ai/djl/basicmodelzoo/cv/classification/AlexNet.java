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
import ai.djl.nn.core.Linear;
import ai.djl.nn.norm.Dropout;
import ai.djl.nn.pooling.Pool;

/**
 * {@code AlexNet} contains a generic implementation of AlexNet adapted from [torchvision
 * implmentation](https://github.com/pytorch/vision/blob/master/torchvision/models/alexnet.py)
 *
 * <p>AlexNet model from the "One weird trick..." https://arxiv.org/abs/1404.5997 paper.
 *
 * @see <a href="https://d2l.djl.ai/chapter_convolutional-modern/alexnet.html">The D2L chapter on
 *     AlexNet</a>
 */
public final class AlexNet {

    private AlexNet() {
    }

    public static Block alexNet(Builder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AlexNet.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct a {@link AlexNet} object.
     */
    public static final class Builder {

        float dropOutRate = 0.5f;

        int numLayers = 7;

        int[] numChannels = { 96, 256, 384, 384, 256, 4096, 4096 };

        long outSize = 10;

        Builder() {
        }

        public AlexNet.Builder setDropOutRate(float dropOutRate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public AlexNet.Builder setNumChannels(int[] numChannels) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public AlexNet.Builder setOutSize(long outSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Block build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
