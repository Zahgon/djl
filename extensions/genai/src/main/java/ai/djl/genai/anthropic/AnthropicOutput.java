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
import java.util.List;

/**
 * The Anthropic style output.
 */
public class AnthropicOutput {

    private String id;

    private String type;

    private String role;

    private List<Content> content;

    private String model;

    @SerializedName("stop_reason")
    private String stopReason;

    @SerializedName("stop_sequence")
    private String stopSequence;

    private Usage usage;

    private Container container;

    AnthropicOutput(Builder builder) {
        this.id = builder.id;
        this.type = builder.type;
        this.role = builder.role;
        this.content = builder.content;
        this.model = builder.model;
        this.stopReason = builder.stopReason;
        this.stopSequence = builder.stopSequence;
        this.usage = builder.usage;
        this.container = builder.container;
    }

    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRole() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Content> getContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getStopReason() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getStopSequence() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Usage getUsage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Container getContainer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder for {@code AnthropicOutput}.
     */
    public static final class Builder {

        String id;

        String type;

        String role;

        List<Content> content;

        String model;

        String stopReason;

        String stopSequence;

        Usage usage;

        Container container;

        public Builder id(String id) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder type(String type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder role(String role) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder content(List<Content> content) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder model(String model) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder stopReason(String stopReason) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder stopSequence(String stopSequence) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder usage(Usage usage) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder container(Container container) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public AnthropicOutput build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
