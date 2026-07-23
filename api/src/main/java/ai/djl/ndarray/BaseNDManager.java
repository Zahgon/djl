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
package ai.djl.ndarray;

import ai.djl.Device;
import ai.djl.engine.Engine;
import ai.djl.engine.StandardCapabilities;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.util.PairList;
import ai.djl.util.RandomUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.nio.ShortBuffer;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * {@code BaseNDManager} is the default implementation of {@link NDManager}.
 */
public abstract class BaseNDManager implements NDManager {

    private static final Logger logger = LoggerFactory.getLogger(BaseNDManager.class);

    protected NDManager parent;

    protected NDManager alternativeManager;

    protected String uid;

    protected String name;

    protected Device device;

    protected ConcurrentHashMap<String, AutoCloseable> resources;

    protected ConcurrentHashMap<String, TempResource> tempResources;

    protected AtomicBoolean closed = new AtomicBoolean(false);

    protected AtomicBoolean capped = new AtomicBoolean(false);

    @SuppressWarnings("this-escape")
    protected BaseNDManager(NDManager parent, Device device) {
        this.parent = parent;
        this.device = device == null ? defaultDevice() : device;
        resources = new ConcurrentHashMap<>();
        tempResources = new ConcurrentHashMap<>();
        uid = NDManager.nextUid();
        Engine engine = getEngine().getAlternativeEngine();
        if (engine != null) {
            // Use the same device if possible for efficiency
            if (this.device.isGpu() && engine.hasCapability(StandardCapabilities.CUDA)) {
                alternativeManager = engine.newBaseManager(this.device);
            } else {
                // Use the default device
                alternativeManager = engine.newBaseManager();
            }
        }
    }

    @Override
    public final Device defaultDevice() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray create(String[] data, Charset charset, Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray create(Shape shape, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray createCSR(Buffer data, long[] indptr, long[] indices, Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray createRowSparse(Buffer data, Shape dataShape, long[] indices, Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray createCoo(Buffer data, long[][] indices, Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList load(Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray full(Shape shape, float value, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray arange(float start, float stop, float step, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray eye(int rows, int cols, int k, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray linspace(float start, float stop, int num, boolean endpoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray randomInteger(long low, long high, Shape shape, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray randomPermutation(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray randomUniform(float low, float high, Shape shape, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray randomNormal(float loc, float scale, Shape shape, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray truncatedNormal(float loc, float scale, Shape shape, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray randomMultinomial(int n, NDArray pValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray randomMultinomial(int n, NDArray pValues, Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray sampleNormal(NDArray mu, NDArray sigma) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray sampleNormal(NDArray mu, NDArray sigma, Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray samplePoisson(NDArray lam) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray samplePoisson(NDArray lam, Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray sampleGamma(NDArray alpha, NDArray beta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray sampleGamma(NDArray alpha, NDArray beta, Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isOpen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void cap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDManager getParentManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDManager newSubManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Device getDevice() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<NDArray> getManagedArrays() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void attachInternal(String resourceId, AutoCloseable... resources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void attachUncappedInternal(String resourceId, AutoCloseable resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void tempAttachInternal(NDManager originalManager, String resourceId, NDResource resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void detachInternal(String resourceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void invoke(String operation, NDArray[] src, NDArray[] dest, PairList<String, ?> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList invoke(String operation, NDList src, PairList<String, ?> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void debugDump(int level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    NDManager getAlternativeManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void validateBuffer(Buffer buffer, DataType dataType, int expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isCompatible(DataType type1, DataType type2) {
        if (type1.getNumOfBytes() != type1.getNumOfBytes()) {
            return false;
        }
        if (type1.getNumOfBytes() == 2) {
            // fp16, bf16, int16, uint16 all uses ShortBuffer
            return true;
        }
        if (type1.getFormat() == type2.getFormat()) {
            return true;
        }
        return type1.isInteger() && type2.isInteger();
    }

    public static void copyBuffer(Buffer src, ByteBuffer target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static final class TempResource {

        private NDResource resource;

        private NDManager manager;

        private boolean detached;

        public TempResource(NDResource resource, NDManager manager) {
            this.resource = resource;
            this.manager = manager;
            this.detached = false;
        }

        public void returnResource() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
