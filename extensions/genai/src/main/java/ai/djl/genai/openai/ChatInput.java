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

import ai.djl.genai.anthropic.AnthropicInput;
import ai.djl.genai.anthropic.Source;
import ai.djl.genai.anthropic.ToolChoice;
import ai.djl.genai.gemini.GeminiInput;
import ai.djl.genai.gemini.types.Blob;
import ai.djl.genai.gemini.types.FunctionDeclaration;
import ai.djl.genai.gemini.types.GenerationConfig;
import ai.djl.genai.gemini.types.Part;
import ai.djl.genai.gemini.types.Schema;
import ai.djl.genai.gemini.types.ThinkingConfig;
import ai.djl.util.JsonSerializable;
import ai.djl.util.JsonUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * The chat completion style input.
 */
@SuppressWarnings("serial")
public class ChatInput implements JsonSerializable {

    private static final long serialVersionUID = 1L;

    private static final Logger logger = LoggerFactory.getLogger(ChatInput.class);

    private static final Pattern URL_PATTERN = Pattern.compile("data:([\\w/]+);base64,(.+)");

    static final Gson GSON = new Gson();

    private transient Type inputType;

    private String model;

    private List<Message> messages;

    @SerializedName("frequency_penalty")
    private Float frequencyPenalty;

    @SerializedName("logit_bias")
    Map<String, Double> logitBias;

    private Boolean logprobs;

    @SerializedName("topLogprobs")
    private Integer topLogprobs;

    @SerializedName("max_completion_tokens")
    private Integer maxCompletionTokens;

    private Integer n;

    @SerializedName("presence_penalty")
    private Float presencePenalty;

    @SerializedName("reasoning_effort")
    private String reasoningEffort;

    private Integer seed;

    private List<String> stop;

    private Boolean stream;

    private Float temperature;

    @SerializedName("top_p")
    private Float topP;

    private String user;

    @SerializedName("ignore_eos")
    private Boolean ignoreEos;

    private List<Tool> tools;

    @SerializedName("tool_choice")
    private Object toolChoice;

    @SerializedName("extra_body")
    private Object extraBody;

    ChatInput(Builder builder) {
        inputType = builder.inputType;
        model = builder.model;
        messages = builder.messages;
        frequencyPenalty = builder.frequencyPenalty;
        logitBias = builder.logitBias;
        logprobs = builder.logprobs;
        topLogprobs = builder.topLogprobs;
        maxCompletionTokens = builder.maxCompletionTokens;
        n = builder.n;
        presencePenalty = builder.presencePenalty;
        reasoningEffort = builder.reasoningEffort;
        seed = builder.seed;
        stop = builder.stop;
        stream = builder.stream;
        temperature = builder.temperature;
        topP = builder.topP;
        user = builder.user;
        ignoreEos = builder.ignoreEos;
        tools = builder.tools;
        toolChoice = builder.toolChoice;
        extraBody = builder.extraBody;
    }

