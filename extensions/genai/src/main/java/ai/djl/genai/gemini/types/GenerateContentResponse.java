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
public class GenerateContentResponse {

    private List<Content> automaticFunctionCallingHistory;

    private List<Candidate> candidates;

    private String createTime;

    private String modelVersion;

    private PromptFeedback promptFeedback;

    private String responseId;

    private UsageMetadata usageMetadata;

    GenerateContentResponse(Builder builder) {
        automaticFunctionCallingHistory = builder.automaticFunctionCallingHistory;
        candidates = builder.candidates;
        createTime = builder.createTime;
        modelVersion = builder.modelVersion;
        promptFeedback = builder.promptFeedback;
        responseId = builder.responseId;
        usageMetadata = builder.usageMetadata;
    }

    public List<Content> getAutomaticFunctionCallingHistory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Candidate> getCandidates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCreateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getModelVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PromptFeedback getPromptFeedback() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getResponseId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UsageMetadata getUsageMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code GenerateContentResponse}.
     */
    public static final class Builder {

        List<Content> automaticFunctionCallingHistory = new ArrayList<>();

        List<Candidate> candidates = new ArrayList<>();

        String createTime;

        String modelVersion;

        PromptFeedback promptFeedback;

        String responseId;

        UsageMetadata usageMetadata;

        public Builder automaticFunctionCallingHistory(List<Content> automaticFunctionCallingHistory) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addAutomaticFunctionCallingHistory(Content automaticFunctionCallingHistory) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addAutomaticFunctionCallingHistory(Content.Builder automaticFunctionCallingHistory) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder candidates(List<Candidate> candidates) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addCandidate(Candidate candidate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addCandidate(Candidate.Builder candidate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder createTime(String createTime) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder modelVersion(String modelVersion) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder promptFeedback(PromptFeedback promptFeedback) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder promptFeedback(PromptFeedback.Builder promptFeedback) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder responseId(String responseId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder usageMetadata(UsageMetadata usageMetadata) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder usageMetadata(UsageMetadata.Builder usageMetadata) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GenerateContentResponse build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
