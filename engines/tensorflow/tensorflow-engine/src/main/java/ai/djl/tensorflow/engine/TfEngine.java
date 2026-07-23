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
package ai.djl.tensorflow.engine;

import ai.djl.Device;
import ai.djl.Model;
import ai.djl.engine.Engine;
import ai.djl.engine.EngineException;
import ai.djl.engine.StandardCapabilities;
import ai.djl.ndarray.NDManager;
import ai.djl.nn.SymbolBlock;
import ai.djl.tensorflow.engine.javacpp.JavacppUtils;
import ai.djl.tensorflow.engine.javacpp.LibUtils;
import org.bytedeco.javacpp.PointerScope;
import org.tensorflow.TensorFlow;
import org.tensorflow.internal.c_api.TFE_Context;
import org.tensorflow.internal.c_api.TF_DeviceList;
import org.tensorflow.internal.c_api.TF_Status;
import org.tensorflow.internal.c_api.global.tensorflow;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/**
 * The {@code TfEngine} is an implementation of the {@link Engine} based on the <a
 * href="https://www.tensorflow.org/">Tensorflow Deep Learning Framework</a>.
 *
 * <p>To get an instance of the {@code TfEngine} when it is not the default Engine, call {@link
 * Engine#getEngine(String)} with the Engine name "TensorFlow".
 */
public final class TfEngine extends Engine implements AutoCloseable {

    public static final String ENGINE_NAME = "TensorFlow";

    static final int RANK = 3;

    private static AtomicReference<TFE_Context> eagerSessionHandle;

    private TfEngine() {
    }

    static TfEngine newInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Model newModel(String name, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SymbolBlock newSymbolBlock(NDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Engine getAlternativeEngine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getEngineName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getRank() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings({ "unchecked", "try" })
    public boolean hasCapability(String capability) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDManager newBaseManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDManager newBaseManager(Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    TFE_Context getEagerSession() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
