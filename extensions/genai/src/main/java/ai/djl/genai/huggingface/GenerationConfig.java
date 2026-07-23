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
package ai.djl.genai.huggingface;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * A data class represents text generation schema.
 */
public class GenerationConfig {

    private Map<String, Object> parameters;

    GenerationConfig(Map<String, Object> parameters) {
        this.parameters = parameters;
    }

    public Map<String, Object> getParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder for {@code GenerationConfig}.
     */
    public static final class Builder {

        private Map<String, Object> parameters = new ConcurrentHashMap<>();

        public Builder doSample(Boolean doSample) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder seed(Integer seed) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder temperature(Float temperature) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder repetitionPenalty(Float repetitionPenalty) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder topK(Integer topK) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder topP(Float topP) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder maxNewTokens(Integer maxNewTokens) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder details(Boolean details) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder returnFullText(Boolean returnFullText) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder stopSequences(List<String> stopSequences) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder decoderInputDetails(Boolean decoderInputDetails) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addParameter(String key, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GenerationConfig build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
