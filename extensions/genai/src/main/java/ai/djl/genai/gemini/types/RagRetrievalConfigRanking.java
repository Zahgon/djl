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
public class RagRetrievalConfigRanking {

    private RagRetrievalConfigRankingLlmRanker llmRanker;

    private RagRetrievalConfigRankingRankService rankService;

    RagRetrievalConfigRanking(Builder builder) {
        llmRanker = builder.llmRanker;
        rankService = builder.rankService;
    }

    public RagRetrievalConfigRankingLlmRanker getLlmRanker() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RagRetrievalConfigRankingRankService getRankService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code RagRetrievalConfigRanking}.
     */
    public static final class Builder {

        RagRetrievalConfigRankingLlmRanker llmRanker;

        RagRetrievalConfigRankingRankService rankService;

        public Builder llmRanker(RagRetrievalConfigRankingLlmRanker llmRanker) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder llmRanker(RagRetrievalConfigRankingLlmRanker.Builder llmRanker) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder rankService(RagRetrievalConfigRankingRankService rankService) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder rankService(RagRetrievalConfigRankingRankService.Builder rankService) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RagRetrievalConfigRanking build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