    @Override
    public JsonElement serialize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    private GeminiInput toGemini() {
        GeminiInput.Builder builder = GeminiInput.builder();
        GenerationConfig.Builder config = GenerationConfig.builder();
        for (Message message : messages) {
            String role = message.getRole();
            Object obj = message.getContent();
            ai.djl.genai.gemini.types.Content.Builder cb = ai.djl.genai.gemini.types.Content.builder();
            if (obj instanceof String) {
                cb.addPart(Part.text((String) obj));
            } else {
                for (Content content : (List<Content>) obj) {
                    String type = content.getType();
                    if ("image_url".equals(type)) {
                        Content.ImageContent ic = content.getImageUrl();
                        String url = ic.getUrl();
                        Matcher m = URL_PATTERN.matcher(url);
                        if (m.matches()) {
                            Blob blob = Blob.builder().data(m.group(2)).mimeType(m.group(1)).build();
                            cb.addPart(Part.builder().inlineData(blob));
                        } else {
                            Blob blob = Blob.builder().data(url).build();
                            cb.addPart(Part.builder().inlineData(blob));
                        }
                    } else if ("file".equals(type)) {
                        Content.FileContent fc = content.getFile();
                        cb.addPart(Part.fileData(fc.getFileData(), null));
                    } else if ("text".equals(type)) {
                        cb.addPart(Part.text(content.getText()));
                    } else {
                        throw new IllegalArgumentException("Unsupported type: " + type);
                    }
                }
            }
            if ("system".equals(role)) {
                config.systemInstruction(cb.build().getParts().get(0).getText());
            } else {
                builder.addContent(cb.role(role));
            }
        }
        if (tools != null && !tools.isEmpty()) {
            for (Tool tool : tools) {
                if (!"function".equals(tool.getType())) {
                    logger.warn("Unsupported tool type: {}", tool.getType());
                    continue;
                }
                Function function = tool.getFunction();
                Object param = function.getParameters();
                Map<String, Object> parameters = (Map<String, Object>) param;
                Map<String, Map<String, String>> properties = (Map<String, Map<String, String>>) parameters.get("properties");
                List<String> required = (List<String>) parameters.get("required");
                String returnType = ((String) parameters.get("type")).toUpperCase(Locale.ROOT);
                // NOPMD
                Map<String, Schema> prop = new LinkedHashMap<>();
                for (Map.Entry<String, Map<String, String>> entry : properties.entrySet()) {
                    String t = entry.getValue().get("type").toUpperCase(Locale.ROOT);
                    Schema schema = Schema.builder().type(ai.djl.genai.gemini.types.Type.valueOf(t)).build();
                    prop.put(entry.getKey(), schema);
                }
                Schema sc = Schema.builder().type(ai.djl.genai.gemini.types.Type.valueOf(returnType)).required(required).properties(prop).build();
                FunctionDeclaration fd = FunctionDeclaration.builder().name(function.getName()).description(function.getDescription()).parameters(sc).build();
                ai.djl.genai.gemini.types.Tool t = ai.djl.genai.gemini.types.Tool.builder().addFunctionDeclaration(fd).build();
                config.addTool(t);
            }
        }
        config.responseLogprobs(logprobs);
        config.logprobs(topLogprobs);
        config.frequencyPenalty(frequencyPenalty);
        config.presencePenalty(presencePenalty);
        config.maxOutputTokens(maxCompletionTokens);
        config.seed(seed);
        config.stopSequences(stop);
        config.candidateCount(n);
        config.topP(topP);
        config.temperature(temperature);
        if ("high".equalsIgnoreCase(reasoningEffort)) {
            config.thinkingConfig(ThinkingConfig.builder().includeThoughts(true));
        } else if ("medium".equalsIgnoreCase(reasoningEffort)) {
            config.thinkingConfig(ThinkingConfig.builder().includeThoughts(true).thinkingBudget(512));
        }
        builder.generationConfig(config.build());
        return builder.build();
    }

