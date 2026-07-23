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
public class Thinking {

    private String type;

    @SerializedName("budget_tokens")
    private int budgetTokens;

    Thinking(Builder builder) {
        this.type = builder.type;
        this.budgetTokens = builder.budgetTokens;
    }

    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getBudgetTokens() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder for {@code Thinking}.
     */
    public static final class Builder {

        String type;

        int budgetTokens;

        public Builder type(String type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder budgetTokens(int budgetTokens) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Thinking build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
