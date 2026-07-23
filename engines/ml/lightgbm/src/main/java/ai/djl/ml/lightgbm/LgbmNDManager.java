/*
 * Copyright 2022 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.ml.lightgbm;

import ai.djl.Device;
import ai.djl.engine.Engine;
import ai.djl.ndarray.BaseNDManager;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.file.Path;

/**
 * {@code LgbmNDManager} is the LightGBM implementation of {@link NDManager}.
 */
public class LgbmNDManager extends BaseNDManager {

    private static final LgbmNDManager SYSTEM_MANAGER = new SystemManager();

    private LgbmNDManager(NDManager parent, Device device) {
        super(parent, device);
    }

    static LgbmNDManager getSystemManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ByteBuffer allocateDirect(int capacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LgbmNDArray from(NDArray array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDManager newSubManager(Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Engine getEngine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray create(Buffer data, Shape shape, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList load(Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The SystemManager is the root {@link LgbmNDManager} of which all others are children.
     */
    private static final class SystemManager extends LgbmNDManager implements SystemNDManager {

        SystemManager() {
            super(null, null);
        }
    }
}
