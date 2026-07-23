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

import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Activation;
import ai.djl.nn.Block;
import ai.djl.nn.Blocks;
import ai.djl.nn.ParallelBlock;
import ai.djl.nn.SequentialBlock;
import ai.djl.nn.convolutional.Conv2d;
import ai.djl.nn.norm.BatchNorm;
import ai.djl.nn.pooling.Pool;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * {@code MobileNetV2} contains a generic implementation of MobilenetV2 adapted from
 * https://github.com/weiaicunzai/pytorch-cifar100/blob/master/models/mobilenetv2.py (Original
 * author weiaicunzai).
 *
 * <p>see https://arxiv.org/pdf/1801.04381.pdf for more information about MobileNetV2
 */
public final class MobileNetV2 {

    public static final int FILTERLENGTH = 9;

    public static final int REPEATLENGTH = 9;

    public static final int STRIDELENGTH = 9;

    public static final int MULTILENGTH = 7;

    private MobileNetV2() {
    }

    public static Block linearBottleNeck(int inputChannels, int outputChannels, int stride, int t, float batchNormMomentum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block makeStage(int repeat, int inputChannels, int outputChannels, int stride, int t, float batchNormMomentum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block mobilenetV2(Builder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct a {@link MobileNetV2} object.
     */
    public static final class Builder {

        float batchNormMomentum = 0.9f;

        // 10 as default for basic datasets like cifar-10 or mnist
        long outSize = 10;

        int[] repeatTimes = { 1, 1, 2, 3, 4, 3, 3, 1, 1 };

        // repeatTimes(n) of each block defined in the paper
        int[] filters = { 32, 16, 24, 32, 64, 96, 160, 320, 1280 };

        // filters(c) of each Block defined in the paper
        int[] strides = { 2, 1, 2, 2, 2, 1, 2, 1, 1 };

        // strides(s) of each block defined in the paper
        int[] multiTimes = { 1, 6, 6, 6, 6, 6, 6 };

        // multipleTimes(t) of each linearBottleneck defined in the paper
        Builder() {
        }

        public Builder optBatchNormMomentum(float batchNormMomentum) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setOutSize(long outSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optFilters(int[] filters) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optRepeatTimes(int[] repeatTimes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optStrides(int[] strides) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optMultiTimes(int[] multiTimes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Block build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
