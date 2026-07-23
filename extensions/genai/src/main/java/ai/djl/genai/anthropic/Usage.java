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
package ai.djl.genai.anthropic;

import com.google.gson.annotations.SerializedName;

/**
 * A data class represents Anthropic schema.
 */
@SuppressWarnings("MissingJavadocMethod")
public class Usage {

    @SerializedName("cache_creation")
    private CacheCreation cacheCreation;

    @SerializedName("cache_creation_input_tokens")
    private int cacheCreationInputTokens;

    @SerializedName("cache_read_input_tokens")
    private int cacheReadInputTokens;

    @SerializedName("input_tokens")
    private int inputTokens;

    @SerializedName("output_tokens")
    private int outputTokens;

    @SerializedName("server_tool_use")
    private ServerToolUse serverToolUse;

    @SerializedName("service_tier")
    private String serviceTier;

    Usage(Builder builder) {
        this.cacheCreation = builder.cacheCreation;
        this.cacheCreationInputTokens = builder.cacheCreationInputTokens;
        this.cacheReadInputTokens = builder.cacheReadInputTokens;
        this.inputTokens = builder.inputTokens;
        this.outputTokens = builder.outputTokens;
        this.serverToolUse = builder.serverToolUse;
        this.serviceTier = builder.serviceTier;
    }

    public CacheCreation getCacheCreation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCacheCreationInputTokens() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCacheReadInputTokens() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getInputTokens() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getOutputTokens() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ServerToolUse getServerToolUse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getServiceTier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder for {@code Usage}.
     */
    public static final class Builder {

        CacheCreation cacheCreation;

        int cacheCreationInputTokens;

        int cacheReadInputTokens;

        int inputTokens;

        int outputTokens;

        ServerToolUse serverToolUse;

        String serviceTier;

        public Builder cacheCreation(CacheCreation cacheCreation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder cacheCreationInputTokens(int cacheCreationInputTokens) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder cacheReadInputTokens(int cacheReadInputTokens) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder inputTokens(int inputTokens) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder outputTokens(int outputTokens) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder serverToolUse(ServerToolUse serverToolUse) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder serviceTier(String serviceTier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Usage build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
