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
public class Tool {

    private String type;

    private String name;

    private String description;

    @SerializedName("input_schema")
    private Object inputSchema;

    @SerializedName("cache_control")
    private CacheControl cacheControl;

    Tool(Builder builder) {
        this.type = builder.type;
        this.name = builder.name;
        this.description = builder.description;
        this.inputSchema = builder.inputSchema;
        this.cacheControl = builder.cacheControl;
    }

    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getInputSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CacheControl getCacheControl() {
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

        String name;

        String description;

        Object inputSchema;

        CacheControl cacheControl;

        public Builder type(String type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder name(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder description(String description) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder inputSchema(Object inputSchema) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder cacheControl(CacheControl cacheControl) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Tool build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
