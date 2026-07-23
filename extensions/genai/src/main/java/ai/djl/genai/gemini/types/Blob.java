/*
 * Copyright 2025 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.genai.gemini.types;

import java.util.Base64;

/**
 * A data class represents Gemini schema.
 */
@SuppressWarnings("MissingJavadocMethod")
public class Blob {

    private String data;

    private String displayName;

    private String mimeType;

    Blob(Builder builder) {
        data = builder.data;
        displayName = builder.displayName;
        mimeType = builder.mimeType;
    }

    public String getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDisplayName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMimeType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code Blob}.
     */
    public static final class Builder {

        String data;

        String displayName;

        String mimeType;

        public Builder data(byte[] data) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder data(String data) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder displayName(String displayName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder mimeType(String mimeType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Blob build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
