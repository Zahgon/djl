/*
 * Copyright 2018 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
 * A convolution layer does a dot product calculation on each channel of \(k\)-channel input data by
 * specified number of filters, each containing \(k\) kernels for calculating each channel in the
 * input data and then summed per filter, hence the number of filters denote the number of output
 * channels of a convolution layer. Some modifications may be set on a convolution layer, namely
 * stride which shows the distance between each convolved input data in a channel, and padding which
 * shows the preservation of input size (width and/or height and/or depth) by adding specified
 * padding to the sides of the output. A convolution layer extracts features of input data with
 * different representations where each representation lies per channel in the output, often known
 * as feature map or feature vector.
 *
 * <p>While convolution process itself has been around for quite some time in mathematics, in 1998
 * LeCun <i>et al.</i> implemented the very first convolution layers forming a network called
 * LeNet-5 for character recognition task; details of the network's implementation can be find in
 * LeNet-5's <a href="http://yann.lecun.com/exdb/publis/pdf/lecun-01a.pdf">paper</a>. When other
 * approaches at that time used handcrafted features with external stage of feature extraction,
 * convolution layer performed feature extraction on its own with no human interference. This marks
 * a new era of machine-extracted features, but it was not until 2012 that the published <a
 * href="https://papers.nips.cc/paper/4824-imagenet-classification-with-deep-convolutional-neural-networks.pdf">
 * paper</a> of AlexNet marked the beginning of convolutional neural networks, which by the name
 * itself heavily relies on convolution layer.
 *
 * <p>Convolution layer is usually used in image-related tasks due to its well-renowned performance
 * as shown by existing works and currently, other non-image-related fields of study are beginning
 * to incorporate convolution layer as an addition or replacement of previous approaches, with one
 * example being time series processing with 1-dimensional convolution layer. Due to the nature of
 * convolution that processes all points in the input data, it is computationally expensive, hence
 * the use of GPU is strongly recommended for faster performance as opposed to using CPU. Note that
 * it is also common to stack convolution layers with different output channels for more
 * representations of the input data.
 *
 * <p>Current implementations of {@code Convolution} are {@link Conv1d} with input dimension of
 * {@link LayoutType#WIDTH}, {@link Conv2d} with input dimension of {@link LayoutType#WIDTH} and
 * {@link LayoutType#HEIGHT}, and lastly {@link Conv3d} with input dimension of {@link
 * LayoutType#WIDTH}, {@link LayoutType#HEIGHT}, and {@link LayoutType#DEPTH}. These implementations
 * share the same core principal as a {@code Convolution} layer does, with the difference being the
 * number of input dimension each operates on as denoted by {@code ConvXD} for {@code X}
 * dimension(s).
 *
 * @see <a href="https://d2l.djl.ai/chapter_convolutional-neural-networks/why-conv.html">The D2L
 *     chapters on convolution</a>
 */
public abstract class Convolution extends AbstractBlock {

    private static final byte VERSION = 3;

    protected Shape kernelShape;

    protected Shape stride;

    protected Shape padding;

    protected Shape dilation;

    protected int filters;

    protected int groups;

    protected boolean includeBias;

    protected Parameter weight;

    protected Parameter bias;

    /**
     * Creates a {@link Convolution} object.
     *
     * @param builder the {@code Builder} that has the necessary configurations
     */
    @SuppressWarnings("this-escape")
    public Convolution(ConvolutionBuilder<?> builder) {
        super(VERSION);
        kernelShape = builder.kernelShape;
        stride = builder.stride;
        padding = builder.padding;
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

    public Shape getKernelShape() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Shape getStride() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Shape getPadding() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Shape getDilation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIncludeBias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NDList convolution(NDArray input, NDArray weight, NDArray bias, Shape stride, Shape padding, Shape dilation, int groups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A builder that can build any {@code Convolution} block.
     *
     * @param <T> the type of {@code Convolution} block to build
     */
    @SuppressWarnings("rawtypes")
    public abstract static class ConvolutionBuilder<T extends ConvolutionBuilder> {

        protected Shape kernelShape;

        protected Shape stride;

        protected Shape padding;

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
