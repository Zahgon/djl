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
package ai.djl.pytorch.jni;

import ai.djl.Device;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.index.NDIndex;
import ai.djl.ndarray.index.dim.NDIndexAll;
import ai.djl.ndarray.index.dim.NDIndexBooleans;
import ai.djl.ndarray.index.dim.NDIndexElement;
import ai.djl.ndarray.index.dim.NDIndexFixed;
import ai.djl.ndarray.index.dim.NDIndexNull;
import ai.djl.ndarray.index.dim.NDIndexPick;
import ai.djl.ndarray.index.dim.NDIndexSlice;
import ai.djl.ndarray.index.dim.NDIndexTake;
import ai.djl.ndarray.index.full.NDIndexFullPick;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.ndarray.types.SparseFormat;
import ai.djl.nn.recurrent.RNN;
import ai.djl.pytorch.engine.PtDeviceType;
import ai.djl.pytorch.engine.PtNDArray;
import ai.djl.pytorch.engine.PtNDManager;
import ai.djl.pytorch.engine.PtSymbolBlock;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/**
 * A class containing utilities to interact with the PyTorch Engine's Java Native Interface (JNI)
 * layer.
 */
@SuppressWarnings("MissingJavadocMethod")
public final class JniUtils {

    private static final Logger logger = LoggerFactory.getLogger(JniUtils.class);

    private static Set<String> configs;

    private static final int NULL_PTR = 0;

    private static final int BYTE_LENGTH = 4194304;

    private JniUtils() {
    }

    private static int layoutMapper(SparseFormat fmt, Device device) {
        if (fmt == SparseFormat.DENSE) {
            // Enable MKLDNN with environment variable
            // Using MKLDNN with GPU would throw exception on libtorch
            if (Boolean.getBoolean("ai.djl.pytorch.use_mkldnn") && !device.equals(Device.gpu())) {
                return 2;
            }
            return 0;
        } else if (fmt == SparseFormat.COO) {
            return 1;
        } else {
            throw new IllegalArgumentException("Current PyTorch only support SparseFormat.DENSE and SparseFormat.COO");
        }
    }

