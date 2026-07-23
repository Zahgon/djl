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
package ai.djl.nn.core;

import ai.djl.Device;
import ai.djl.MalformedModelException;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.AbstractBlock;
import ai.djl.nn.Block;
import ai.djl.nn.Parameter;
import ai.djl.training.ParameterStore;
import ai.djl.util.PairList;
import ai.djl.util.Preconditions;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Collections;

/**
 * A LinearCollection block applies \(m\) linear transformations \(Y_i = X_i W_i + b_i\) for each
 * \(i \in [1, \ldots, m]\) and \(m = \prod_{j=1}^t s_j\). \(t\) is typically 1, so compared to a
 * {@link Linear} block, the involved shapes have typically one split dimension added which
 * separates the different linear transformations from each other. Another difference to a {@link
 * Linear} block is that the weight is not transposed (to align with the internally used algebraic
 * operation {@link NDArray#matMul(NDArray)} ).
 *
 * <p>It has the following shapes:
 *
 * <ul>
 *   <li>input X: [x_1, s_1, s_2, …, s_t, input_dim]
 *   <li>weight W: [s_1, s_2, …, s_t, input_dim, units]
 *   <li>Bias b: [s_1, s_2, …, s_t, units]
 *   <li>output Y: [x_1, s_1, s_2, …, s_t, units]
 * </ul>
 *
 * <p>The LinearCollection block should be constructed using {@link LinearCollection.Builder}.
 */
public class LinearCollection extends AbstractBlock {

    private static final byte VERSION = 1;

    private long units;

    private long inputFeatures;

    private Shape inputShape;

    private Parameter weight;

    private Parameter bias;

    private int[] shiftBatchAxis;

    private int[] reverseShiftBatchAxis;

    LinearCollection(Builder builder) {
        super(VERSION);
        units = builder.units;
        weight = addParameter(Parameter.builder().setName("weight").setType(Parameter.Type.WEIGHT).build());
        if (builder.bias) {
            bias = addParameter(Parameter.builder().setName("bias").setType(Parameter.Type.BIAS).build());
        }
    }

    @Override
    protected NDList forwardInternal(ParameterStore parameterStore, NDList inputs, boolean training, PairList<String, Object> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Shape[] getOutputShapes(Shape[] inputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PairList<String, Shape> describeInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void beforeInitialize(Shape... inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void prepare(Shape[] inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void saveMetadata(DataOutputStream os) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void loadMetadata(byte loadVersion, DataInputStream is) throws IOException, MalformedModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDList linear(NDArray input, NDArray weight, NDArray bias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct a {@link LinearCollection} type of {@link Block}.
     */
    public static final class Builder {

        private long units;

        private boolean bias = true;

        Builder() {
        }

        public Builder setUnits(long units) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optBias(boolean bias) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public LinearCollection build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
