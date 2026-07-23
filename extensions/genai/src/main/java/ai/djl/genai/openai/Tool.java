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
package ai.djl.genai.openai;

import java.io.Serializable;

/**
 * A data class represents chat completion schema.
 */
@SuppressWarnings("MissingJavadocMethod")
public class Tool implements Serializable {

    private static final long serialVersionUID = 1L;

    private String type;

    private Function function;

    Tool(Builder builder) {
        type = builder.type;
        function = builder.function;
    }

    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Function getFunction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tool of(Function function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tool of(Function.Builder function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder for {@code Tool}.
     */
    public static final class Builder {

        String type;

        Function function;

        public Builder type(String type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder function(Function function) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder function(Function.Builder function) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Tool build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
