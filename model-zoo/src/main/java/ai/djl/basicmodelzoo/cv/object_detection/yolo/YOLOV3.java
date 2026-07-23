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
package ai.djl.basicmodelzoo.cv.object_detection.yolo;

import ai.djl.modality.cv.Image;
import ai.djl.modality.cv.util.NDImageUtils;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.AbstractBlock;
import ai.djl.nn.Activation;
import ai.djl.nn.Block;
import ai.djl.nn.Blocks;
import ai.djl.nn.ParallelBlock;
import ai.djl.nn.SequentialBlock;
import ai.djl.nn.convolutional.Conv2d;
import ai.djl.nn.core.Linear;
import ai.djl.nn.norm.BatchNorm;
import ai.djl.nn.pooling.Pool;
import ai.djl.training.ParameterStore;
import ai.djl.util.PairList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * {@code YOLOV3} contains a generic implementation of <a
 * href="https://github.com/bubbliiiing/yolo3-pytorch">yolov3</a> (Original author bubbliiiing).
 *
 * <p>Yolov3 is a fast and accurate model for ObjectDetection tasks.
 *
 * @see <a href="https://arxiv.org/abs/1804.02767">for more information and knowledge about
 *     yolov3</a>
 */
public final class YOLOV3 extends AbstractBlock {

    private static final byte VERSION = 1;

    // backBone of YOLOv3
    private SequentialBlock darkNet53;

    private Block lastLayer0;

    private Block layer0Output;

    private Block lastLayer1Conv;

    private Block lastLayer1UpSample;

    private Block lastLayer1;

    private Block layer1Output;

    private Block lastLayer2Conv;

    private Block lastLayer2UpSample;

    private Block lastLayer2;

    private Block layer2Output;

    static final int[] REPEATS = { 1, 2, 8, 8, 4 };

    // the repeat times of the darkNet53 residual units
    static final int[] FILTERS = { 32, 64, 128, 256, 512, 1024 };

    // the filters of darkNet53 residual units
    private YOLOV3(Builder builder) {
        super(VERSION);
        darkNet53 = addChildBlock("darkNet53", darkNet53(builder, true));
        lastLayer0 = addChildBlock("lastLayer0", makeLastLayers(FILTERS[4], FILTERS[5], builder.batchNormMomentum, builder.leakyAlpha));
        layer0Output = addChildBlock("layer0Output", makeOutputLayers(FILTERS[5], 3 * (builder.numClasses + 5), builder.batchNormMomentum, builder.leakyAlpha));
        lastLayer1Conv = addChildBlock("lastLayer1Conv", convolutionBlock(256, 1, builder.batchNormMomentum, builder.leakyAlpha));
        lastLayer1UpSample = addChildBlock("lastLayer1UpSample", upSampleBlockNearest());
        lastLayer1 = addChildBlock("lastLayer1", makeLastLayers(FILTERS[3], FILTERS[4], builder.batchNormMomentum, builder.leakyAlpha));
        layer1Output = addChildBlock("layer1Output", makeOutputLayers(FILTERS[4], 3 * (builder.numClasses + 5), builder.batchNormMomentum, builder.leakyAlpha));
        lastLayer2Conv = addChildBlock("lastLayer2Conv", convolutionBlock(128, 1, builder.batchNormMomentum, builder.leakyAlpha));
        lastLayer2UpSample = addChildBlock("lastLayer2UpSample", upSampleBlockNearest());
        lastLayer2 = addChildBlock("lastLayer2", makeLastLayers(FILTERS[2], FILTERS[3], builder.batchNormMomentum, builder.leakyAlpha));
        layer2Output = addChildBlock("layer2Output", makeOutputLayers(FILTERS[3], 3 * (builder.numClasses + 5), builder.batchNormMomentum, builder.leakyAlpha));
    }

    public static Block upSampleBlockNearest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block convolutionBlock(int filters, int kernel, float batchNormMomentum, float leakyAlpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block makeLastLayers(int filtersIn, int filtersOut, float batchNormMomentum, float leakyAlpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block makeOutputLayers(int filtersOut, int outClass, float batchNormMomentum, float leakyAlpha) {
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
    public void initializeChildBlocks(NDManager manager, DataType dataType, Shape... inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block basicBlock(int filters, float batchNormMomentum, float leakyAlpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block makeLayer(int filters, int repeats, float batchNormMomentum, float leakyAlpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static SequentialBlock darkNet53(Builder builder, boolean setReturnIntermediate) {
        SequentialBlock darkNet53 = new SequentialBlock();
        // return interMediate results;
        darkNet53.setReturnIntermediate(setReturnIntermediate);
        darkNet53.add(Conv2d.builder().setFilters(FILTERS[0]).optPadding(new Shape(1, 1)).setKernelShape(new Shape(3, 3)).build()).add(BatchNorm.builder().optEpsilon(2E-5f).optMomentum(builder.batchNormMomentum).build()).add(Activation.leakyReluBlock(builder.leakyAlpha)).add(makeLayer(FILTERS[1], REPEATS[0], builder.batchNormMomentum, builder.leakyAlpha)).add(makeLayer(FILTERS[2], REPEATS[1], builder.batchNormMomentum, builder.leakyAlpha)).add(makeLayer(FILTERS[3], REPEATS[2], builder.batchNormMomentum, builder.leakyAlpha)).add(makeLayer(FILTERS[4], REPEATS[3], builder.batchNormMomentum, builder.leakyAlpha)).add(makeLayer(FILTERS[5], REPEATS[4], builder.batchNormMomentum, builder.leakyAlpha));
        return darkNet53;
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct a {@link YOLOV3} object.
     */
    public static final class Builder {

        int numClasses = 20;

        float batchNormMomentum = 0.9f;

        float leakyAlpha = 0.1f;

        int darkNetOutSize = 10;

        public Builder setNumClasses(int numClasses) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optBatchNormMomentum(float batchNormMomentum) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optLeakyAlpha(float leakyAlpha) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optDarkNetOutSize(int darkNetOutSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Block build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Block buildDarkNet() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
