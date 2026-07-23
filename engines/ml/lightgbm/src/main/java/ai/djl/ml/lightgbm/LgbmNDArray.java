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

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrayAdapter;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.ndarray.types.SparseFormat;
import com.microsoft.ml.lightgbm.SWIGTYPE_p_double;
import com.microsoft.ml.lightgbm.SWIGTYPE_p_float;
import com.microsoft.ml.lightgbm.SWIGTYPE_p_void;
import com.microsoft.ml.lightgbm.lightgbmlib;
import com.microsoft.ml.lightgbm.lightgbmlibConstants;
import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;

/**
 * {@code LgbmNDArray} is the LightGBM implementation of {@link NDArray}.
 */
public class LgbmNDArray extends NDArrayAdapter {

    private ByteBuffer data;

    private SparseFormat format;

    private AtomicReference<SWIGTYPE_p_void> handle;

    private int typeConstant;

    private AtomicReference<SWIGTYPE_p_float> floatDataRef;

    private AtomicReference<SWIGTYPE_p_double> doubleDataRef;

    LgbmNDArray(NDManager manager, NDManager alternativeManager, ByteBuffer data, Shape shape, DataType dataType) {
        super(manager, alternativeManager, shape, dataType, NDManager.nextUid());
        this.data = data;
        this.format = SparseFormat.DENSE;
        manager.attachInternal(uid, this);
        handle = new AtomicReference<>();
        floatDataRef = new AtomicReference<>();
        doubleDataRef = new AtomicReference<>();
    }

    @Override
    public void returnResource(NDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SWIGTYPE_p_void getHandle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getRows() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCols() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTypeConstant() {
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
    public void detach() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