    @SuppressWarnings("unchecked")
    private AnthropicInput toAnthropic() {
        AnthropicInput.Builder builder = AnthropicInput.builder();
        builder.model(model).stream(stream).stopSequences(stop).temperature(temperature).topP(topP);
        if (maxCompletionTokens != null) {
            builder.maxTokens(maxCompletionTokens);
        }
        for (Message message : messages) {
            String role = message.getRole();
            if ("system".equals(role)) {
                builder.systemInstructions((String) message.getContent());
                continue;
            }
            ai.djl.genai.anthropic.Message.Builder mb = ai.djl.genai.anthropic.Message.builder();
            mb.role(role);
            Object obj = message.getContent();
            if (obj instanceof String) {
                mb.text((String) obj);
            } else {
                for (Content content : (List<Content>) obj) {
                    String type = content.getType();
                    if ("image_url".equals(type)) {
                        Content.ImageContent ic = content.getImageUrl();
                        String url = ic.getUrl();
                        Matcher m = URL_PATTERN.matcher(url);
                        if (m.matches()) {
                            String mimeType = m.group(1);
                            String data = m.group(2);
                            ai.djl.genai.anthropic.Content.Builder cb = ai.djl.genai.anthropic.Content.builder();
                            cb.type("image").source(Source.builder().type("base64").mediaType(mimeType).data(data));
                            mb.addContent(cb);
                        } else {
                            mb.addContent(ai.djl.genai.anthropic.Content.image(url));
                        }
                    } else if ("text".equals(type)) {
                        mb.addContent(ai.djl.genai.anthropic.Content.text(content.getText()));
                    } else {
                        throw new IllegalArgumentException("Unsupported type: " + type);
                    }
                }
            }
            builder.addMessage(mb);
        }
        if (tools != null && !tools.isEmpty()) {
            for (Tool tool : tools) {
                if (!"function".equals(tool.getType())) {
                    logger.warn("Unsupported tool type: {}", tool.getType());
                    continue;
                }
                Function function = tool.getFunction();
                Object param = function.getParameters();
                ai.djl.genai.anthropic.Tool t = ai.djl.genai.anthropic.Tool.builder().name(function.getName()).description(function.getDescription()).inputSchema(param).build();
                builder.addTool(t);
            }
        }
        if ("auto".equals(toolChoice)) {
            builder.toolChoice(ToolChoice.builder().type("auto").build());
        }
        if (inputType == Type.ANTHROPIC_VERTEX) {
            builder.anthropicVersion("vertex-2023-10-16");
        } else if (inputType == Type.ANTHROPIC) {
            builder.anthropicVersion("2023-10-16");
        }
        return builder.build();
    }

    public String getModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Message> getMessages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Float getFrequencyPenalty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Double> getLogitBias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getLogprobs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getTopLogprobs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMaxCompletionTokens() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getN() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Float getPresencePenalty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getReasoningEffort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getSeed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getStop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Float getTemperature() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Float getTopP() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getIgnoreEos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Tool> getTools() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getToolChoice() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getExtraBody() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder model(String model) {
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

    public static Builder file(String id, byte[] data, String fileName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder for {@code ChatInput}.
     */
    public static final class Builder {

        Type inputType = Type.CHAT_COMPLETION;

        String model;

        List<Message> messages = new ArrayList<>();

        Float frequencyPenalty;

        Map<String, Double> logitBias;

        Boolean logprobs;

        Integer topLogprobs;

        Integer maxCompletionTokens;

        Integer n;

        Float presencePenalty;

        String reasoningEffort;

        Integer seed;

        List<String> stop;

        Boolean stream;

        Float temperature;

        Float topP;

        String user;

        Boolean ignoreEos;

        List<Tool> tools;

        Object toolChoice;

        Object extraBody;

        public Builder inputType(Type inputType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder model(String model) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder messages(List<Message> messages) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addMessage(Message message) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addMessage(Message.Builder message) {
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

        public Builder frequencyPenalty(Float frequencyPenalty) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder logitBias(Map<String, Double> logitBias) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder logprobs(Boolean logprobs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder topLogprobs(Integer topLogprobs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder maxCompletionTokens(Integer maxCompletionTokens) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder n(Integer n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder presencePenalty(Float presencePenalty) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder reasoningEffort(String reasoningEffort) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder seed(Integer seed) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder stop(List<String> stop) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder stream(Boolean stream) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder temperature(Float temperature) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder topP(Float topP) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder user(String user) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder ignoreEos(Boolean ignoreEos) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder tools(List<Tool> tools) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder tools(Tool... tools) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder toolChoice(String toolChoice) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder toolChoice(Tool toolChoice) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder extraBody(Object extraBody) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ChatInput build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * The target model server input schema type.
     */
    public enum Type {

        CHAT_COMPLETION, GEMINI, ANTHROPIC, ANTHROPIC_VERTEX
    }
}
