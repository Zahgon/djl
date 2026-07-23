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

import ai.djl.util.Utils;

/**
 * Utility class to hold the Gemini models url.
 */
public final class Anthropic {

    public static final Anthropic OPUS_4_1 = new Anthropic("claude-opus-4-1@20250805");

    public static final Anthropic OPUS_4 = new Anthropic("claude-opus-4@20250514");

    public static final Anthropic SONNET_4 = new Anthropic("claude-sonnet-4@20250514");

    public static final Anthropic SONNET_3_7 = new Anthropic("claude-3-7-sonnet@20250219");

    public static final Anthropic SONNET_3_5 = new Anthropic("claude-3-5-sonnet@20240620");

    public static final Anthropic HAIKU_3_5 = new Anthropic("claude-3-5-haiku@20241022");

    public static final Anthropic HAIKU_3 = new Anthropic("claude-3-haiku@20240307");

    private String model;

    Anthropic(String model) {
        this.model = model;
    }

    public String getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getUrl(String baseUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getUrl(String baseUrl, boolean stream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUrl(boolean stream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getUrl(boolean stream, String project, String location) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getUrl(boolean stream, boolean useVertex, String project, String location, String baseUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
