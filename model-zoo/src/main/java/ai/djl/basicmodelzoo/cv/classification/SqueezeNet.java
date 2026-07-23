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

import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Activation;
import ai.djl.nn.Block;
import ai.djl.nn.Blocks;
import ai.djl.nn.ParallelBlock;
import ai.djl.nn.SequentialBlock;
import ai.djl.nn.convolutional.Conv2d;
import ai.djl.nn.norm.Dropout;
import ai.djl.nn.pooling.Pool;
import java.util.Arrays;

/**
 * {@code SqueezeNet} contains a generic implementation of Squeezenet adapted from [torchvision
 * implmentation](https://github.com/pytorch/vision/blob/master/torchvision/models/squeezenet.py)
 *
 * <p>Squeezenet is an efficient NN used for Image classification. It provides both performance
 * boost and a tiny size. It's a good choice to adopt squeezenet for application runs on Mobile or
 * Edge devices. Implementing the original squeezenet from Forrest N. Iandola, Song Han, Matthew W.
 * Moskewicz, Khalid Ashraf, William J. Dally, Kurt Keutzer. "SQUEEZENET: ALEXNET-LEVEL ACCURACY
 * WITH 50X FEWER PARAMETERS AND 0.5MB MODEL SIZE"
 */
public final class SqueezeNet {

    private SqueezeNet() {
    }

    static Block fire(int squeezePlanes, int expand1x1Planes, int expand3x3Planes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block squeezenet(int outSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
