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
 * VGG model from the "Very Deep Convolutional Networks for Large-Scale Image Recognition"
 * https://arxiv.org/abs/1409.1556 paper.
 *
 * @see <a href="https://d2l.djl.ai/chapter_convolutional-modern/vgg.html">The D2L chapter on
 *     VGG</a>
 */
public final class VGG {

    private VGG() {
    }

    public static Block vgg(Builder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SequentialBlock vggBlock(int numConvs, int numChannels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct a {@link VGG} object.
     */
    public static final class Builder {

        int numLayers = 11;

        int[][] convArch = { { 1, 64 }, { 1, 128 }, { 2, 256 }, { 2, 512 }, { 2, 512 } };

        long outSize = 10;

        public VGG.Builder setNumLayers(int numLayers) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public VGG.Builder setConvArch(int[][] convArch) {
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
