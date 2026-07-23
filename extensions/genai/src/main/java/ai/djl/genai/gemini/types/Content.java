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

import java.util.ArrayList;
import java.util.List;

/**
 * A data class represents Gemini schema.
 */
@SuppressWarnings("MissingJavadocMethod")
public class Content {

    private List<Part> parts;

    private String role;

    Content(Builder builder) {
        parts = builder.parts;
        role = builder.role;
    }

    public List<Part> getParts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRole() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder text(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder fileData(String fileUri, String mimeType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder inlineData(byte[] bytes, String mimeType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code Content}.
     */
    public static final class Builder {

        List<Part> parts = new ArrayList<>();

        String role;

        public Builder parts(List<Part> parts) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addPart(Part part) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addPart(Part.Builder part) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder role(String role) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Content build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
