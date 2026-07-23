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
import ai.djl.Model;
import ai.djl.engine.Engine;
import ai.djl.engine.EngineException;
import ai.djl.ml.lightgbm.jni.LibUtils;
import ai.djl.ndarray.NDManager;
import java.io.IOException;

/**
 * The {@code LgbmEngine} is an implementation of the {@link Engine} based on the <a
 * href="https://github.com/microsoft/LightGBM">LightGBM</a>.
 *
 * <p>To get an instance of the {@code LgbmEngine} when it is not the default Engine, call {@link
 * Engine#getEngine(String)} with the Engine name "LightGBM".
 */
public final class LgbmEngine extends Engine {

    public static final String ENGINE_NAME = "LightGBM";

    public static final String ENGINE_VERSION = "3.2.110";

    static final int RANK = 10;

    private Engine alternativeEngine;

    private boolean initialized;

    private LgbmEngine() {
        try {
            LibUtils.loadNative();
        } catch (IOException e) {
            throw new EngineException("Failed to initialize LightGBMEngine", e);
        }
    }

    static Engine newInstance() {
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
    public boolean hasCapability(String capability) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Model newModel(String name, Device device) {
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
}
