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
package ai.djl.genai.gemini;

import ai.djl.genai.gemini.types.Blob;
import ai.djl.genai.gemini.types.Content;
import ai.djl.genai.gemini.types.FileData;
import ai.djl.genai.gemini.types.GenerationConfig;
import ai.djl.genai.gemini.types.Part;
import ai.djl.genai.gemini.types.SafetySetting;
import ai.djl.genai.gemini.types.Tool;
import ai.djl.genai.gemini.types.ToolConfig;
import java.util.ArrayList;
import java.util.List;

/**
 * A class presents the Gemini input.
 */
public class GeminiInput {

    private List<Content> contents;

    private GenerationConfig generationConfig;

    private Content systemInstruction;

    private List<SafetySetting> safetySettings;

    private List<Tool> tools;

    private ToolConfig toolConfig;

    private String cachedContent;

    GeminiInput(Builder builder) {
        this.contents = builder.contents;
        this.generationConfig = builder.generationConfig;
        this.systemInstruction = builder.systemInstruction;
        this.safetySettings = builder.safetySettings;
        this.tools = builder.tools;
        this.toolConfig = builder.toolConfig;
        this.cachedContent = builder.cachedContent;
    }

    public List<Content> getContents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GenerationConfig getGenerationConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Content getSystemInstruction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<SafetySetting> getSafetySettings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Tool> getTools() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ToolConfig getToolConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCachedContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder text(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder text(String text, GenerationConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder fileUri(String text, String mimeType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder bytes(byte[] bytes, String mimeType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder for {@code GeminiInput}.
     */
    public static final class Builder {

        List<Content> contents = new ArrayList<>();

        GenerationConfig generationConfig;

        Content systemInstruction;

        List<SafetySetting> safetySettings;

        List<Tool> tools;

        ToolConfig toolConfig;

        String cachedContent;

        public Builder contents(List<Content> contents) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addContent(Content content) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addContent(Content.Builder content) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addText(String text) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addText(String text, String role) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addUri(String fileUri, String mimeType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addBytes(byte[] bytes, String mimeType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder generationConfig(GenerationConfig generationConfig) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GeminiInput build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
