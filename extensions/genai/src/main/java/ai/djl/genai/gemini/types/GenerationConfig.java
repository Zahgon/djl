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

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * A data class represents Gemini schema.
 */
@SuppressWarnings("MissingJavadocMethod")
public class GenerationConfig {

    private Boolean audioTimestamp;

    private transient String cachedContent;

    private Integer candidateCount;

    private Float frequencyPenalty;

    private Map<String, String> labels;

    private Integer logprobs;

    private Integer maxOutputTokens;

    private MediaResolution mediaResolution;

    private ModelSelectionConfig modelSelectionConfig;

    private Float presencePenalty;

    private Object responseJsonSchema;

    private Boolean responseLogprobs;

    private String responseMimeType;

    private List<String> responseModalities;

    private Schema responseSchema;

    private transient List<SafetySetting> safetySettings;

    private Integer seed;

    private SpeechConfig speechConfig;

    private List<String> stopSequences;

    private transient Content systemInstruction;

    private Float temperature;

    private ThinkingConfig thinkingConfig;

    private transient ToolConfig toolConfig;

    private transient List<Tool> tools;

    private Float topK;

    private Float topP;

    GenerationConfig(Builder builder) {
        audioTimestamp = builder.audioTimestamp;
        cachedContent = builder.cachedContent;
        candidateCount = builder.candidateCount;
        frequencyPenalty = builder.frequencyPenalty;
        labels = builder.labels;
        logprobs = builder.logprobs;
        maxOutputTokens = builder.maxOutputTokens;
        mediaResolution = builder.mediaResolution;
        modelSelectionConfig = builder.modelSelectionConfig;
        presencePenalty = builder.presencePenalty;
        responseJsonSchema = builder.responseJsonSchema;
        responseLogprobs = builder.responseLogprobs;
        responseMimeType = builder.responseMimeType;
        responseModalities = builder.responseModalities;
        responseSchema = builder.responseSchema;
        safetySettings = builder.safetySettings;
        seed = builder.seed;
        speechConfig = builder.speechConfig;
        stopSequences = builder.stopSequences;
        systemInstruction = builder.systemInstruction;
        temperature = builder.temperature;
        thinkingConfig = builder.thinkingConfig;
        toolConfig = builder.toolConfig;
        tools = builder.tools;
        topK = builder.topK;
        topP = builder.topP;
    }

    public Boolean getAudioTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCachedContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getCandidateCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Float getFrequencyPenalty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getLabels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getLogprobs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMaxOutputTokens() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MediaResolution getMediaResolution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelSelectionConfig getModelSelectionConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Float getPresencePenalty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getResponseJsonSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getResponseLogprobs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getResponseMimeType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getResponseModalities() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Schema getResponseSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<SafetySetting> getSafetySettings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getSeed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SpeechConfig getSpeechConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getStopSequences() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Content getSystemInstruction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Float getTemperature() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ThinkingConfig getThinkingConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ToolConfig getToolConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Tool> getTools() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Float getTopK() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Float getTopP() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code GenerationConfig}.
     */
    public static final class Builder {

        Boolean audioTimestamp;

        String cachedContent;

        Integer candidateCount;

        Float frequencyPenalty;

        Map<String, String> labels;

        Integer logprobs;

        Integer maxOutputTokens;

        MediaResolution mediaResolution;

        ModelSelectionConfig modelSelectionConfig;

        Float presencePenalty;

        Object responseJsonSchema;

        Boolean responseLogprobs;

        String responseMimeType;

        List<String> responseModalities;

        Schema responseSchema;

        List<SafetySetting> safetySettings = new ArrayList<>();

        Integer seed;

        SpeechConfig speechConfig;

        List<String> stopSequences;

        Content systemInstruction;

        Float temperature;

        ThinkingConfig thinkingConfig;

        ToolConfig toolConfig;

        List<Tool> tools = new ArrayList<>();

        Float topK;

        Float topP;

        public Builder audioTimestamp(Boolean audioTimestamp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder cachedContent(String cachedContent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder candidateCount(Integer candidateCount) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder frequencyPenalty(Float frequencyPenalty) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder labels(Map<String, String> labels) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder logprobs(Integer logprobs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder maxOutputTokens(Integer maxOutputTokens) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder mediaResolution(MediaResolution mediaResolution) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder modelSelectionConfig(ModelSelectionConfig modelSelectionConfig) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder modelSelectionConfig(ModelSelectionConfig.Builder modelSelectionConfig) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder presencePenalty(Float presencePenalty) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder responseJsonSchema(Object responseJsonSchema) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder responseLogprobs(Boolean responseLogprobs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder responseMimeType(String responseMimeType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder responseModalities(List<String> responseModalities) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder responseSchema(Schema responseSchema) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder responseSchema(Schema.Builder responseSchema) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder safetySettings(List<SafetySetting> safetySettings) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addSafetySetting(SafetySetting safetySetting) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addSafetySetting(SafetySetting.Builder safetySetting) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder seed(Integer seed) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder speechConfig(SpeechConfig speechConfig) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder speechConfig(SpeechConfig.Builder speechConfig) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder stopSequences(List<String> stopSequences) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder systemInstruction(Content systemInstruction) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder systemInstruction(Content.Builder systemInstruction) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder systemInstruction(String systemInstruction) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder temperature(Float temperature) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder thinkingConfig(ThinkingConfig thinkingConfig) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder thinkingConfig(ThinkingConfig.Builder thinkingConfig) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder toolConfig(ToolConfig toolConfig) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder toolConfig(ToolConfig.Builder toolConfig) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder tools(List<Tool> tools) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addTool(Tool tool) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addTool(Tool.Builder tool) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder topK(Float topK) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder topP(Float topP) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GenerationConfig build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
