/*
 * Copyright 2021 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.ml.xgboost;

import ai.djl.Device;
import ai.djl.engine.Engine;
import ai.djl.ndarray.BaseNDManager;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.ndarray.types.SparseFormat;
import ai.djl.util.JsonUtils;
import com.google.gson.JsonArray;
import ml.dmlc.xgboost4j.java.ColumnBatch;
import ml.dmlc.xgboost4j.java.JniUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Arrays;

/**
 * {@code XgbNDManager} is the XGBoost implementation of {@link NDManager}.
 */
public class XgbNDManager extends BaseNDManager {

    private static final XgbNDManager SYSTEM_MANAGER = new SystemManager();

    private float missingValue = Float.NaN;

    private int nthread = 1;

    private XgbNDManager(NDManager parent, Device device) {
        super(parent, device);
    }

    static XgbNDManager getSystemManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMissingValue(float missingValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNthread(int nthread) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ByteBuffer allocateDirect(int capacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public XgbNDArray from(NDArray array) {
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

    public NDArray create(ColumnBatch columnBatch, float missing, int nthread) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray create(Buffer data, Shape shape, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray createCSR(Buffer buffer, long[] indptr, long[] indices, Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The SystemManager is the root {@link XgbNDManager} of which all others are children.
     */
    private static final class SystemManager extends XgbNDManager implements SystemNDManager {

        SystemManager() {
            super(null, null);
        }
    }
}
