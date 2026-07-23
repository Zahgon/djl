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
public class DynamicRetrievalConfig {

    private Float dynamicThreshold;

    private DynamicRetrievalConfigMode mode;

    DynamicRetrievalConfig(Builder builder) {
        dynamicThreshold = builder.dynamicThreshold;
        mode = builder.mode;
    }

    public Float getDynamicThreshold() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DynamicRetrievalConfigMode getMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code DynamicRetrievalConfig}.
     */
    public static final class Builder {

        Float dynamicThreshold;

        DynamicRetrievalConfigMode mode;

        public Builder dynamicThreshold(Float dynamicThreshold) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder mode(DynamicRetrievalConfigMode mode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DynamicRetrievalConfig build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
