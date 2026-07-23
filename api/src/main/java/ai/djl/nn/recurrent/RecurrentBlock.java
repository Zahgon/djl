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
package ai.djl.nn.recurrent;

import ai.djl.MalformedModelException;
import ai.djl.ndarray.types.LayoutType;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.AbstractBlock;
import ai.djl.nn.Block;
import ai.djl.nn.Parameter;
import ai.djl.nn.ParameterList;
import ai.djl.util.Pair;
import java.io.DataInputStream;
import java.io.IOException;

/**
 * {@code RecurrentBlock} is an abstract implementation of recurrent neural networks.
 *
 * <p>Recurrent neural networks are neural networks with hidden states. They are very popular for
 * natural language processing tasks, and other tasks which involve sequential data.
 *
 * <p>This [article](http://karpathy.github.io/2015/05/21/rnn-effectiveness/) written by Andrej
 * Karpathy provides a detailed explanation of recurrent neural networks.
 *
 * <p>Currently, vanilla RNN, LSTM and GRU are implemented, with both multi-layer and bidirectional
 * support.
 */
public abstract class RecurrentBlock extends AbstractBlock {

    private static final byte VERSION = 2;

    private static final LayoutType[] EXPECTED_LAYOUT = { LayoutType.BATCH, LayoutType.TIME, LayoutType.CHANNEL };

    protected long stateSize;

    protected float dropRate;

    protected int numLayers;

    protected int gates;

    protected boolean batchFirst;

    protected boolean hasBiases;

    protected boolean bidirectional;

    protected boolean returnState;

    /**
     * Creates a {@code RecurrentBlock} object.
     *
     * @param builder the {@code Builder} that has the necessary configurations
     */
    @SuppressWarnings("this-escape")
    public RecurrentBlock(BaseBuilder<?> builder) {
        super(VERSION);
        stateSize = builder.stateSize;
        dropRate = builder.dropRate;
        numLayers = builder.numLayers;
        batchFirst = builder.batchFirst;
        hasBiases = builder.hasBiases;
        bidirectional = builder.bidirectional;
        returnState = builder.returnState;
        Parameter.Type[] parameterTypes = hasBiases ? new Parameter.Type[] { Parameter.Type.WEIGHT, Parameter.Type.BIAS } : new Parameter.Type[] { Parameter.Type.WEIGHT };
        String[] directions = { "l" };
        if (builder.bidirectional) {
            directions = new String[] { "l", "r" };
        }
        String[] gateStrings = { "i2h", "h2h" };
        for (int i = 0; i < numLayers; i++) {
            for (Parameter.Type parameterType : parameterTypes) {
                for (String direction : directions) {
                    for (String gateString : gateStrings) {
                        String name = direction + '_' + i + '_' + gateString + '_' + parameterType.name();
                        addParameter(Parameter.builder().setName(name).setType(parameterType).build());
                    }
                }
            }
        }
    }

    @Override
    public Shape[] getOutputShapes(Shape[] inputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void beforeInitialize(Shape... inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void prepare(Shape[] inputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void loadMetadata(byte loadVersion, DataInputStream is) throws IOException, MalformedModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int getNumDirections() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct a {@link RecurrentBlock} type of {@link ai.djl.nn.Block}.
     */
    @SuppressWarnings("rawtypes")
    public abstract static class BaseBuilder<T extends BaseBuilder> {

        protected float dropRate;

        protected long stateSize;

        protected int numLayers;

        // set it true by default for usability
        protected boolean batchFirst = true;

        protected boolean hasBiases = true;

        protected boolean bidirectional;

        protected boolean returnState;

        protected RNN.Activation activation;

        public T optDropRate(float dropRate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T setStateSize(int stateSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T setNumLayers(int numLayers) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optBidirectional(boolean useBidirectional) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optBatchFirst(boolean batchFirst) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optHasBiases(boolean hasBiases) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optReturnState(boolean returnState) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected abstract T self();
    }
}
