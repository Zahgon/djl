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
package ai.djl.tensorflow.engine;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.NDUtils;
import ai.djl.ndarray.index.NDArrayIndexer;
import ai.djl.ndarray.internal.NDArrayEx;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.ndarray.types.SparseFormat;
import ai.djl.nn.recurrent.RNN;
import org.tensorflow.internal.c_api.TFE_TensorHandle;
import java.util.List;

public class TfNDArrayEx implements NDArrayEx {

    private TfNDArray array;

    /**
     * Constructs an {@code MxNDArrayEx} given a {@link NDArray}.
     *
     * @param array the array
     */
    TfNDArrayEx(TfNDArray array) {
        this.array = array;
    }

    @Override
    public NDArray rdivi(NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray rsubi(NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray rmodi(NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray rpowi(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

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
    @SuppressWarnings({ "rawtypes", "unchecked" })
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
    @SuppressWarnings({ "rawtypes", "unchecked" })
    public NDArray selu() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray gelu() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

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
    public void nagUpdate(NDList inputs, NDList weights, float learningRate, float weightDecay, float rescaleGrad, float clipGrad, float momentum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void rmspropUpdate(NDList inputs, NDList weights, float learningRate, float weightDecay, float rescaleGrad, float clipGrad, float rho, float momentum, float epsilon, boolean centered) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void sgdUpdate(NDList inputs, NDList weights, float learningRate, float weightDecay, float rescaleGrad, float clipGrad, float momentum, boolean lazyUpdate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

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
    public NDList rnn(NDArray input, NDArray state, NDList params, boolean hasBiases, int numLayers, RNN.Activation activation, double dropRate, boolean train, boolean bidirectional, boolean batchFirst) {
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

    @Override
    public NDArray where(NDArray condition, NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray stack(NDList arrays) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray stack(NDList arrays, int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray concat(NDList arrays, int axis) {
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
    public NDList multiBoxDetection(NDList inputs, boolean clip, float threshold, int backgroundId, float nmsThreshold, boolean forceSuppress, int nmsTopK) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray getArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getResizeOpName(int interpolate) {
        switch(interpolate) {
            case 0:
                return "ResizeNearestNeighbor";
            case 1:
                return "ResizeBilinear";
            case 2:
                return "ResizeArea";
            case 3:
                return "ResizeBicubic";
            default:
                throw new UnsupportedOperationException("The kind of interpolation is not supported.");
        }
    }
}
