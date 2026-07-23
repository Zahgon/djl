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
import ai.djl.nn.pooling.Pool;

/**
 * The model was introduced (and named for) Yann Lecun, for the purpose of recognizing handwritten
 * digits in images [LeNet5](http://yann.lecun.com/exdb/lenet/).
 *
 * @see <a href="https://d2l.djl.ai/chapter_convolutional-neural-networks/lenet.html">The D2L
 *     chapter on LeNet</a>
 */
public final class LeNet {

    private LeNet() {
    }

    public static Block leNet(Builder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LeNet.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct a {@link LeNet} object.
     */
    public static final class Builder {

        int numLayers = 4;

        int[] numChannels = { 6, 16, 120, 84 };

        long outSize = 10;

        Builder() {
        }

        public LeNet.Builder setNumChannels(int[] numChannels) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setOutSize(long outSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Block build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
