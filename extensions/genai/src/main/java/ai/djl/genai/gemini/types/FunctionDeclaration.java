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

import ai.djl.genai.FunctionUtils;
import ai.djl.util.Pair;
import ai.djl.util.PairList;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * A data class represents Gemini schema.
 */
@SuppressWarnings("MissingJavadocMethod")
public class FunctionDeclaration {

    private Behavior behavior;

    private String description;

    private String name;

    private Schema parameters;

    private Object parametersJsonSchema;

    private Schema response;

    private Object responseJsonSchema;

    FunctionDeclaration(Builder builder) {
        behavior = builder.behavior;
        description = builder.description;
        name = builder.name;
        parameters = builder.parameters;
        parametersJsonSchema = builder.parametersJsonSchema;
        response = builder.response;
        responseJsonSchema = builder.responseJsonSchema;
    }

    public Behavior getBehavior() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Schema getParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getParametersJsonSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Schema getResponse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getResponseJsonSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder function(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code FunctionDeclaration}.
     */
    public static final class Builder {

        Behavior behavior;

        String description;

        String name;

        Schema parameters;

        Object parametersJsonSchema;

        Schema response;

        Object responseJsonSchema;

        public Builder behavior(Behavior behavior) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder description(String description) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder name(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder parameters(Schema parameters) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder parameters(Schema.Builder parameters) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder parametersJsonSchema(Object parametersJsonSchema) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder response(Schema response) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder response(Schema.Builder response) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder responseJsonSchema(Object responseJsonSchema) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public FunctionDeclaration build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
