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

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Activation;
import ai.djl.nn.Block;
import ai.djl.nn.ParallelBlock;
import ai.djl.nn.SequentialBlock;
import ai.djl.nn.convolutional.Conv2d;
import ai.djl.nn.core.Linear;
import ai.djl.nn.pooling.Pool;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * GoogLeNet uses a stack of a total of 9 inception blocks and global average pooling to generate
 * its estimates. Maximum pooling between inception blocks reduced the dimensionality. The first
 * part is identical to AlexNet and LeNet, the stack of blocks is inherited from VGG and the global
 * average pooling avoids a stack of fully-connected layers at the end.
 *
 * <p>GoogLeNet paper from Christian Szegedy, Wei Liu, Yangqing Jia, Pierre Sermanet, Scott Reed,
 * Dragomir Anguelov, Dumitru Erhan, Vincent Vanhoucke, Andrew Rabinovich “Going Deeper with
 * Convolutions” https://arxiv.org/abs/1409.4842
 *
 * @see <a href="https://d2l.djl.ai/chapter_convolutional-modern/googlenet.html">The D2L chapter on
 *     GoogLeNet</a>
 */
public final class GoogLeNet {

    private GoogLeNet() {
    }

    public static Block googLeNet(Builder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // c1 - c4 are the number of output channels for each layer in the path
    public ParallelBlock inceptionBlock(int c1, int[] c2, int[] c3, int c4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GoogLeNet.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct a {@link GoogLeNet} object.
     */
    public static final class Builder {

        long outSize = 10;

        Builder() {
        }

        public Builder setOutSize(long outSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Block build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
