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
public class Citation {

    private Integer endIndex;

    private String license;

    private GoogleTypeDate publicationDate;

    private Integer startIndex;

    private String title;

    private String uri;

    Citation(Builder builder) {
        endIndex = builder.endIndex;
        license = builder.license;
        publicationDate = builder.publicationDate;
        startIndex = builder.startIndex;
        title = builder.title;
        uri = builder.uri;
    }

    public Integer getEndIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLicense() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GoogleTypeDate getPublicationDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getStartIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTitle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code Citation}.
     */
    public static final class Builder {

        Integer endIndex;

        String license;

        GoogleTypeDate publicationDate;

        Integer startIndex;

        String title;

        String uri;

        public Builder endIndex(Integer endIndex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder license(String license) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder publicationDate(GoogleTypeDate publicationDate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder publicationDate(GoogleTypeDate.Builder publicationDate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder startIndex(Integer startIndex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder title(String title) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder uri(String uri) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Citation build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
