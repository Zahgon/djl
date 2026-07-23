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
package ai.djl.basicmodelzoo.cv.classification;

import ai.djl.ndarray.NDList;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Activation;
import ai.djl.nn.Block;
import ai.djl.nn.Blocks;
import ai.djl.nn.ParallelBlock;
import ai.djl.nn.SequentialBlock;
import ai.djl.nn.convolutional.Conv2d;
import ai.djl.nn.core.Linear;
import ai.djl.nn.norm.BatchNorm;
import ai.djl.nn.pooling.Pool;
import java.util.Arrays;

/**
 * {@code ResNetV1} contains a generic implementation of ResNet adapted from
 * https://github.com/tornadomeet/ResNet/blob/master/symbol_resnet.py (Original author Wei Wu) by
 * Antti-Pekka Hynninen.
 *
 * <p>Implementing the original resnet ILSVRC 2015 winning network from Kaiming He, Xiangyu Zhang,
 * Shaoqing Ren, Jian Sun. "Deep Residual Learning for Image Recognition"
 *
 * @see <a href="https://d2l.djl.ai/chapter_convolutional-modern/resnet.html">The D2L chapter on
 *     ResNet</a>
 */
public final class ResNetV1 {

    private ResNetV1() {
    }

    public static Block residualUnit(int numFilters, final Shape stride, final boolean dimMatch, boolean bottleneck, float batchNormMomentum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SequentialBlock resnet(Builder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct a {@link ResNetV1} object.
     */
    public static final class Builder {

        int numLayers;

        int numStages;

        long outSize;

        float batchNormMomentum = 0.9f;

        Shape imageShape;

        boolean bottleneck;

        int[] units;

        int[] filters;

        Builder() {
        }

        public Builder setNumLayers(int numLayers) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setOutSize(long outSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optBatchNormMomentum(float batchNormMomentum) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setImageShape(Shape imageShape) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SequentialBlock build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
