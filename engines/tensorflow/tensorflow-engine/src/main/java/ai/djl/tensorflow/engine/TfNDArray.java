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

import ai.djl.Device;
import ai.djl.ndarray.BaseNDManager;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.NDScope;
import ai.djl.ndarray.internal.NDArrayEx;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.ndarray.types.SparseFormat;
import ai.djl.tensorflow.engine.javacpp.JavacppUtils;
import ai.djl.util.NativeResource;
import ai.djl.util.Preconditions;
import org.tensorflow.internal.c_api.TFE_TensorHandle;
import org.tensorflow.internal.c_api.TF_Tensor;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

/**
 * {@code TfNDArray} is the TensorFlow implementation of {@link NDArray}.
 */
@SuppressWarnings("PMD.UseTryWithResources")
public class TfNDArray extends NativeResource<TFE_TensorHandle> implements NDArray {

    private Shape shape;

    private Device device;

    private TfNDManager manager;

    private String name;

    private TfNDArrayEx tfNDArrayEx;

    private DataType dataType;

    private TF_Tensor tensor;

    TfNDArray(TfNDManager manager, TFE_TensorHandle handle) {
        super(handle);
        this.manager = manager;
        manager.attachInternal(getUid(), this);
        tfNDArrayEx = new TfNDArrayEx(this);
        NDScope.register(this);
    }

    TfNDArray(TfNDManager manager, TFE_TensorHandle handle, TF_Tensor tensor) {
        this(manager, handle);
        this.tensor = tensor;
    }

