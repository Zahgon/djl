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
package ai.djl.onnxruntime.engine;

import ai.djl.engine.EngineException;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.onnxruntime.OnnxJavaType;
import ai.onnxruntime.OnnxTensor;
import ai.onnxruntime.OrtEnvironment;
import ai.onnxruntime.OrtException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;

final class OrtUtils {

    private OrtUtils() {
    }

    public static OnnxTensor toTensor(OrtEnvironment env, Buffer data, Shape shape, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static OnnxTensor toTensor(OrtEnvironment env, String[] inputs, Shape shape) throws OrtException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static OnnxTensor toTensor(OrtEnvironment env, Object inputs) throws OrtException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DataType toDataType(OnnxJavaType javaType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static FloatBuffer asFloatBuffer(Buffer data) {
        if (data instanceof ByteBuffer) {
            return ((ByteBuffer) data).asFloatBuffer();
        }
        return (FloatBuffer) data;
    }

    private static DoubleBuffer asDoubleBuffer(Buffer data) {
        if (data instanceof ByteBuffer) {
            return ((ByteBuffer) data).asDoubleBuffer();
        }
        return (DoubleBuffer) data;
    }

    private static IntBuffer asIntBuffer(Buffer data) {
        if (data instanceof ByteBuffer) {
            return ((ByteBuffer) data).asIntBuffer();
        }
        return (IntBuffer) data;
    }

    private static LongBuffer asLongBuffer(Buffer data) {
        if (data instanceof ByteBuffer) {
            return ((ByteBuffer) data).asLongBuffer();
        }
        return (LongBuffer) data;
    }
}
