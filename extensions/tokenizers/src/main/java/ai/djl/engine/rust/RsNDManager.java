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
import ai.djl.engine.Engine;
import ai.djl.ndarray.BaseNDManager;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/**
 * {@code PtNDManager} is the Rust implementation of {@link NDManager}.
 */
public class RsNDManager extends BaseNDManager {

    private static final RsNDManager SYSTEM_MANAGER = new SystemManager();

    private RsNDManager(NDManager parent, Device device) {
        super(parent, device);
    }

    static RsNDManager getSystemManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ByteBuffer allocateDirect(int capacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray from(NDArray array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray create(Shape shape, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDArray create(Buffer data, Shape shape, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray create(String[] data, Charset charset, Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray createCoo(Buffer data, long[][] indices, Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray zeros(Shape shape, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray ones(Shape shape, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray full(Shape shape, float value, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray arange(int start, int stop, int step, DataType dataType) {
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
    public NDArray hanningWindow(long numPoints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RsNDManager newSubManager(Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Engine getEngine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int toRustDataType(DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The SystemManager is the root {@link RsNDManager} of which all others are children.
     */
    private static final class SystemManager extends RsNDManager implements SystemNDManager {

        SystemManager() {
            super(null, null);
        }
    }
}
