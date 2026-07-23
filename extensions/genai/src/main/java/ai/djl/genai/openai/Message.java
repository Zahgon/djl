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

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * A data class represents chat completion schema.
 */
@SuppressWarnings({ "MissingJavadocMethod", "serial" })
public class Message implements Serializable {

    private static final long serialVersionUID = 1L;

    private String role;

    private Object content;

    private String name;

    @SerializedName("tool_calls")
    private List<ToolCall> toolCalls;

    @SerializedName("tool_call_id")
    private String toolCallId;

    Message(Builder builder) {
        role = builder.role;
        if (!builder.contents.isEmpty()) {
            content = builder.contents;
        } else {
            content = builder.text;
        }
        name = builder.name;
        toolCalls = builder.toolCalls;
        toolCallId = builder.toolCallId;
    }

    public String getRole() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ToolCall> getToolCalls() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getToolCallId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder text(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder text(String text, String role) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder image(String imageUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder image(byte[] image, String mimeType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder image(byte[] image, String mimeType, String role) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder image(String imageUrl, String role) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder file(String id, byte[] data, String fileName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder file(String id, byte[] data, String fileName, String role) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder for {@code Message}.
     */
    public static final class Builder {

        String role;

        String text;

        List<Content> contents = new ArrayList<>();

        String name;

        List<ToolCall> toolCalls;

        String toolCallId;

        public Builder role(String role) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder text(String text) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder name(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder toolCalls(List<ToolCall> toolCalls) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder toolCalls(ToolCall... toolCalls) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder toolCallId(String toolCallId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addText(String text) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addImage(String imageUrl) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addImage(byte[] image, String mimeType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addFile(String id, byte[] data, String fileName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addContent(Content content) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Message build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
