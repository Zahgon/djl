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
package ai.djl.nn.convolutional;

import ai.djl.Device;
import ai.djl.MalformedModelException;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.types.LayoutType;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.AbstractBlock;
import ai.djl.nn.Block;
import ai.djl.nn.Parameter;
import ai.djl.training.ParameterStore;
import ai.djl.util.PairList;
import java.io.DataInputStream;
import java.io.IOException;

/**
 * Transposed convolution, also named fractionally-strided convolution <a
 * href="https://arxiv.org/pdf/1603.07285">Dumoulin &amp; Visin</a> or deconvolution <a
 * href="https://ieeexplore.ieee.org/document/7298965">Long et al., 2015</a>, serves this purpose.
 *
 * <p>The need for transposed convolutions generally arises from the desire to use a transformation
 * going in the opposite direction of a normal convolution, i.e., from something that has the shape
 * of the output of some convolution to something that has the shape of its input while maintaining
 * a connectivity pattern that is compatible with said convolution.
 *
 * <p>Current implementations of {@code Deconvolution} are {@link Conv1dTranspose} with input
 * dimension of {@link LayoutType#WIDTH} and {@link Conv2dTranspose} with input dimension of {@link
 * LayoutType#WIDTH} and {@link LayoutType#HEIGHT}. These implementations share the same core
 * principal as a {@code Deconvolution} layer does, with the difference being the number of input
 * dimension each operates on as denoted by {@code ConvXdTranspose} for {@code X} dimension(s).
 */
public abstract class Deconvolution extends AbstractBlock {

    protected Shape kernelShape;

    protected Shape stride;

    protected Shape padding;

    protected Shape outPadding;

    protected Shape dilation;

    protected int filters;

    protected int groups;

    protected boolean includeBias;

    protected Parameter weight;

    protected Parameter bias;

    /**
     * Creates a {@link Deconvolution} object.
     *
     * @param builder the {@code Builder} that has the necessary configurations
     */
    @SuppressWarnings("this-escape")
    public Deconvolution(DeconvolutionBuilder<?> builder) {
        kernelShape = builder.kernelShape;
        stride = builder.stride;
        padding = builder.padding;
        outPadding = builder.outPadding;
        dilation = builder.dilation;
        filters = builder.filters;
        groups = builder.groups;
        includeBias = builder.includeBias;
        weight = addParameter(Parameter.builder().setName("weight").setType(Parameter.Type.WEIGHT).build());
        if (includeBias) {
            bias = addParameter(Parameter.builder().setName("bias").setType(Parameter.Type.BIAS).build());
        }
    }

    /**
     * Returns the expected layout of the input.
     *
     * @return the expected layout of the input
     */
    protected abstract LayoutType[] getExpectedLayout();

    /**
     * Returns the string representing the layout of the input.
     *
     * @return the string representing the layout of the input
     */
    protected abstract String getStringLayout();

    /**
     * Returns the number of dimensions of the input.
     *
     * @return the number of dimensions of the input
     */
    protected abstract int numDimensions();

    @Override
    protected NDList forwardInternal(ParameterStore parameterStore, NDList inputs, boolean training, PairList<String, Object> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void beforeInitialize(Shape... inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void prepare(Shape[] inputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Shape[] getOutputShapes(Shape[] inputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void loadMetadata(byte loadVersion, DataInputStream is) throws IOException, MalformedModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NDList deconvolution(NDArray input, NDArray weight, NDArray bias, Shape stride, Shape padding, Shape outPadding, Shape dilation, int groups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A builder that can build any {@code Deconvolution} block.
     *
     * @param <T> the type of {@code Deconvolution} block to build
     */
    @SuppressWarnings("rawtypes")
    public abstract static class DeconvolutionBuilder<T extends DeconvolutionBuilder> {

        protected Shape kernelShape;

        protected Shape stride;

        protected Shape padding;

        protected Shape outPadding;

        protected Shape dilation;

        protected int filters;

        protected int groups = 1;

        protected boolean includeBias = true;

        public T setKernelShape(Shape kernelShape) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optStride(Shape stride) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optPadding(Shape padding) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optOutPadding(Shape outPadding) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optDilation(Shape dilate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T setFilters(int filters) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optGroups(int groups) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optBias(boolean includeBias) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected void validate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected abstract T self();
    }
}
