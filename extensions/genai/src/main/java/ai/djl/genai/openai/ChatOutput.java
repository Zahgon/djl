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

import ai.djl.genai.anthropic.AnthropicOutput;
import ai.djl.genai.gemini.GeminiOutput;
import ai.djl.genai.gemini.types.Blob;
import ai.djl.genai.gemini.types.Candidate;
import ai.djl.genai.gemini.types.FileData;
import ai.djl.genai.gemini.types.FinishReason;
import ai.djl.genai.gemini.types.FunctionCall;
import ai.djl.genai.gemini.types.LogprobsResult;
import ai.djl.genai.gemini.types.LogprobsResultCandidate;
import ai.djl.genai.gemini.types.LogprobsResultTopCandidates;
import ai.djl.genai.gemini.types.Part;
import ai.djl.genai.gemini.types.UsageMetadata;
import ai.djl.util.JsonUtils;
import com.google.gson.JsonObject;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The chat completion style output.
 */
public class ChatOutput {

    private String id;

    private String object;

    private Long created;

    private List<Choice> choices;

    private String model;

    private Usage usage;

    ChatOutput() {
    }

    ChatOutput(String id, String object, Long created, List<Choice> choices, String model, Usage usage) {
        this.id = id;
        this.object = object;
        this.created = created;
        this.choices = choices;
        this.model = model;
        this.usage = usage;
    }

    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getCreated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Choice> getChoices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Usage getUsage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public String getTextOutput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ToolCall getToolCall() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ToolCall> getToolCalls() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Logprob> getLogprobs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ChatOutput fromJson(String json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ChatOutput fromGemini(GeminiOutput gemini) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ChatOutput fromAnthropic(AnthropicOutput ant) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
