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
import java.util.Base64;

/**
 * A data class represents Anthropic schema.
 */
@SuppressWarnings("MissingJavadocMethod")
public class Content {

    private String type;

    private String text;

    private Source source;

    private String signature;

    private String thinking;

    private String id;

    private String name;

    private Object input;

    @SerializedName("tool_use_id")
    private String toolUseId;

    private WebSearchContent content;

    private Integer index;

    Content(Builder builder) {
        this.type = builder.type;
        this.text = builder.text;
        this.source = builder.source;
        this.signature = builder.signature;
        this.thinking = builder.thinking;
        this.id = builder.id;
        this.name = builder.name;
        this.input = builder.input;
        this.toolUseId = builder.toolUseId;
        this.content = builder.content;
        this.index = builder.index;
    }

    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Source getSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSignature() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getThinking() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getToolUseId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public WebSearchContent getContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder text(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder image(String imageUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder image(byte[] image, String mimeType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder for {@code Content}.
     */
    public static final class Builder {

        String type;

        String text;

        Source source;

        String signature;

        String thinking;

        String id;

        String name;

        Object input;

        String toolUseId;

        WebSearchContent content;

        Integer index;

        public Builder type(String type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder text(String text) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder source(Source source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder source(Source.Builder source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder signature(String signature) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder thinking(String thinking) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder id(String id) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder name(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder input(Object input) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder toolUseId(String toolUseId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder content(WebSearchContent content) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder index(Integer index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Content build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
