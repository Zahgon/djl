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
public class Segment {

    private Integer endIndex;

    private Integer partIndex;

    private Integer startIndex;

    private String text;

    Segment(Builder builder) {
        endIndex = builder.endIndex;
        partIndex = builder.partIndex;
        startIndex = builder.startIndex;
        text = builder.text;
    }

    public Integer getEndIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getPartIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getStartIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code Segment}.
     */
    public static final class Builder {

        Integer endIndex;

        Integer partIndex;

        Integer startIndex;

        String text;

        public Builder endIndex(Integer endIndex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder partIndex(Integer partIndex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder startIndex(Integer startIndex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder text(String text) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Segment build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
