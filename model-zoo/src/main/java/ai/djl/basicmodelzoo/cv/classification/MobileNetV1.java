/*
 * Copyright 2022 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
import ai.djl.nn.SequentialBlock;
import ai.djl.nn.convolutional.Conv2d;
import ai.djl.nn.core.Linear;
import ai.djl.nn.norm.BatchNorm;
import ai.djl.nn.pooling.Pool;

/**
 * {@code MobileNetV1} contains a generic implementation of Mobilenet adapted from
 * https://github.com/weiaicunzai/pytorch-cifar100/blob/master/models/mobilenet.py (Original author
 * weiaicunzai).
 *
 * <p>see https://arxiv.org/pdf/1704.04861.pdf for more information about MobileNet
 */
public final class MobileNetV1 {

    static final int[] FILTERS = { 32, 64, 128, 128, 256, 256, 512, 512, 1024, 1024 };

    private MobileNetV1() {
    }

    public static Block depthSeparableConv2d(int inputChannels, int outputChannels, int stride, Builder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block mobilenet(Builder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct a {@link MobileNetV1} object.
     */
    public static final class Builder {

        float batchNormMomentum = 0.9f;

        // width multiplier(also named alpha) defined in the paper
        float widthMultiplier = 1f;

        // 10 as default for basic datasets like cifar-10 or mnist
        long outSize = 10;

        Builder() {
        }

        public Builder optWidthMultiplier(float widthMultiplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optBatchNormMomentum(float batchNormMomentum) {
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
