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
package ai.djl.basicmodelzoo.cv.object_detection.ssd;

import ai.djl.MalformedModelException;
import ai.djl.modality.cv.MultiBoxPrior;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.AbstractBlock;
import ai.djl.nn.Activation;
import ai.djl.nn.Block;
import ai.djl.nn.LambdaBlock;
import ai.djl.nn.SequentialBlock;
import ai.djl.nn.convolutional.Conv2d;
import ai.djl.nn.norm.BatchNorm;
import ai.djl.nn.pooling.Pool;
import ai.djl.training.ParameterStore;
import ai.djl.util.PairList;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * {@code SingleShotDetection} is an implementation of {@link Block} that implements a Single Shot
 * Detection (SSD) model for object detection.
 */
public final class SingleShotDetection extends AbstractBlock {

    private static final byte VERSION = 2;

    private List<Block> features;

    private List<Block> classPredictionBlocks;

    private List<Block> anchorPredictionBlocks;

    private List<MultiBoxPrior> multiBoxPriors;

    private int numClasses;

    private SingleShotDetection(Builder builder) {
        super(VERSION);
        features = builder.features;
        features.forEach((block) -> addChildBlock(block.getClass().getSimpleName(), block));
        numClasses = builder.numClasses;
        classPredictionBlocks = builder.classPredictionBlocks;
        classPredictionBlocks.forEach((block) -> addChildBlock(block.getClass().getSimpleName(), block));
        anchorPredictionBlocks = builder.anchorPredictionBlocks;
        anchorPredictionBlocks.forEach((block) -> addChildBlock(block.getClass().getSimpleName(), block));
        multiBoxPriors = builder.multiBoxPriors;
    }

    @Override
    protected NDList forwardInternal(ParameterStore parameterStore, NDList inputs, boolean training, PairList<String, Object> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private NDArray concatPredictions(NDList output) {
        // transpose and batch flatten
        NDArray[] flattenOutput = output.stream().map(array -> array.transpose(0, 2, 3, 1).reshape(array.size(0), -1)).toArray(NDArray[]::new);
        return NDArrays.concat(new NDList(flattenOutput), 1);
    }

    @Override
    public Shape[] getOutputShapes(Shape[] inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Shape concatShape(Shape shape, Shape concat, int axis) {
        if (shape.dimension() == 0) {
            return concat;
        }
        if (shape.dimension() != concat.dimension()) {
            throw new IllegalArgumentException("Shapes must have same dimensions");
        }
        long[] dimensions = new long[shape.dimension()];
        for (int i = 0; i < shape.dimension(); i++) {
            if (axis == i) {
                dimensions[i] = shape.get(i) + concat.get(i);
            } else {
                if (shape.get(i) != concat.get(i)) {
                    throw new UnsupportedOperationException("These shapes cannot be concatenated along axis " + i);
                }
                dimensions[i] = shape.get(i);
            }
        }
        return new Shape(dimensions);
    }

    @Override
    public void initialize(NDManager manager, DataType dataType, Shape... inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void loadMetadata(byte loadVersion, DataInputStream is) throws IOException, MalformedModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SequentialBlock getDownSamplingBlock(int numFilters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Conv2d getClassPredictionBlock(int numAnchors, int numClasses) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Conv2d getAnchorPredictionBlock(int numAnchors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct a {@link SingleShotDetection}.
     */
    public static class Builder {

        private Block network;

        private int numFeatures = -1;

        private List<Block> features;

        private List<List<Float>> sizes;

        private List<List<Float>> ratios;

        private List<Block> classPredictionBlocks = new ArrayList<>();

        private List<Block> anchorPredictionBlocks = new ArrayList<>();

        private List<MultiBoxPrior> multiBoxPriors = new ArrayList<>();

        private int numClasses;

        private boolean globalPool = true;

        Builder() {
        }

        public Builder setSizes(List<List<Float>> sizes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setRatios(List<List<Float>> ratios) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setNumClasses(int numClasses) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setBaseNetwork(Block network) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setNumFeatures(int numFeatures) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optFeatures(List<Block> features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optGlobalPool(boolean globalPool) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SingleShotDetection build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
