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
public class UsageMetadata {

    private List<ModalityTokenCount> cacheTokensDetails;

    private Integer cachedContentTokenCount;

    private Integer candidatesTokenCount;

    private List<ModalityTokenCount> candidatesTokensDetails;

    private Integer promptTokenCount;

    private List<ModalityTokenCount> promptTokensDetails;

    private Integer thoughtsTokenCount;

    private Integer toolUsePromptTokenCount;

    private List<ModalityTokenCount> toolUsePromptTokensDetails;

    private Integer totalTokenCount;

    private TrafficType trafficType;

    UsageMetadata(Builder builder) {
        cacheTokensDetails = builder.cacheTokensDetails;
        cachedContentTokenCount = builder.cachedContentTokenCount;
        candidatesTokenCount = builder.candidatesTokenCount;
        candidatesTokensDetails = builder.candidatesTokensDetails;
        promptTokenCount = builder.promptTokenCount;
        promptTokensDetails = builder.promptTokensDetails;
        thoughtsTokenCount = builder.thoughtsTokenCount;
        toolUsePromptTokenCount = builder.toolUsePromptTokenCount;
        toolUsePromptTokensDetails = builder.toolUsePromptTokensDetails;
        totalTokenCount = builder.totalTokenCount;
        trafficType = builder.trafficType;
    }

    public List<ModalityTokenCount> getCacheTokensDetails() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getCachedContentTokenCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getCandidatesTokenCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ModalityTokenCount> getCandidatesTokensDetails() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getPromptTokenCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ModalityTokenCount> getPromptTokensDetails() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getThoughtsTokenCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getToolUsePromptTokenCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ModalityTokenCount> getToolUsePromptTokensDetails() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getTotalTokenCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TrafficType getTrafficType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code UsageMetadata}.
     */
    public static final class Builder {

        List<ModalityTokenCount> cacheTokensDetails = new ArrayList<>();

        Integer cachedContentTokenCount;

        Integer candidatesTokenCount;

        List<ModalityTokenCount> candidatesTokensDetails = new ArrayList<>();

        Integer promptTokenCount;

        List<ModalityTokenCount> promptTokensDetails = new ArrayList<>();

        Integer thoughtsTokenCount;

        Integer toolUsePromptTokenCount;

        List<ModalityTokenCount> toolUsePromptTokensDetails = new ArrayList<>();

        Integer totalTokenCount;

        TrafficType trafficType;

        public Builder cacheTokensDetails(List<ModalityTokenCount> cacheTokensDetails) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addCacheTokensDetail(ModalityTokenCount cacheTokensDetail) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addCacheTokensDetail(ModalityTokenCount.Builder cacheTokensDetail) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder cachedContentTokenCount(Integer cachedContentTokenCount) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder candidatesTokenCount(Integer candidatesTokenCount) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder candidatesTokensDetails(List<ModalityTokenCount> candidatesTokensDetails) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addCandidatesTokensDetail(ModalityTokenCount candidatesTokensDetail) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addCandidatesTokensDetail(ModalityTokenCount.Builder candidatesTokensDetail) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder promptTokenCount(Integer promptTokenCount) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder promptTokensDetails(List<ModalityTokenCount> promptTokensDetails) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addPromptTokensDetail(ModalityTokenCount promptTokensDetail) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addPromptTokensDetail(ModalityTokenCount.Builder promptTokensDetail) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder thoughtsTokenCount(Integer thoughtsTokenCount) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder toolUsePromptTokenCount(Integer toolUsePromptTokenCount) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder toolUsePromptTokensDetails(List<ModalityTokenCount> toolUsePromptTokensDetails) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addToolUsePromptTokensDetail(ModalityTokenCount toolUsePromptTokensDetail) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addToolUsePromptTokensDetail(ModalityTokenCount.Builder toolUsePromptTokensDetail) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder totalTokenCount(Integer totalTokenCount) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder trafficType(TrafficType trafficType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public UsageMetadata build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
