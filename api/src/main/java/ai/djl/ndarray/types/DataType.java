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
package ai.djl.ndarray.types;

import ai.djl.ndarray.NDArray;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.nio.ShortBuffer;

/**
 * An enum representing the underlying {@link NDArray}'s data type.
 */
public enum DataType {

    // do not change order, pytorch engine rely on DataType.ordinal()
    FLOAT32(Format.FLOATING, 4),
    FLOAT64(Format.FLOATING, 8),
    FLOAT16(Format.FLOATING, 2),
    UINT8(Format.UINT, 1),
    INT32(Format.INT, 4),
    INT8(Format.INT, 1),
    INT64(Format.INT, 8),
    BOOLEAN(Format.BOOLEAN, 1),
    COMPLEX64(Format.FLOATING, 4),
    UNKNOWN(Format.UNKNOWN, 0),
    STRING(Format.STRING, -1),
    BFLOAT16(Format.FLOATING, 2),
    UINT64(Format.UINT, 8),
    UINT32(Format.UINT, 4),
    UINT16(Format.UINT, 2),
    INT16(Format.INT, 2);

    /**
     * The general data type format categories.
     */
    public enum Format {

        FLOATING,
        UINT,
        INT,
        BOOLEAN,
        STRING,
        UNKNOWN
    }

    private Format format;

    private int numOfBytes;

    DataType(Format format, int numOfBytes) {
        this.format = format;
        this.numOfBytes = numOfBytes;
    }

    public int getNumOfBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Format getFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFloating() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInteger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBoolean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DataType fromBuffer(Buffer data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DataType fromNumpy(String dtype) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DataType fromSafetensors(String dtype) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Buffer asDataType(ByteBuffer data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String asNumpy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String asSafetensors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
