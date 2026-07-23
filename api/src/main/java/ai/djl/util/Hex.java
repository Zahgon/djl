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
package ai.djl.util;

/**
 * {@code Hex} is a set of utilities for working with Hexadecimal Strings.
 */
public final class Hex {

    private static final char[] HEX_CHARS = { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f' };

    private Hex() {
    }

    public static String toHexString(byte[] block) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toHexString(byte[] block, int start, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] toByteArray(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
