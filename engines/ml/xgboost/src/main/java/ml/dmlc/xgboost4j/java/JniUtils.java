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
package ml.dmlc.xgboost4j.java;

import ai.djl.engine.EngineException;
import ai.djl.ml.xgboost.XgbNDArray;
import ai.djl.ml.xgboost.XgbNDManager;
import ai.djl.ml.xgboost.XgbSymbolBlock;
import ai.djl.ndarray.types.Shape;
import com.sun.jna.Native;
import com.sun.jna.PointerProxy;
import java.nio.Buffer;

/**
 * DJL class that has access to XGBoost JNI.
 */
@SuppressWarnings("MissingJavadocMethod")
public final class JniUtils {

    private JniUtils() {
    }

    public static void checkCall(int ret) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static XgbSymbolBlock loadModel(XgbNDManager manager, String modelPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long createDMatrix(Buffer buf, Shape shape, float missing) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long createDMatrix(ColumnBatch columnBatch, float missing, int nthread) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long createDMatrixCSR(long[] indptr, int[] indices, float[] array, float missing, int nthread) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void deleteDMatrix(long handle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static float[] inference(XgbSymbolBlock block, XgbNDArray array, int treeLimit, XgbSymbolBlock.Mode mode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void deleteModel(long handle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static long createBoosterHandle(long[] matrixHandles) {
        long[] handles = new long[1];
        checkCall(XGBoostJNI.XGBoosterCreate(matrixHandles, handles));
        return handles[0];
    }
}
