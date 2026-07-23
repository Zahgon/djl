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

/**
 * A data class represents Gemini schema.
 */
@SuppressWarnings("MissingJavadocMethod")
public class FileData {

    private String displayName;

    private String fileUri;

    private String mimeType;

    FileData(Builder builder) {
        displayName = builder.displayName;
        fileUri = builder.fileUri;
        mimeType = builder.mimeType;
    }

    public String getDisplayName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFileUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMimeType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code FileData}.
     */
    public static final class Builder {

        String displayName;

        String fileUri;

        String mimeType;

        public Builder displayName(String displayName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder fileUri(String fileUri) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder mimeType(String mimeType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public FileData build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
