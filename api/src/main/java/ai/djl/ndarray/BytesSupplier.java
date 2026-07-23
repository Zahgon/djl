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
package ai.djl.ndarray;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

/**
 * Represents a supplier of {@code byte[]}.
 */
public interface BytesSupplier {

    default byte[] getAsBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String getAsString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Object getAsObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@code ByteBuffer} presentation of the object.
     *
     * @return the {@code ByteBuffer} presentation of the object
     */
    ByteBuffer toByteBuffer();

    static BytesSupplier wrap(byte[] buf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static BytesSupplier wrap(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static BytesSupplier wrapAsJson(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
