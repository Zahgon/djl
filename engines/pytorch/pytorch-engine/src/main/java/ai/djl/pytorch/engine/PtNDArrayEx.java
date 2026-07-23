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
package ai.djl.pytorch.engine;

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
import ai.djl.pytorch.jni.JniUtils;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * {@code PtNDArrayEx} is the PyTorch implementation of the {@link NDArrayEx}.
 */
public class PtNDArrayEx implements NDArrayEx {

    private PtNDArray array;

    /**
     * Constructs an {@code PtNDArrayEx} given a {@link NDArray}.
     *
     * @param parent the {@link NDArray} to extend
     */
    PtNDArrayEx(PtNDArray parent) {
        this.array = parent;
    }

    @Override
    public PtNDArray rdivi(NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray rmodi(NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray rpowi(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray relu() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray sigmoid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray tanh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray softPlus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray softSign() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray leakyRelu(float alpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray elu(float alpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray selu() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray gelu() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray maxPool(Shape kernelShape, Shape stride, Shape padding, boolean ceilMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray globalMaxPool() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray avgPool(Shape kernelShape, Shape stride, Shape padding, boolean ceilMode, boolean countIncludePad) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray globalAvgPool() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray lpPool(float normType, Shape kernelShape, Shape stride, Shape padding, boolean ceilMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray globalLpPool(float normType) {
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
    public NDList embedding(NDArray input, NDArray weight, SparseFormat sparseFormat) {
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

    @Override
    public NDArray interpolation(long[] size, int mode, boolean alignCorners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray resize(int width, int height, int interpolation) {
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
    public PtNDArray where(NDArray condition, NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray stack(NDList arrays, int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray concat(NDList list, int axis) {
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

    private float[] transformLocations(final float[] anchors, final float[] locPred, final boolean clip, final float vx, final float vy, final float vw, final float vh) {
        float[] outRowLast4 = new float[4];
        // transform predictions to detection results
        float al = anchors[0];
        float at = anchors[1];
        float ar = anchors[2];
        float ab = anchors[3];
        float aw = ar - al;
        float ah = ab - at;
        float ax = (al + ar) / 2.f;
        float ay = (at + ab) / 2.f;
        float px = locPred[0];
        float py = locPred[1];
        float pw = locPred[2];
        float ph = locPred[3];
        float ox = px * vx * aw + ax;
        float oy = py * vy * ah + ay;
        float ow = (float) (Math.exp(pw * vw) * aw / 2);
        float oh = (float) (Math.exp(ph * vh) * ah / 2);
        outRowLast4[0] = clip ? Math.max(0f, Math.min(1f, ox - ow)) : (ox - ow);
        outRowLast4[1] = clip ? Math.max(0f, Math.min(1f, oy - oh)) : (oy - oh);
        outRowLast4[2] = clip ? Math.max(0f, Math.min(1f, ox + ow)) : (ox + ow);
        outRowLast4[3] = clip ? Math.max(0f, Math.min(1f, oy + oh)) : (oy + oh);
        return outRowLast4;
    }

    private float calculateOverlap(final float[] a, final float[] b) {
        float w = Math.max(0f, Math.min(a[2], b[2]) - Math.max(a[0], b[0]));
        float h = Math.max(0f, Math.min(a[3], b[3]) - Math.max(a[1], b[1]));
        float i = w * h;
        float u = (a[2] - a[0]) * (a[3] - a[1]) + (b[2] - b[0]) * (b[3] - b[1]) - i;
        return u <= 0.f ? 0f : (i / u);
    }

    @Override
    public PtNDArray getArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Shape getPoolShape(NDArray array) {
        switch(array.getShape().dimension() - 2) {
            case 1:
                return new Shape(1);
            case 2:
                return new Shape(1, 1);
            case 3:
                return new Shape(1, 1, 1);
            default:
                throw new IllegalArgumentException("the input dimension should be in [3, 5]");
        }
    }

    // Here is the list of PyTorch C++ interpolation mapping: kNearest, kLinear, kBilinear,
    // kBicubic, kTrilinear, kArea
    private int getInterpolationMode(int interpolation) {
        switch(interpolation) {
            case 0:
                return 0;
            case 1:
                return 2;
            case 2:
                return 5;
            case 3:
                return 3;
            default:
                throw new UnsupportedOperationException("The kind of interpolation is not supported.");
        }
    }
}
