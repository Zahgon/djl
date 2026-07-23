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
package ai.djl.genai.anthropic;

import java.util.ArrayList;
import java.util.List;

/**
 * A data class represents Anthropic schema.
 */
@SuppressWarnings("MissingJavadocMethod")
public class Message {

    private String role;

    private List<Content> content;

    Message(Builder builder) {
        this.role = builder.role;
        this.content = builder.content;
    }

    public String getRole() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Content> getContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder text(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder image(byte[] image, String mimeType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder image(String imageUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder for {@code Message}.
     */
    public static final class Builder {

        String role = "user";

        List<Content> content;

        public Builder role(String role) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder content(List<Content> content) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addContent(Content.Builder content) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addContent(Content content) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder text(String text) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder image(String imageUrl) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder image(byte[] image, String mimeType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Message build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
