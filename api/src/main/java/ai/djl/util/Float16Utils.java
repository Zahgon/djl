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
package ai.djl.util;

import ai.djl.ndarray.NDManager;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;

/**
 * {@code Float16Utils} is a set of utilities for working with float16.
 */
@SuppressWarnings("PMD.AvoidUsingShortType")
public final class Float16Utils {

    public static final short ONE = floatToHalf(1);

    private Float16Utils() {
    }

    public static float[] fromByteBuffer(ByteBuffer buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static float[] fromShortBuffer(ShortBuffer buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ByteBuffer toByteBuffer(NDManager manager, float[] floats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static short floatToHalf(float fVal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static float halfToFloat(short half) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
