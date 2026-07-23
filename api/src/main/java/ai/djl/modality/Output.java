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
package ai.djl.modality;

import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

/**
 * A class stores the generic inference results.
 */
public class Output extends Input {

    private static final long serialVersionUID = 1L;

    private int code;

    private String message;

    /**
     * Constructs a {@code Output} instance.
     */
    public Output() {
        this(200, "OK");
    }

    /**
     * Constructs a {@code Output} with specified {@code requestId}, {@code code} and {@code
     * message}.
     *
     * @param code the status code of the output
     * @param message the status message of the output
     */
    public Output(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCode(int code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMessage(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] encode() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Output decode(InputStream is) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean deepEquals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