    public static boolean isGradMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setGradMode(boolean enable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getNumInteropThreads() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getNumThreads() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setNumInteropThreads(int threads) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setNumThreads(int threads) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setBenchmarkCuDNN(boolean enable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static synchronized Set<String> getFeatures() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setSeed(long seed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static synchronized void startProfile(boolean useCuda, boolean recordShape, boolean profileMemory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static synchronized void stopProfile(String outputFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // TODO: Unchecked Datatype and device mapping
    public static PtNDArray createNdFromByteBuffer(PtNDManager manager, ByteBuffer data, Shape shape, DataType dType, SparseFormat fmt, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void emptyCudaCache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray createEmptyNdArray(PtNDManager manager, Shape shape, DataType dType, Device device, SparseFormat fmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray createZerosNdArray(PtNDManager manager, Shape shape, DataType dType, Device device, SparseFormat fmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray createOnesNdArray(PtNDManager manager, Shape shape, DataType dType, Device device, SparseFormat fmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray full(PtNDManager manager, Shape shape, double fillValue, DataType dType, Device device, SparseFormat fmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray zerosLike(PtNDArray array, DataType dType, Device device, SparseFormat fmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray onesLike(PtNDArray array, DataType dType, Device device, SparseFormat fmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray arange(PtNDManager manager, float start, float stop, float step, DataType dType, Device device, SparseFormat fmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray linspace(PtNDManager manager, float start, float stop, int step, DataType dType, Device device, SparseFormat fmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray createSparseCoo(PtNDArray indices, PtNDArray values, Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray to(PtNDArray ndArray, DataType dataType, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray toSparse(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray toDense(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray broadcast(PtNDArray ndArray, Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray slice(PtNDArray ndArray, long dim, long start, long stop, long step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray index(PtNDArray ndArray, long[] minIndices, long[] maxIndices, long[] stepIndices, PtNDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("OptionalGetWithoutIsPresent")
    public static PtNDArray indexAdv(PtNDArray ndArray, NDIndex index, PtNDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("OptionalGetWithoutIsPresent")
    public static void indexAdvPut(PtNDArray ndArray, NDIndex index, PtNDArray data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void indexSet(PtNDArray ndArray, PtNDArray value, long[] minIndices, long[] maxIndices, long[] stepIndices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void set(PtNDArray self, ByteBuffer data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray gather(PtNDArray ndArray, PtNDArray index, long dim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray take(PtNDArray ndArray, PtNDArray index, PtNDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray put(PtNDArray ndArray, PtNDArray index, PtNDArray value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray scatter(PtNDArray ndArray, PtNDArray index, PtNDArray value, int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray pick(PtNDArray ndArray, PtNDArray index, long dim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray where(PtNDArray condition, PtNDArray self, PtNDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray booleanMask(PtNDArray ndArray, PtNDArray indicesNd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void booleanMaskSet(PtNDArray ndArray, PtNDArray value, PtNDArray indicesNd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray getItem(PtNDArray ndArray, long[] indices, PtNDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray clone(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray pad(PtNDArray ndArray, long[] shape, double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray reshape(PtNDArray ndArray, long[] shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray stack(PtNDArray[] arrays, int dim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray cat(PtNDArray[] arrays, long dim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray tile(PtNDArray ndArray, long[] repeats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray repeat(PtNDArray ndArray, long repeat, long dim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray softmax(PtNDArray ndArray, long dim, DataType dTpe) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray logSoftmax(PtNDArray ndArray, long dim, DataType dTpe) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray argMax(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray argMax(PtNDArray ndArray, long dim, boolean keepDim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList topK(PtNDArray ndArray, long k, long axis, boolean largest, boolean sorted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray argMin(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray argMin(PtNDArray ndArray, long dim, boolean keepDim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray argSort(PtNDArray ndArray, long dim, boolean keepDim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray sort(PtNDArray ndArray, long dim, boolean descending) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray permute(PtNDArray ndArray, long[] dims) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray flip(PtNDArray ndArray, long[] dims) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray transpose(PtNDArray ndArray, long dim1, long dim2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean contentEqual(PtNDArray ndArray1, PtNDArray ndArray2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray add(PtNDArray ndArray1, PtNDArray ndArray2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void addi(PtNDArray ndArray1, PtNDArray ndArray2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray sub(PtNDArray ndArray1, PtNDArray ndArray2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void subi(PtNDArray ndArray1, PtNDArray ndArray2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray mul(PtNDArray ndArray1, PtNDArray ndArray2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void muli(PtNDArray ndArray1, PtNDArray ndArray2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray div(PtNDArray ndArray1, PtNDArray ndArray2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void divi(PtNDArray ndArray1, PtNDArray ndArray2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray remainder(PtNDArray ndArray1, PtNDArray ndArray2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void remainderi(PtNDArray ndArray1, PtNDArray ndArray2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray pow(PtNDArray ndArray1, PtNDArray ndArray2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void powi(PtNDArray ndArray1, PtNDArray ndArray2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray sign(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void signi(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray logicalAnd(PtNDArray ndArray1, PtNDArray ndArray2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray logicalOr(PtNDArray ndArray1, PtNDArray ndArray2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray logicalXor(PtNDArray ndArray1, PtNDArray ndArray2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray logicalNot(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray matmul(PtNDArray ndArray1, PtNDArray ndArray2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray bmm(PtNDArray ndArray1, PtNDArray ndArray2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray xlogy(PtNDArray ndArray1, PtNDArray ndArray2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray dot(PtNDArray ndArray1, PtNDArray ndArray2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray max(PtNDArray ndArray1, PtNDArray ndArray2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray max(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray max(PtNDArray ndArray, long dim, boolean keepDim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray min(PtNDArray ndArray1, PtNDArray ndArray2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray min(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray min(PtNDArray ndArray, long dim, boolean keepDim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList median(PtNDArray ndArray, long dim, boolean keepDim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray percentile(PtNDArray ndArray, Number percentile, long dim, boolean keepDim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray mean(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray mean(PtNDArray ndArray, long dim, boolean keepDim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray rot90(PtNDArray ndArray, int times, int[] axes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray sum(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray sum(PtNDArray ndArray, long[] dims, boolean keepDim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray cumProd(PtNDArray ndArray, long dim, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray prod(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray prod(PtNDArray ndArray, long dim, boolean keepDim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray cumSum(PtNDArray ndArray, long dim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray diagonal(PtNDArray ndArray, long offset, long axis1, long axis2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray oneHot(PtNDArray ndArray, int depth, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList split(PtNDArray ndArray, long size, long axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList split(PtNDArray ndArray, long[] indices, long axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray squeeze(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray squeeze(PtNDArray ndArray, long dim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray unsqueeze(PtNDArray ndArray, long dim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList unique(PtNDArray ndArray, Integer dim, boolean sorted, boolean returnInverse, boolean returnCounts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray flatten(PtNDArray ndArray, long startDim, long endDim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray fft(PtNDArray ndArray, long length, long axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray ifft(PtNDArray ndArray, long length, long axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray rfft(PtNDArray ndArray, long length, long axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray irfft(PtNDArray ndArray, long length, long axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray stft(PtNDArray ndArray, long nFft, long hopLength, PtNDArray window, boolean center, boolean normalize, boolean returnComplex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray fft2(PtNDArray ndArray, long[] sizes, long[] axes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray ifft2(PtNDArray ndArray, long[] sizes, long[] axes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray real(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray complex(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray conj(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray abs(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray square(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray floor(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray ceil(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray round(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray trunc(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray clip(PtNDArray ndArray, Number min, Number max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray exp(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray gammaln(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray log(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray log10(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray log2(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray sin(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray cos(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray tan(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray asin(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray acos(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray atan(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray atan2(PtNDArray self, PtNDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray sqrt(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray sinh(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray cosh(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray tanh(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray sigmoid(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray all(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray any(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray none(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray eq(PtNDArray self, PtNDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray neq(PtNDArray self, PtNDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray gt(PtNDArray self, PtNDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray gte(PtNDArray self, PtNDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray lt(PtNDArray self, PtNDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray lte(PtNDArray self, PtNDArray other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray neg(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void negi(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray isNaN(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray isInf(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray randint(PtNDManager manager, long low, long high, Shape size, DataType dataType, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray randperm(PtNDManager manager, long n, DataType dataType, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray normal(PtNDManager manager, double mean, double std, Shape size, DataType dataType, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray uniform(PtNDManager manager, double low, double high, Shape size, DataType dataType, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray eye(PtNDManager manager, int n, int m, DataType dataType, Device device, SparseFormat fmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray hannWindow(PtNDManager manager, long numPoints, boolean periodic, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray erfinv(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray erf(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray inverse(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray interpolate(PtNDArray ndArray, long[] size, int mode, boolean alignCorners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray linear(PtNDArray input, PtNDArray weight, PtNDArray bias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray embedding(PtNDArray input, PtNDArray weight, boolean sparse) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray relu(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray softPlus(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray softSign(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray leakyRelu(PtNDArray ndArray, double negativeSlope) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray elu(PtNDArray ndArray, double alpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray selu(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray gelu(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray convolution(PtNDArray ndArray, PtNDArray weight, PtNDArray bias, Shape stride, Shape padding, Shape dilation, int groups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray batchNorm(PtNDArray ndArray, PtNDArray gamma, PtNDArray beta, PtNDArray runningMean, PtNDArray runningVar, boolean isTraining, double momentum, double eps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray layerNorm(PtNDArray ndArray, Shape normalizedShape, PtNDArray gamma, PtNDArray beta, double eps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray normalize(PtNDArray ndArray, double p, long dim, double eps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray dropout(PtNDArray ndArray, double prob, boolean training) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList rnn(PtNDArray input, PtNDArray hx, NDList params, boolean hasBiases, int numLayers, RNN.Activation activation, double dropRate, boolean training, boolean bidirectional, boolean batchFirst) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList gru(PtNDArray input, PtNDArray hx, NDList params, boolean hasBiases, int numLayers, double dropRate, boolean training, boolean bidirectional, boolean batchFirst) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList lstm(PtNDArray input, NDList hx, NDList params, boolean hasBiases, int numLayers, double dropRate, boolean training, boolean bidirectional, boolean batchFirst) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray avgPool(PtNDArray ndArray, Shape kernelSize, Shape stride, Shape padding, boolean ceilMode, boolean countIncludePad) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray maxPool(PtNDArray ndArray, Shape kernelSize, Shape stride, Shape padding, boolean ceilMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray adaptiveMaxPool(PtNDArray ndArray, Shape outputSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray adaptiveAvgPool(PtNDArray ndArray, Shape outputSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray lpPool(PtNDArray ndArray, double normType, Shape kernelSize, Shape stride, boolean ceilMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DataType getDataType(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Device getDevice(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SparseFormat getSparseFormat(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Shape getShape(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ByteBuffer getByteBuffer(PtNDArray ndArray, boolean tryDirect) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void deleteNDArray(long handle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean requiresGrad(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getGradientFunctionNames(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void attachGradient(PtNDArray ndArray, boolean requiresGrad) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray detachGradient(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray getGradient(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void backward(PtNDArray ndArray, PtNDArray gradNd, boolean keepGraph, boolean createGraph) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void deleteModule(long pointer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setGraphExecutorOptimize(boolean enabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtSymbolBlock loadModule(PtNDManager manager, Path path, boolean mapLocation, String[] extraFileKeys, String[] extraFileValues, boolean trainParam) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtSymbolBlock loadModule(PtNDManager manager, InputStream is, boolean mapLocation, boolean hasSize) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long loadModuleHandle(InputStream is, Device device, boolean mapLocation, boolean hasSize) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeModule(PtSymbolBlock block, OutputStream os, boolean writeSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList moduleGetParams(PtSymbolBlock block, PtNDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String[] getMethodNames(PtSymbolBlock block) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void enableInferenceMode(PtSymbolBlock block) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void enableTrainingMode(PtSymbolBlock block) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void zeroGrad(PtNDArray weight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void adamUpdate(PtNDArray weight, PtNDArray grad, PtNDArray mean, PtNDArray variance, float lr, float learningRateBiasCorrection, float wd, float rescaleGrad, float clipGrad, float beta1, float beta2, float eps, boolean adamw) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void sgdUpdate(PtNDArray weight, PtNDArray grad, PtNDArray state, float lr, float wd, float rescaleGrad, float clipGrad, float momentum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Internal use only
    public static int getLayout(PtNDArray array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray norm(PtNDArray ndArray, int ord, int[] axes, boolean keepDims) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray nonZeros(PtNDArray ndArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PtNDArray diff(PtNDArray ndArray, int n, int dim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
