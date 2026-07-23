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
public class GroundingMetadata {

    private List<GroundingChunk> groundingChunks;

    private List<GroundingSupport> groundingSupports;

    private RetrievalMetadata retrievalMetadata;

    private List<String> retrievalQueries;

    private SearchEntryPoint searchEntryPoint;

    private List<String> webSearchQueries;

    GroundingMetadata(Builder builder) {
        groundingChunks = builder.groundingChunks;
        groundingSupports = builder.groundingSupports;
        retrievalMetadata = builder.retrievalMetadata;
        retrievalQueries = builder.retrievalQueries;
        searchEntryPoint = builder.searchEntryPoint;
        webSearchQueries = builder.webSearchQueries;
    }

    public List<GroundingChunk> getGroundingChunks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<GroundingSupport> getGroundingSupports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RetrievalMetadata getRetrievalMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getRetrievalQueries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SearchEntryPoint getSearchEntryPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getWebSearchQueries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code GroundingMetadata}.
     */
    public static final class Builder {

        List<GroundingChunk> groundingChunks = new ArrayList<>();

        List<GroundingSupport> groundingSupports = new ArrayList<>();

        RetrievalMetadata retrievalMetadata;

        List<String> retrievalQueries;

        SearchEntryPoint searchEntryPoint;

        List<String> webSearchQueries;

        public Builder groundingChunks(List<GroundingChunk> groundingChunks) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addGroundingChunk(GroundingChunk groundingChunk) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addGroundingChunk(GroundingChunk.Builder groundingChunk) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder groundingSupports(List<GroundingSupport> groundingSupports) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addGroundingSupport(GroundingSupport groundingSupport) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addGroundingSupport(GroundingSupport.Builder groundingSupport) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder retrievalMetadata(RetrievalMetadata retrievalMetadata) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder retrievalMetadata(RetrievalMetadata.Builder retrievalMetadata) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder retrievalQueries(List<String> retrievalQueries) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder searchEntryPoint(SearchEntryPoint searchEntryPoint) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder searchEntryPoint(SearchEntryPoint.Builder searchEntryPoint) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder webSearchQueries(List<String> webSearchQueries) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GroundingMetadata build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
