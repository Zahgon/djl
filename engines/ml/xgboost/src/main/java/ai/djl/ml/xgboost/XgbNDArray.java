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

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrayAdapter;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.ndarray.types.SparseFormat;
import ml.dmlc.xgboost4j.java.JniUtils;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicLong;

/**
 * {@code XgbNDArray} is the XGBoost implementation of {@link NDArray}.
 */
public class XgbNDArray extends NDArrayAdapter {

    private AtomicLong handle;

    private ByteBuffer data;

    private SparseFormat format;

    XgbNDArray(NDManager manager, NDManager alternativeManager, long handle, Shape shape, SparseFormat format) {
        super(manager, alternativeManager, shape, DataType.FLOAT32, String.valueOf(handle));
        this.handle = new AtomicLong(handle);
        this.format = format;
        manager.attachInternal(uid, this);
    }

    XgbNDArray(NDManager manager, NDManager alternativeManager, ByteBuffer data, Shape shape, DataType dataType) {
        super(manager, alternativeManager, shape, dataType, NDManager.nextUid());
        this.data = data;
        this.format = SparseFormat.DENSE;
        manager.attachInternal(uid, this);
    }

    public long getHandle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SparseFormat getSparseFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ByteBuffer toByteBuffer(boolean tryDirect) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void intern(NDArray replaced) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void returnResource(NDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void detach() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
