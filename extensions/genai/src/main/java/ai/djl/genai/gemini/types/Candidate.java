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
public class Candidate {

    private Double avgLogprobs;

    private CitationMetadata citationMetadata;

    private Content content;

    private String finishMessage;

    private FinishReason finishReason;

    private GroundingMetadata groundingMetadata;

    private Integer index;

    private LogprobsResult logprobsResult;

    private List<SafetyRating> safetyRatings;

    private Integer tokenCount;

    private UrlContextMetadata urlContextMetadata;

    Candidate(Builder builder) {
        avgLogprobs = builder.avgLogprobs;
        citationMetadata = builder.citationMetadata;
        content = builder.content;
        finishMessage = builder.finishMessage;
        finishReason = builder.finishReason;
        groundingMetadata = builder.groundingMetadata;
        index = builder.index;
        logprobsResult = builder.logprobsResult;
        safetyRatings = builder.safetyRatings;
        tokenCount = builder.tokenCount;
        urlContextMetadata = builder.urlContextMetadata;
    }

    public Double getAvgLogprobs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CitationMetadata getCitationMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Content getContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFinishMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FinishReason getFinishReason() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GroundingMetadata getGroundingMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LogprobsResult getLogprobsResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<SafetyRating> getSafetyRatings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getTokenCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UrlContextMetadata getUrlContextMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code Candidate}.
     */
    public static final class Builder {

        Double avgLogprobs;

        CitationMetadata citationMetadata;

        Content content;

        String finishMessage;

        FinishReason finishReason;

        GroundingMetadata groundingMetadata;

        Integer index;

        LogprobsResult logprobsResult;

        List<SafetyRating> safetyRatings = new ArrayList<>();

        Integer tokenCount;

        UrlContextMetadata urlContextMetadata;

        public Builder avgLogprobs(Double avgLogprobs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder citationMetadata(CitationMetadata citationMetadata) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder citationMetadata(CitationMetadata.Builder citationMetadata) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder content(Content content) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder content(Content.Builder content) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder finishMessage(String finishMessage) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder finishReason(FinishReason finishReason) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder groundingMetadata(GroundingMetadata groundingMetadata) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder groundingMetadata(GroundingMetadata.Builder groundingMetadata) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder index(Integer index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder logprobsResult(LogprobsResult logprobsResult) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder logprobsResult(LogprobsResult.Builder logprobsResult) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder safetyRatings(List<SafetyRating> safetyRatings) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addSafetyRating(SafetyRating safetyRating) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addSafetyRating(SafetyRating.Builder safetyRating) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder tokenCount(Integer tokenCount) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder urlContextMetadata(UrlContextMetadata urlContextMetadata) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder urlContextMetadata(UrlContextMetadata.Builder urlContextMetadata) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Candidate build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
