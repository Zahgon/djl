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
public class RagRetrievalConfigFilter {

    private String metadataFilter;

    private Double vectorDistanceThreshold;

    private Double vectorSimilarityThreshold;

    RagRetrievalConfigFilter(Builder builder) {
        metadataFilter = builder.metadataFilter;
        vectorDistanceThreshold = builder.vectorDistanceThreshold;
        vectorSimilarityThreshold = builder.vectorSimilarityThreshold;
    }

    public String getMetadataFilter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Double getVectorDistanceThreshold() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Double getVectorSimilarityThreshold() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code RagRetrievalConfigFilter}.
     */
    public static final class Builder {

        String metadataFilter;

        Double vectorDistanceThreshold;

        Double vectorSimilarityThreshold;

        public Builder metadataFilter(String metadataFilter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder vectorDistanceThreshold(Double vectorDistanceThreshold) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder vectorSimilarityThreshold(Double vectorSimilarityThreshold) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RagRetrievalConfigFilter build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
