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
public class SafetySetting {

    private HarmCategory category;

    private HarmBlockMethod method;

    private HarmBlockThreshold threshold;

    SafetySetting(Builder builder) {
        category = builder.category;
        method = builder.method;
        threshold = builder.threshold;
    }

    public HarmCategory getCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HarmBlockMethod getMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HarmBlockThreshold getThreshold() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code SafetySetting}.
     */
    public static final class Builder {

        HarmCategory category;

        HarmBlockMethod method;

        HarmBlockThreshold threshold;

        public Builder category(HarmCategory category) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder method(HarmBlockMethod method) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder threshold(HarmBlockThreshold threshold) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SafetySetting build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
