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

import ai.djl.genai.FunctionUtils;
import ai.djl.util.JsonUtils;
import ai.djl.util.Pair;
import ai.djl.util.PairList;
import com.google.gson.JsonObject;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * A data class represents chat completion schema.
 */
@SuppressWarnings({ "MissingJavadocMethod", "serial" })
public class Function implements Serializable {

    private static final long serialVersionUID = 1L;

    private String name;

    private String description;

    private Object parameters;

    public Function(Builder builder) {
        name = builder.name;
        description = builder.description;
        parameters = builder.parameters;
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder function(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder for {@code Function}.
     */
    public static final class Builder {

        String name;

        String description;

        Object parameters;

        public Builder name(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder description(String description) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder parameters(Object parameters) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder parameters(String parameters) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Function build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
