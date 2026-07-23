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
public class VertexRagStore {

    private List<String> ragCorpora;

    private List<VertexRagStoreRagResource> ragResources;

    private RagRetrievalConfig ragRetrievalConfig;

    private Integer similarityTopK;

    private Boolean storeContext;

    private Double vectorDistanceThreshold;

    VertexRagStore(Builder builder) {
        ragCorpora = builder.ragCorpora;
        ragResources = builder.ragResources;
        ragRetrievalConfig = builder.ragRetrievalConfig;
        similarityTopK = builder.similarityTopK;
        storeContext = builder.storeContext;
        vectorDistanceThreshold = builder.vectorDistanceThreshold;
    }

    public List<String> getRagCorpora() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<VertexRagStoreRagResource> getRagResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RagRetrievalConfig getRagRetrievalConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getSimilarityTopK() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getStoreContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Double getVectorDistanceThreshold() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code VertexRagStore}.
     */
    public static final class Builder {

        List<String> ragCorpora;

        List<VertexRagStoreRagResource> ragResources = new ArrayList<>();

        RagRetrievalConfig ragRetrievalConfig;

        Integer similarityTopK;

        Boolean storeContext;

        Double vectorDistanceThreshold;

        public Builder ragCorpora(List<String> ragCorpora) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder ragResources(List<VertexRagStoreRagResource> ragResources) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addRagResource(VertexRagStoreRagResource ragResource) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addRagResource(VertexRagStoreRagResource.Builder ragResource) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder ragRetrievalConfig(RagRetrievalConfig ragRetrievalConfig) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder ragRetrievalConfig(RagRetrievalConfig.Builder ragRetrievalConfig) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder similarityTopK(Integer similarityTopK) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder storeContext(Boolean storeContext) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder vectorDistanceThreshold(Double vectorDistanceThreshold) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public VertexRagStore build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
