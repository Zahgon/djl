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
public class UrlMetadata {

    private String retrievedUrl;

    private UrlRetrievalStatus urlRetrievalStatus;

    UrlMetadata(Builder builder) {
        retrievedUrl = builder.retrievedUrl;
        urlRetrievalStatus = builder.urlRetrievalStatus;
    }

    public String getRetrievedUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UrlRetrievalStatus getUrlRetrievalStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code UrlMetadata}.
     */
    public static final class Builder {

        String retrievedUrl;

        UrlRetrievalStatus urlRetrievalStatus;

        public Builder retrievedUrl(String retrievedUrl) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder urlRetrievalStatus(UrlRetrievalStatus urlRetrievalStatus) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public UrlMetadata build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
