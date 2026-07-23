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
package ai.djl.mxnet.engine;

import ai.djl.Device;
import ai.djl.mxnet.jna.JnaUtils;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.NDUtils;
import ai.djl.ndarray.index.NDArrayIndexer;
import ai.djl.ndarray.internal.NDArrayEx;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.ndarray.types.SparseFormat;
import ai.djl.nn.recurrent.RNN;
import ai.djl.util.Preconditions;
import java.util.Arrays;
import java.util.List;

/**
 * {@code MxNDArrayEx} is the MXNet implementation of the {@link NDArrayEx}.
 */
@SuppressWarnings("dangling-doc-comments")
class MxNDArrayEx implements NDArrayEx {

    private MxNDArray array;

    /**
     * Constructs an {@code MxNDArrayEx} given a {@link NDArray}.
     *
     * @param parent the {@link NDArray} to extend
     */
    MxNDArrayEx(MxNDArray parent) {
        this.array = parent;
    }

    // TODO only used to calculate zero-dim numpy shape
    // remove it once MXNet have all the np op that we support
    private Shape deriveBroadcastedShape(Shape lhs, Shape rhs) {
        long[] result = new long[Math.max(lhs.dimension(), rhs.dimension())];
        long lDiff = result.length - lhs.dimension();
        long rDiff = result.length - rhs.dimension();
        for (int i = 0; i < result.length; i++) {
            long l = 1;
            long r = 1;
            if (i >= lDiff) {
                l = lhs.get(Math.toIntExact(i - lDiff));
            }
            if (i >= rDiff) {
                r = rhs.get(Math.toIntExact(i - rDiff));
            }
            if (l != r) {
                if (l != 1 && r != 1) {
                    throw new IllegalArgumentException("operands could not be broadcast together with shapes " + lhs + " " + rhs);
                }
                result[i] = (l == 1) ? r : l;
            } else {
                result[i] = l;
            }
        }
        return new Shape(result);
    }

    ////////////////////////////////////////
    // NDArrays
    ////////////////////////////////////////
    @Override
    public NDArray rdiv(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray rdivi(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray rdivi(NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray rsub(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray rsub(NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray rsubi(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray rsubi(NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray rmod(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray rmod(NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray rmodi(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray rmodi(NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray rpow(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray rpowi(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////
    // Activations
    ////////////////////////////////////////
    @Override
    public NDArray relu() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray sigmoid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray tanh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray softPlus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray softSign() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray leakyRelu(float alpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray elu(float alpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray selu() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray gelu() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////
    // Pooling Operations
    ////////////////////////////////////////
    @Override
    public NDArray maxPool(Shape kernelShape, Shape stride, Shape padding, boolean ceilMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray globalMaxPool() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray avgPool(Shape kernelShape, Shape stride, Shape padding, boolean ceilMode, boolean countIncludePad) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray globalAvgPool() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray lpPool(float normType, Shape kernelShape, Shape stride, Shape padding, boolean ceilMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray globalLpPool(float normType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////
    // Optimizer
    ////////////////////////////////////////
    @Override
    public void adadeltaUpdate(NDList inputs, NDList weights, float weightDecay, float rescaleGrad, float clipGrad, float rho, float epsilon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void adagradUpdate(NDList inputs, NDList weights, float learningRate, float weightDecay, float rescaleGrad, float clipGrad, float epsilon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void adamUpdate(NDList inputs, NDList weights, float learningRate, float learningRateBiasCorrection, float weightDecay, float rescaleGrad, float clipGrad, float beta1, float beta2, float epsilon, boolean lazyUpdate, boolean adamw) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void rmspropUpdate(NDList inputs, NDList weights, float learningRate, float weightDecay, float rescaleGrad, float clipGrad, float gamma1, float gamma2, float epsilon, boolean centered) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void nagUpdate(NDList inputs, NDList weights, float learningRate, float weightDecay, float rescaleGrad, float clipGrad, float momentum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void sgdUpdate(NDList inputs, NDList weights, float learningRate, float weightDecay, float rescaleGrad, float clipGrad, float momentum, boolean lazyUpdate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////
    // Neural network
    ////////////////////////////////////////
    @Override
    public NDList convolution(NDArray input, NDArray weight, NDArray bias, Shape stride, Shape padding, Shape dilation, int groups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList deconvolution(NDArray input, NDArray weight, NDArray bias, Shape stride, Shape padding, Shape outPadding, Shape dilation, int groups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList linear(NDArray input, NDArray weight, NDArray bias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList embedding(NDArray input, NDArray weight, SparseFormat sparse) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList prelu(NDArray input, NDArray alpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList dropout(NDArray input, float rate, boolean training) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList layerNorm(NDArray input, Shape normalizedShape, NDArray gamma, NDArray beta, float eps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList batchNorm(NDArray input, NDArray runningMean, NDArray runningVar, NDArray gamma, NDArray beta, int axis, float momentum, float eps, boolean training) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList rnn(NDArray input, NDArray state, NDList params, boolean hasBiases, int numLayers, RNN.Activation activation, double dropRate, boolean training, boolean bidirectional, boolean batchFirst) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList gru(NDArray input, NDArray state, NDList params, boolean hasBiases, int numLayers, double dropRate, boolean training, boolean bidirectional, boolean batchFirst) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList lstm(NDArray input, NDList states, NDList params, boolean hasBiases, int numLayers, double dropRate, boolean training, boolean bidirectional, boolean batchFirst) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////
    // Image and CV
    ////////////////////////////////////////
    @Override
    public NDArray normalize(float[] mean, float[] std) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray toTensor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray interpolation(long[] size, int mode, boolean alignCorners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray resize(int width, int height, int interpolation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray crop(int x, int y, int width, int height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray randomFlipLeftRight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray randomFlipTopBottom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray randomBrightness(float brightness) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray randomHue(float hue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray randomColorJitter(float brightness, float contrast, float saturation, float hue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArrayIndexer getIndexer(NDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////
    // Miscellaneous
    ////////////////////////////////////////
    @Override
    @SuppressWarnings("PMD.UseTryWithResources")
    public NDArray where(NDArray condition, NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray stack(NDList arrays, int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray concat(NDList list, int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList multiBoxTarget(NDList inputs, float iouThreshold, float ignoreLabel, float negativeMiningRatio, float negativeMiningThreshold, int minNegativeSamples) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList multiBoxPrior(List<Float> sizes, List<Float> ratios, List<Float> steps, List<Float> offsets, boolean clip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList multiBoxDetection(NDList inputs, boolean clip, float threshold, int backgroundId, float nmsThreashold, boolean forceSuppress, int nmsTopK) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray getArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private MxNDManager getManager() {
        return array.getManager();
    }

    private int getGlobalPoolingDim() {
        int poolDim = getArray().getShape().dimension() - 2;
        if (poolDim < 1 || poolDim > 3) {
            throw new IllegalStateException("GlobalPooling only support" + "1 to 3 Dimensions, " + poolDim + "D is not supported.");
        }
        return poolDim;
    }

    private Shape getGlobalPoolingShapes(long fillValue) {
        // determine pooling dimension according to input
        // input dimension minus 2 (batch and channel dim)
        int poolDim = getGlobalPoolingDim();
        long[] shape = new long[poolDim];
        Arrays.fill(shape, fillValue);
        return new Shape(shape);
    }
}
