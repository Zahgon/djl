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
package ai.djl.basicmodelzoo.tabular;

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
import ai.djl.nn.LambdaBlock;
import ai.djl.nn.ParallelBlock;
import ai.djl.nn.SequentialBlock;
import ai.djl.nn.core.Linear;
import ai.djl.nn.core.SparseMax;
import ai.djl.nn.norm.BatchNorm;
import ai.djl.nn.norm.GhostBatchNorm;
import ai.djl.training.ParameterStore;
import ai.djl.util.Pair;
import ai.djl.util.PairList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * {@code TabNet} contains a generic implementation of TabNet adapted from
 * https://towardsdatascience.com/implementing-tabnet-in-pytorch-fc977c383279 (Original author
 * Samrat Thapa)
 *
 * <p>TabNet is a neural architecture for tabular dataset developed by the research team at Google
 * Cloud AI. It was able to achieve state_of_the_art results on several datasets in both regression
 * and classification problems. Another desirable feature of TabNet is interpretability. Contrary to
 * most of deep learning, where the neural networks act like black boxes, we can interpret which
 * features the models selects in case of TabNet.
 *
 * <p>see https://arxiv.org/pdf/1908.07442.pdf for more information about TabNet
 */
public final class TabNet extends AbstractBlock {

    private static final byte VERSION = 1;

    private Block firstStep;

    private List<Block> steps;

    private Block fullyConnected;

    private Block batchNorm;

    private int numD;

    private int numA;

    /**
     * Creates a {@link TabNet} instance with given builder.
     *
     * @param builder the builder to create TabNet
     */
    private TabNet(Builder builder) {
        super(VERSION);
        batchNorm = addChildBlock("batchNorm", BatchNorm.builder().optMomentum(builder.batchNormMomentum).build());
        List<Block> sharedBlocks = new ArrayList<>();
        for (int i = 0; i < builder.numShared; i++) {
            sharedBlocks.add(addChildBlock("sharedfc" + i, Linear.builder().setUnits(2L * (builder.numA + builder.numD)).build()));
        }
        firstStep = addChildBlock("featureTransformer", featureTransformer(sharedBlocks, builder.numD + builder.numA, builder.numIndependent, builder.virtualBatchSize, builder.batchNormMomentum));
        steps = new ArrayList<>();
        for (int i = 0; i < builder.numSteps - 1; i++) {
            steps.add(addChildBlock("steps" + (i + 1), new DecisionStep(builder.inputDim, builder.numD, builder.numA, sharedBlocks, builder.numIndependent, builder.virtualBatchSize, builder.batchNormMomentum)));
        }
        fullyConnected = addChildBlock("fullyConnected", Linear.builder().setUnits(builder.finalOutDim).build());
        this.numD = builder.numD;
        this.numA = builder.numA;
    }

    public static NDArray tabNetGLU(NDArray array, int units) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList tabNetGLU(NDList arrays, int units) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block tabNetGLUBlock(int units) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block gluBlock(Block sharedBlock, int outDim, int virtualBatchSize, float batchNormMomentum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block featureTransformer(List<Block> sharedBlocks, int outDim, int numIndependent, int virtualBatchSize, float batchNormMomentum) {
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
    protected void initializeChildBlocks(NDManager manager, DataType dataType, Shape... inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * AttentionTransformer is where the tabNet models learn the relationship between relevant
     * features, and decides which features to pass on to the feature transformer of the current
     * decision step.
     */
    public static final class AttentionTransformer extends AbstractBlock {

        private static final Byte VERSION = 1;

        private Block fullyConnected;

        private Block batchNorm;

        private Block sparseMax;

        /**
         * Creates an attentionTransformer Block with given parameters.
         *
         * @param inputDim the input Dimension of the TabNet
         * @param virtualBatchSize the virtual batch size for ghost batchNorm
         * @param batchNormMomentum the momentum for batchNorm layer
         */
        private AttentionTransformer(int inputDim, int virtualBatchSize, float batchNormMomentum) {
            super(VERSION);
            fullyConnected = addChildBlock("fullyConnected", Linear.builder().setUnits(inputDim).build());
            batchNorm = addChildBlock("ghostBatchNorm", GhostBatchNorm.builder().optVirtualBatchSize(virtualBatchSize).optMomentum(batchNormMomentum).build());
            sparseMax = addChildBlock("sparseMax", new SparseMax());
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
        protected void initializeChildBlocks(NDManager manager, DataType dataType, Shape... inputShapes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * DecisionStep is just combining featureTransformer and attentionTransformer together.
     */
    public static final class DecisionStep extends AbstractBlock {

        private static final Byte VERSION = 1;

        private Block featureTransformer;

        private Block attentionTransformer;

        /**
         * Creates a {@link DecisionStep} with given parameters.
         *
         * @param inputDim the number of input dimension for attentionTransformer
         * @param numD the number of dimension except attentionTransformer
         * @param numA the number of dimension for attentionTransformer
         * @param shared the shared fullyConnected layers
         * @param nInd the number of independent fullyConnected layers
         * @param virtualBatchSize the virtual batch size
         * @param batchNormMomentum the momentum for batchNorm layer
         */
        public DecisionStep(int inputDim, int numD, int numA, List<Block> shared, int nInd, int virtualBatchSize, float batchNormMomentum) {
            super(VERSION);
            this.featureTransformer = addChildBlock("featureTransformer", featureTransformer(shared, numD + numA, nInd, virtualBatchSize, batchNormMomentum));
            this.attentionTransformer = addChildBlock("attentionTransformer", new AttentionTransformer(inputDim, virtualBatchSize, batchNormMomentum));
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
        protected void initializeChildBlocks(NDManager manager, DataType dataType, Shape... inputShapes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * The Builder to construct a {@link TabNet} object.
     */
    public static class Builder {

        int inputDim = 128;

        int finalOutDim = 10;

        int numD = 64;

        int numA = 64;

        int numShared = 2;

        int numIndependent = 2;

        int numSteps = 5;

        int virtualBatchSize = 128;

        float batchNormMomentum = 0.9f;

        public Builder setInputDim(int inputDim) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setOutDim(int outDim) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optNumD(int numD) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optNumA(int numA) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optNumShared(int numShared) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optNumIndependent(int numIndependent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optNumSteps(int numSteps) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optVirtualBatchSize(int virtualBatchSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optBatchNormMomentum(float batchNormMomentum) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Block buildAttentionTransformer(int units) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Block build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
