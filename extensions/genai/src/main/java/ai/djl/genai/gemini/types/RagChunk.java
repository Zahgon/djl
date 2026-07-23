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
public class RagChunk {

    private RagChunkPageSpan pageSpan;

    private String text;

    RagChunk(Builder builder) {
        pageSpan = builder.pageSpan;
        text = builder.text;
    }

    public RagChunkPageSpan getPageSpan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code RagChunk}.
     */
    public static final class Builder {

        RagChunkPageSpan pageSpan;

        String text;

        public Builder pageSpan(RagChunkPageSpan pageSpan) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder pageSpan(RagChunkPageSpan.Builder pageSpan) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder text(String text) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RagChunk build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
