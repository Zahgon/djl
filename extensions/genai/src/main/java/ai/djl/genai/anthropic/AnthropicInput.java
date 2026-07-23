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
import java.util.ArrayList;
import java.util.List;

/**
 * The Anthropic style input.
 */
public class AnthropicInput {

    @SerializedName("anthropic_version")
    private String anthropicVersion;

    private String model;

    @SerializedName("max_tokens")
    private Integer maxTokens;

    private List<Message> messages;

    private String container;

    @SerializedName("mcp_servers")
    private List<McpServer> mcpServers;

    private Metadata metadata;

    @SerializedName("service_tier")
    private String serviceTier;

    @SerializedName("stop_sequences")
    private List<String> stopSequences;

    private Boolean stream;

    @SerializedName("system")
    private String systemInstructions;

    private Float temperature;

    private Thinking thinking;

    @SerializedName("tool_choice")
    private ToolChoice toolChoice;

    private List<Tool> tools;

    @SerializedName("top_k")
    private Integer topK;

    @SerializedName("top_p")
    private Float topP;

    AnthropicInput(Builder builder) {
        this.anthropicVersion = builder.anthropicVersion;
        this.model = builder.model;
        this.maxTokens = builder.maxTokens;
        this.messages = builder.messages;
        this.container = builder.container;
        this.mcpServers = builder.mcpServers;
        this.metadata = builder.metadata;
        this.serviceTier = builder.serviceTier;
        this.stopSequences = builder.stopSequences;
        this.stream = builder.stream;
        this.systemInstructions = builder.systemInstructions;
        this.temperature = builder.temperature;
        this.thinking = builder.thinking;
        this.toolChoice = builder.toolChoice;
        this.tools = builder.tools;
        this.topK = builder.topK;
        this.topP = builder.topP;
    }

    public String getAnthropicVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMaxTokens() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Message> getMessages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getContainer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<McpServer> getMcpServers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Metadata getMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getServiceTier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getStopSequences() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSystemInstructions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Float getTemperature() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Thinking getThinking() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ToolChoice getToolChoice() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Tool> getTools() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getTopK() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Float getTopP() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder for {@code AnthropicInput}.
     */
    public static final class Builder {

        String anthropicVersion;

        String model;

        Integer maxTokens = 512;

        List<Message> messages = new ArrayList<>();

        String container;

        List<McpServer> mcpServers;

        Metadata metadata;

        String serviceTier;

        List<String> stopSequences;

        Boolean stream;

        String systemInstructions;

        Float temperature;

        Thinking thinking;

        ToolChoice toolChoice;

        List<Tool> tools;

        Integer topK;

        Float topP;

        public Builder anthropicVersion(String anthropicVersion) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder model(String model) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder maxTokens(Integer maxTokens) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder messages(List<Message> messages) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addMessage(Message.Builder message) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addMessage(Message message) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder container(String container) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder mcpServers(List<McpServer> mcpServers) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder metadata(Metadata metadata) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder serviceTier(String serviceTier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder stopSequences(List<String> stopSequences) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder stream(Boolean stream) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder systemInstructions(String systemInstructions) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder temperature(Float temperature) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder thinking(Thinking thinking) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder toolChoice(ToolChoice toolChoice) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder tools(List<Tool> tools) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addTool(Tool tool) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder topK(Integer topK) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder topP(Float topP) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public AnthropicInput build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
