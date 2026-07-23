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

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * A data class represents Gemini schema.
 */
@SuppressWarnings("MissingJavadocMethod")
public class Schema {

    private List<Schema> anyOf;

    @SerializedName("default")
    private Object defaultName;

    private String description;

    @SerializedName("enum")
    private List<String> enumName;

    private Object example;

    private String format;

    private Schema items;

    private Long maxItems;

    private Long maxLength;

    private Long maxProperties;

    private Double maximum;

    private Long minItems;

    private Long minLength;

    private Long minProperties;

    private Double minimum;

    private Boolean nullable;

    private String pattern;

    private Map<String, Schema> properties;

    private List<String> propertyOrdering;

    private List<String> required;

    private String title;

    private Type type;

    Schema(Builder builder) {
        anyOf = builder.anyOf;
        defaultName = builder.defaultName;
        description = builder.description;
        enumName = builder.enumName;
        example = builder.example;
        format = builder.format;
        items = builder.items;
        maxItems = builder.maxItems;
        maxLength = builder.maxLength;
        maxProperties = builder.maxProperties;
        maximum = builder.maximum;
        minItems = builder.minItems;
        minLength = builder.minLength;
        minProperties = builder.minProperties;
        minimum = builder.minimum;
        nullable = builder.nullable;
        pattern = builder.pattern;
        properties = builder.properties;
        propertyOrdering = builder.propertyOrdering;
        required = builder.required;
        title = builder.title;
        type = builder.type;
    }

    public List<Schema> getAnyOf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getDefaultName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getEnumName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getExample() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Schema getItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getMaxItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getMaxLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getMaxProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Double getMaximum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getMinItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getMinLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getMinProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Double getMinimum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getNullable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPattern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Schema> getProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getPropertyOrdering() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getRequired() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTitle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code Schema}.
     */
    public static final class Builder {

        List<Schema> anyOf = new ArrayList<>();

        Object defaultName;

        String description;

        List<String> enumName;

        Object example;

        String format;

        Schema items;

        Long maxItems;

        Long maxLength;

        Long maxProperties;

        Double maximum;

        Long minItems;

        Long minLength;

        Long minProperties;

        Double minimum;

        Boolean nullable;

        String pattern;

        Map<String, Schema> properties;

        List<String> propertyOrdering;

        List<String> required;

        String title;

        Type type;

        public Builder anyOf(List<Schema> anyOf) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addAnyOf(Schema anyOf) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addAnyOf(Schema.Builder anyOf) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder defaultName(Object defaultName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder description(String description) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder enumName(List<String> enumName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder example(Object example) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder format(String format) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder items(Schema items) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder items(Schema.Builder items) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder maxItems(Long maxItems) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder maxLength(Long maxLength) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder maxProperties(Long maxProperties) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder maximum(Double maximum) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder minItems(Long minItems) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder minLength(Long minLength) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder minProperties(Long minProperties) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder minimum(Double minimum) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder nullable(Boolean nullable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder pattern(String pattern) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder properties(Map<String, Schema> properties) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder propertyOrdering(List<String> propertyOrdering) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder required(List<String> required) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder title(String title) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder type(Type type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Schema build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
