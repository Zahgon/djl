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
package ai.djl.ml.lightgbm.jni;

import ai.djl.engine.EngineException;
import ai.djl.ml.lightgbm.LgbmDataset;
import ai.djl.ml.lightgbm.LgbmNDArray;
import ai.djl.ml.lightgbm.LgbmNDManager;
import ai.djl.ml.lightgbm.LgbmSymbolBlock;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.types.DataType;
import ai.djl.util.Pair;
import com.microsoft.ml.lightgbm.SWIGTYPE_p_double;
import com.microsoft.ml.lightgbm.SWIGTYPE_p_int;
import com.microsoft.ml.lightgbm.SWIGTYPE_p_long_long;
import com.microsoft.ml.lightgbm.SWIGTYPE_p_p_void;
import com.microsoft.ml.lightgbm.lightgbmlib;
import com.microsoft.ml.lightgbm.lightgbmlibConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;

/**
 * DJL class that has access to LightGBM JNI.
 */
@SuppressWarnings("MissingJavadocMethod")
public final class JniUtils {

    private JniUtils() {
    }

    public static void checkCall(int result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LgbmSymbolBlock loadModel(LgbmNDManager manager, String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void freeModel(SWIGTYPE_p_p_void handle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Pair<Integer, ByteBuffer> inference(SWIGTYPE_p_p_void model, int iterations, NDArray a, int inferenceType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Pair<Integer, ByteBuffer> inferenceMat(SWIGTYPE_p_p_void model, int iterations, LgbmNDArray a, int inferenceType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int calculateBufferLength(SWIGTYPE_p_p_void model, int inferenceType, int rows, int iterations) {
        SWIGTYPE_p_int numClasses = lightgbmlib.new_intp();
        SWIGTYPE_p_int numFeatures = lightgbmlib.new_intp();
        try {
            int outFlag = lightgbmlib.LGBM_BoosterGetNumClasses(lightgbmlib.voidpp_value(model), numClasses);
            checkCall(outFlag);
            int classes = lightgbmlib.intp_value(numClasses);
            if (inferenceType == lightgbmlibConstants.C_API_PREDICT_NORMAL || inferenceType == lightgbmlibConstants.C_API_PREDICT_RAW_SCORE) {
                return classes * rows;
            } else if (inferenceType == lightgbmlibConstants.C_API_PREDICT_LEAF_INDEX) {
                return classes * rows * iterations;
            } else if (inferenceType == lightgbmlibConstants.C_API_PREDICT_CONTRIB) {
                int outFlag2 = lightgbmlib.LGBM_BoosterGetNumFeature(lightgbmlib.voidpp_value(model), numFeatures);
                checkCall(outFlag2);
                int features = lightgbmlib.intp_value(numFeatures);
                return classes * rows * (features + 1);
            } else {
                throw new IllegalArgumentException("Unsupported inference type: " + inferenceType);
            }
        } finally {
            lightgbmlib.delete_intp(numClasses);
            lightgbmlib.delete_intp(numFeatures);
        }
    }

    public static SWIGTYPE_p_p_void datasetFromFile(String fileName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SWIGTYPE_p_p_void datasetFromArray(LgbmNDArray a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int datasetGetRows(SWIGTYPE_p_p_void handle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int datasetGetCols(SWIGTYPE_p_p_void handle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void freeDataset(SWIGTYPE_p_p_void handle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
