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
package ai.djl.tensorflow.engine;

import ai.djl.Device;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.types.DataType;
import ai.djl.tensorflow.engine.javacpp.JavacppUtils;
import ai.djl.util.Preconditions;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.bytedeco.javacpp.PointerScope;
import org.tensorflow.internal.c_api.TFE_Context;
import org.tensorflow.internal.c_api.TFE_Op;
import org.tensorflow.internal.c_api.TFE_TensorHandle;
import org.tensorflow.internal.c_api.TF_Status;
import org.tensorflow.internal.c_api.global.tensorflow;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * An {@code TfOpExecutor} for executing TensorFlow operation eagerly.
 */
final class TfOpExecutor implements AutoCloseable {

    private TfNDManager manager;

    private TFE_Op opHandle;

    private AtomicBoolean closed;

    @SuppressWarnings({ "unchecked", "try" })
    TfOpExecutor(TfNDManager manager, TFE_Context eagerSessionHandle, String operation) {
        if (manager == null || eagerSessionHandle == null) {
            throw new IllegalArgumentException("eagerSessionHandle cannot be null");
        }
        this.manager = manager;
        closed = new AtomicBoolean(false);
        try (PointerScope ignore = new PointerScope()) {
            TF_Status status = TF_Status.newStatus();
            opHandle = TFE_Op.newOp(eagerSessionHandle, operation, status);
            status.throwExceptionIfNotOK();
            // keep the native pointer alive outside of the scope
            opHandle.retainReference();
        }
        setDevice(manager.getDevice());
    }

    public NDArray[] build(int numOutputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray buildSingletonOrThrow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // please make sure you close the output manually or attach to NDManager
    @SuppressWarnings({ "unchecked", "try" })
    public TFE_TensorHandle[] buildRawPointer(int numOutputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked", "try" })
    public TfOpExecutor addInput(NDArray input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked", "try" })
    public TfOpExecutor addInputList(NDArray[] inputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked", "try" })
    public TfOpExecutor setDevice(Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked", "try" })
    public TfOpExecutor addParam(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TfOpExecutor addParam(String name, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TfOpExecutor addParam(String name, float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TfOpExecutor addParam(String name, boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TfOpExecutor addParam(String name, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TfOpExecutor addParam(String name, long[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
