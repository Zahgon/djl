/*
 * Copyright 2024 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.engine.rust;

import ai.djl.Device;
import ai.djl.engine.EngineException;
import ai.djl.ndarray.BaseNDManager;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.NDScope;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.ndarray.types.SparseFormat;
import ai.djl.util.NativeResource;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.stream.IntStream;

/**
 * {@code RsNDArray} is the Rust implementation of {@link NDArray}.
 */
@SuppressWarnings("try")
public class RsNDArray extends NativeResource<Long> implements NDArray {

    private String name;

    private Device device;

    private DataType dataType;

    private Shape shape;

    private RsNDManager manager;

    private RsNDArrayEx ndArrayEx;

    // keep a reference to direct buffer to avoid GC release the memory
    @SuppressWarnings("PMD.UnusedPrivateField")
    private ByteBuffer dataRef;

    /**
     * Constructs a Rust {@code NDArray} from a native handle (internal. Use {@link NDManager}
     * instead).
     *
     * @param manager the manager to attach the new array to
     * @param handle the pointer to the native Rust memory
     */
    @SuppressWarnings("this-escape")
    public RsNDArray(RsNDManager manager, long handle) {
        this(manager, handle, null, null);
    }

    @SuppressWarnings("this-escape")
    RsNDArray(RsNDManager manager, long handle, DataType dataType) {
        this(manager, handle, dataType, null);
    }

    /**
     * Constructs a Rust {@code NDArray} from a native handle (internal. Use {@link NDManager}
     * instead) with the data that is hold on Java side.
     *
     * @param manager the manager to attach the new array to
     * @param handle the pointer to the native Rust memory
     * @param dataType the {@link DataType} to be set
     * @param data the direct buffer of the data
     */
    @SuppressWarnings("this-escape")
    public RsNDArray(RsNDManager manager, long handle, DataType dataType, ByteBuffer data) {
        super(handle);
        this.dataType = dataType;
        this.manager = manager;
        this.ndArrayEx = new RsNDArrayEx(this);
        dataRef = data;
        manager.attachInternal(getUid(), this);
        NDScope.register(this);
    }

    @Override
    public RsNDManager getManager() {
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
    public RsNDArray toDevice(Device device, boolean copy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray toType(DataType dataType, boolean copy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setRequiresGradient(boolean requiresGrad) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray getGradient() {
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
    public RsNDArray booleanMask(NDArray index, int axis) {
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
    public RsNDArray eq(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray eq(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray neq(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray neq(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray gt(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray gt(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray gte(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray gte(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray lt(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray lt(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray lte(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray lte(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray add(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray add(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray sub(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray sub(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray mul(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray mul(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray div(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray div(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray mod(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray mod(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray pow(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray pow(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray xlogy(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray addi(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray addi(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray subi(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray subi(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray muli(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray muli(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray divi(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray divi(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray modi(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray modi(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray powi(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray powi(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray signi() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray negi() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray sign() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray maximum(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray maximum(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray minimum(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray minimum(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray all() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray any() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray none() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray countNonzero() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray countNonzero(int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray neg() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray abs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray square() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray sqrt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray cbrt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray floor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray ceil() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray round() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray trunc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray exp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray gammaln() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray log() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray log10() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray log2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray sin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray cos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray tan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray asin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray acos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray atan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray atan2(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray sinh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray cosh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray tanh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray asinh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray acosh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray atanh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray toDegrees() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray toRadians() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray max() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray max(int[] axes, boolean keepDims) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray min() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray min(int[] axes, boolean keepDims) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray sum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray sum(int[] axes, boolean keepDims) {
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
    public RsNDArray prod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray prod(int[] axes, boolean keepDims) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray mean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray mean(int[] axes, boolean keepDims) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray normalize(double p, long dim, double eps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray rotate90(int times, int[] axes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray trace(int offset, int axis1, int axis2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList split(long[] indices, int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray flatten() {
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
    public RsNDArray reshape(Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray expandDims(int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray squeeze(int[] axes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList unique(Integer dim, boolean sorted, boolean returnInverse, boolean returnCounts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray logicalAnd(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray logicalOr(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray logicalXor(NDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray logicalNot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray argSort(int axis, boolean ascending) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray sort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray sort(int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray softmax(int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray logSoftmax(int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray cumSum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray cumSum(int axis) {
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
    public RsNDArray isInfinite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray isNaN() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray tile(long repeats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray tile(int axis, long repeat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray tile(long[] repeats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray tile(Shape desiredShape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray repeat(long repeats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray repeat(int axis, long repeat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray repeat(long[] repeats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray repeat(Shape desiredShape) {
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
    public RsNDArray dot(NDArray other) {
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
    public RsNDArray clip(Number min, Number max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray swapAxes(int axis1, int axis2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray flip(int... axes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray transpose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray transpose(int... axes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray broadcast(Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray argMax() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray argMax(int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList topK(int k, int axis, boolean largest, boolean sorted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray argMin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray argMin(int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray percentile(Number percentile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray percentile(Number percentile, int[] axes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray median() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray median(int[] axes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray toDense() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray toSparse(SparseFormat fmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray nonzero() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray erfinv() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray erf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray inverse() {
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
    public RsNDArrayEx getNDArrayInternal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray diff(int n, int dim) {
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

    private RsNDArray toArray(long newHandle) {
        return toArray(newHandle, false);
    }

    private RsNDArray toArray(long newHandle, boolean unregister) {
        return toArray(newHandle, null, unregister, false);
    }

    private RsNDArray toArray(long newHandle, DataType dataType, boolean unregister, boolean withName) {
        RsNDArray array = new RsNDArray(manager, newHandle, dataType);
        if (withName) {
            array.setName(getName());
        }
        if (unregister) {
            NDScope.unregister(array);
        }
        return array;
    }

    private NDList toList(long[] handles) {
        NDList list = new NDList(handles.length);
        for (long h : handles) {
            list.add(new RsNDArray(manager, h));
        }
        return list;
    }
}
