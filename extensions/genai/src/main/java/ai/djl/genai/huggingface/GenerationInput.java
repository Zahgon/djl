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

import java.util.Map;

/**
 * A data class represents text generation schema.
 */
public class GenerationInput {

    private Object inputs;

    private Map<String, Object> parameters;

    private Boolean stream;

    GenerationInput(Builder builder) {
        this.inputs = builder.inputs;
        this.parameters = builder.parameters;
        this.stream = builder.stream;
    }

    public Object getInputs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder text(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder text(String[] inputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder for {@code ChatInput}.
     */
    public static final class Builder {

        Object inputs;

        Map<String, Object> parameters;

        Boolean stream;

        public Builder input(String text) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder inputs(String... inputs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder inputs(Object inputs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder config(GenerationConfig config) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder config(GenerationConfig.Builder config) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder stream(Boolean stream) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GenerationInput build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