    @Override
    public TfNDManager getManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DataType getDataType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Device getDevice() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Shape getShape() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SparseFormat getSparseFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray toDevice(Device device, boolean copy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray toType(DataType dataType, boolean copy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setRequiresGradient(boolean requiresGrad) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray getGradient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasGradient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray stopGradient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String[] toStringArray(Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ByteBuffer toByteBuffer(boolean tryDirect) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(Buffer buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray gather(NDArray index, int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray gatherNd(NDArray index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray take(NDManager manager, NDArray index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray put(NDArray index, NDArray value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray scatter(NDArray index, NDArray value, int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void attach(NDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void returnResource(NDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void tempAttach(NDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void detach() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray duplicate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray booleanMask(NDArray index, int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray sequenceMask(NDArray sequenceLength, float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray sequenceMask(NDArray sequenceLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contentEquals(Number number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contentEquals(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray eq(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray eq(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray neq(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray neq(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray gt(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray gt(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray gte(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray gte(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray lt(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray lt(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray lte(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray lte(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray all() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray any() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray erfinv() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray erf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray norm(boolean keepDims) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray norm(int ord, int[] axes, boolean keepDims) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray oneHot(int depth, float onValue, float offValue, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray batchDot(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray complex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray real() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray conj() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray add(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray add(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray sub(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray sub(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray mul(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray mul(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray div(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray div(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray mod(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray mod(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray pow(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray pow(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray maximum(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray maximum(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray minimum(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray minimum(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray addi(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray addi(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray subi(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray subi(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray muli(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray muli(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray divi(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray divi(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray toSparse(SparseFormat fmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray modi(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray modi(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray powi(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray powi(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray sign() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray signi() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray neg() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray negi() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray abs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray square() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray sqrt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray cbrt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray floor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray ceil() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray round() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray trunc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray exp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray gammaln() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray log() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray log10() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray log2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray sin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray cos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray tan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray asin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray acos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray atan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray atan2(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray sinh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray cosh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray tanh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray asinh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray acosh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray atanh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray toDegrees() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray toRadians() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray max() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray max(int[] axes, boolean keepDims) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray min() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray min(int[] axes, boolean keepDims) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray sum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray sum(int[] axes, boolean keepDims) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray cumProd(int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray cumProd(int axis, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray prod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray prod(int[] axes, boolean keepDims) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray mean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray mean(int[] axes, boolean keepDims) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray normalize(double p, long dim, double eps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray rotate90(int times, int[] axes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray trace(int offset, int axis1, int axis2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList split(long[] indices, int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray flatten() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray flatten(int startDim, int endDim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray fft(long length, long axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray rfft(long length, long axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray ifft(long length, long axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray irfft(long length, long axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray stft(long nFft, long hopLength, boolean center, NDArray window, boolean normalize, boolean returnComplex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray fft2(long[] sizes, long[] axes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray pad(Shape padding, double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray ifft2(long[] sizes, long[] axes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray reshape(Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray expandDims(int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray squeeze(int[] axes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList unique(Integer dim, boolean sorted, boolean returnInverse, boolean returnCounts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray logicalAnd(NDArray n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray logicalOr(NDArray n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray logicalXor(NDArray n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray logicalNot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray argSort(int axis, boolean ascending) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray sort(int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray sort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private NDArray sortHelper(int axis, boolean ascending, boolean returnIndices) {
        if (isScalar()) {
            return duplicate();
        }
        // using topK to implement argSort
        int k;
        int rank = getShape().dimension();
        int[] transposition;
        NDArray input;
        NDArray result;
        try (TfNDManager subManager = (TfNDManager) manager.newSubManager()) {
            attach(subManager);
            if (axis == -1 || axis + 1 == getShape().dimension()) {
                // last axis
                transposition = null;
                input = this;
                long[] arrayShape = getShape().getShape();
                k = (int) arrayShape[arrayShape.length - 1];
            } else {
                k = (int) getShape().getShape()[axis];
                NDArray axisArr = subManager.arange(0, axis, 1, DataType.INT32, getDevice());
                NDArray axisArr1 = subManager.create(new int[] { rank - 1 });
                NDArray axisArr2 = subManager.arange(axis + 1, rank - 1, 1, DataType.INT32, getDevice());
                NDArray axisArr3 = subManager.create(new int[] { axis });
                transposition = NDArrays.concat(new NDList(axisArr, axisArr1, axisArr2, axisArr3)).toIntArray();
                input = transpose(transposition);
            }
            NDArray[] outputs;
            NDArray kArr = subManager.create(k);
            if (ascending) {
                outputs = subManager.opExecutor("TopKV2").addInput(input.neg()).addInput(kArr).build(2);
            } else {
                outputs = subManager.opExecutor("TopKV2").addInput(input).addInput(kArr).build(2);
            }
            if (returnIndices) {
                result = outputs[1].toType(DataType.INT64, false);
            } else {
                result = outputs[0];
            }
            if (transposition != null) {
                result = result.transpose(transposition);
            }
            // re-apply neg after sort if ascending
            if (ascending && !returnIndices) {
                result = result.neg();
            }
            attach(subManager.getParentManager());
            result.attach(subManager.getParentManager());
            return result;
        }
    }

    @Override
    public NDArray softmax(int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray logSoftmax(int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private NDArray softmaxHelper(String operation, int axis) {
        long dim = getShape().dimension();
        if (dim == 0) {
            return duplicate();
        }
        if (axis == -1 || axis == dim - 1) {
            return manager.opExecutor(operation).addInput(this).buildSingletonOrThrow();
        }
        if (axis < -dim || axis >= dim) {
            throw new IllegalArgumentException("Invalid axes value: " + axis + ", must be in range [" + -dim + ", " + dim + ") where " + dim + " is the number of dimensions in the input.");
        }
        // tf.softmax always apply on last dimension, transpose input to make axes[0] last dimension
        try (NDManager subManager = manager.newSubManager()) {
            attach(subManager);
            NDList concatList = new NDList();
            concatList.add(subManager.arange((int) (axis % dim)));
            concatList.add(subManager.create((int) dim - 1).expandDims(0));
            concatList.add(subManager.arange(axis + 1, (int) dim - 1));
            concatList.add(subManager.create(axis).expandDims(0));
            int[] axes = NDArrays.concat(concatList, 0).toIntArray();
            NDArray transposed = transpose(axes);
            NDArray output = ((TfNDManager) subManager).opExecutor(operation).addInput(transposed).buildSingletonOrThrow();
            NDArray result = output.transpose(axes);
            result.attach(subManager.getParentManager());
            attach(subManager.getParentManager());
            return result;
        }
    }

    @Override
    public NDArray cumSum(int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray cumSum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray diagonal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray diagonal(int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray diagonal(int offset, int axis1, int axis2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void intern(NDArray replaced) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray isInfinite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray inverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray isNaN() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray tile(long repeats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray tile(int axis, long repeats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray tile(long[] repeats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray tile(Shape desiredShape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray repeat(long repeats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray repeat(int axis, long repeats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray repeat(long[] repeats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray repeat(Shape desiredShape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray dot(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray matMul(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray batchMatMul(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray xlogy(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray clip(Number min, Number max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray flip(int... axes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray transpose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray transpose(int... dimensions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray broadcast(Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray argMax() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray argMax(int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList topK(int k, int axis, boolean largest, boolean sorted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray argMin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray argMin(int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray percentile(Number percentile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray percentile(Number percentile, int[] dimension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray median() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray median(int[] axes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray toDense() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray nonzero() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArrayEx getNDArrayInternal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray diff(int n, int dim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // TensorFlow doesn't support in-place operation
    // each operator execution will generate a new node in the graph
    // workaround the limitation by updating the handle
    protected void setHandle(TFE_TensorHandle newHandle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
