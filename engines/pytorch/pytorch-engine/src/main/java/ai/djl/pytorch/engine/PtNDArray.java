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

import ai.djl.Device;
import ai.djl.ndarray.BaseNDManager;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.NDScope;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.ndarray.types.SparseFormat;
import ai.djl.pytorch.jni.JniUtils;
import ai.djl.util.NativeResource;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * {@code PtNDArray} is the PyTorch implementation of {@link NDArray}.
 */
public class PtNDArray extends NativeResource<Long> implements NDArray {

    private String name;

    private Device device;

    private DataType dataType;

    private Shape shape;

    private SparseFormat sparseFormat;

    // use Boolean object to maintain three status: null, false, true
    private Boolean hasGradient;

    private PtNDManager manager;

    private PtNDArrayEx ptNDArrayEx;

    private String[] strs;

    // keep a reference to direct buffer to avoid GC release the memory
    @SuppressWarnings("PMD.UnusedPrivateField")
    private ByteBuffer dataRef;

    /**
     * Constructs a PyTorch {@code NDArray} from a native handle (internal. Use {@link NDManager}
     * instead).
     *
     * @param manager the manager to attach the new array to
     * @param handle the pointer to the native PyTorch memory
     */
    @SuppressWarnings("this-escape")
    public PtNDArray(PtNDManager manager, long handle) {
        super(handle);
        this.manager = manager;
        this.ptNDArrayEx = new PtNDArrayEx(this);
        manager.attachInternal(getUid(), this);
        NDScope.register(this);
    }

    /**
     * Constructs a PyTorch {@code NDArray} from a native handle (internal. Use {@link NDManager}
     * instead) with the data that is hold on Java side.
     *
     * @param manager the manager to attach the new array to
     * @param handle the pointer to the native PyTorch memory
     * @param data the direct buffer of the data
     */
    @SuppressWarnings("this-escape")
    public PtNDArray(PtNDManager manager, long handle, ByteBuffer data) {
        super(handle);
        this.manager = manager;
        this.ptNDArrayEx = new PtNDArrayEx(this);
        manager.attachInternal(getUid(), this);
        dataRef = data;
        NDScope.register(this);
    }

    /**
     * Constructs a PyTorch {@code NDArray} to hold string array with a dummy native handle
     * (internal. Use {@link NDManager} instead) with the data that is hold on Java side.
     *
     * @param manager the manager to attach the new array to
     * @param strs the string array
     * @param shape the {@link Shape} of the {@link NDArray}
     */
    @SuppressWarnings("this-escape")
    public PtNDArray(PtNDManager manager, String[] strs, Shape shape) {
        super(-1L);
        this.manager = manager;
        this.strs = strs;
        this.sparseFormat = SparseFormat.DENSE;
        this.shape = shape;
        this.dataType = DataType.STRING;
        NDScope.register(this);
    }

    @Override
    public PtNDManager getManager() {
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
    public PtNDArray toDevice(Device device, boolean copy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray toType(DataType dataType, boolean copy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setRequiresGradient(boolean requiresGrad) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray getGradient() {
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
    public ByteBuffer toByteBuffer(boolean tryDirect) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String[] toStringArray(Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(Buffer buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray get(NDManager manager, long... indices) {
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
    public PtNDArray booleanMask(NDArray index, int axis) {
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
    public PtNDArray eq(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray eq(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray neq(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray neq(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray gt(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray gt(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray gte(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray gte(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray lt(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray lt(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray lte(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray lte(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray add(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray add(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray sub(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray sub(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray mul(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray mul(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray div(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray div(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray mod(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray mod(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray pow(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray pow(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray xlogy(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray addi(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray addi(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray subi(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray subi(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray muli(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray muli(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray divi(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray divi(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray modi(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray modi(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray powi(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray powi(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray sign() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray signi() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray maximum(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray maximum(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray minimum(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray minimum(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray all() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray any() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray none() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray neg() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray negi() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray abs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray square() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray sqrt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray cbrt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray floor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray ceil() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray round() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray trunc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray exp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray gammaln() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray log() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray log10() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray log2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray sin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray cos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray tan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray asin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray acos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray atan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray atan2(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray sinh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray cosh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray tanh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray asinh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray acosh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray atanh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray toDegrees() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray toRadians() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray max() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray max(int[] axes, boolean keepDims) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray min() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray min(int[] axes, boolean keepDims) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray sum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray sum(int[] axes, boolean keepDims) {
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
    public PtNDArray prod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray prod(int[] axes, boolean keepDims) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray mean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray mean(int[] axes, boolean keepDims) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray normalize(double p, long dim, double eps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray rotate90(int times, int[] axes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray trace(int offset, int axis1, int axis2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList split(long sections, int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList split(long[] indices, int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray flatten() {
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
    public NDArray ifft2(long[] sizes, long[] axes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray pad(Shape padding, double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray reshape(Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray expandDims(int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray squeeze() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray squeeze(int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray squeeze(int[] axes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList unique(Integer dim, boolean sorted, boolean returnInverse, boolean returnCounts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray logicalAnd(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray logicalOr(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray logicalXor(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray logicalNot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray argSort(int axis, boolean ascending) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray sort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray sort(int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray softmax(int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray logSoftmax(int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray cumSum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray cumSum(int axis) {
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
    public PtNDArray isInfinite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray isNaN() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray tile(long repeats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray tile(int axis, long repeats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray tile(long[] repeats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray tile(Shape desiredShape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray repeat(long repeats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray repeat(int axis, long repeats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray repeat(long[] repeats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray repeat(Shape desiredShape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long[] repeatsToMatchShape(Shape desiredShape) {
        Shape curShape = getShape();
        int dimension = curShape.dimension();
        if (desiredShape.dimension() > dimension) {
            throw new IllegalArgumentException("The desired shape has too many dimensions");
        }
        if (desiredShape.dimension() < dimension) {
            int additionalDimensions = dimension - desiredShape.dimension();
            desiredShape = curShape.slice(0, additionalDimensions).addAll(desiredShape);
        }
        long[] repeats = new long[dimension];
        for (int i = 0; i < dimension; i++) {
            if (curShape.get(i) == 0 || desiredShape.get(i) % curShape.get(i) != 0) {
                throw new IllegalArgumentException("The desired shape is not a multiple of the original shape");
            }
            repeats[i] = Math.round(Math.ceil((double) desiredShape.get(i) / curShape.get(i)));
        }
        return repeats;
    }

    @Override
    public PtNDArray dot(NDArray other) {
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
    public PtNDArray clip(Number min, Number max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray swapAxes(int axis1, int axis2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray flip(int... axes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray transpose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray transpose(int... axes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray broadcast(Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray argMax() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray argMax(int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList topK(int k, int axis, boolean largest, boolean sorted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray argMin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray argMin(int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray percentile(Number percentile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray percentile(Number percentile, int[] axes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray median() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray median(int[] axes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray toDense() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray toSparse(SparseFormat fmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray nonzero() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray erfinv() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray erf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArray inverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray norm(boolean keepDims) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray norm(int order, int[] axes, boolean keepDims) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray oneHot(int depth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray oneHot(int depth, DataType dataType) {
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
    public NDArray diff(int n, int dim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PtNDArrayEx getNDArrayInternal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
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
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
