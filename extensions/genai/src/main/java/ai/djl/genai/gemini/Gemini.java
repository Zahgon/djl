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

import ai.djl.util.Utils;

/**
 * Utility class to hold the Gemini models url.
 */
public final class Gemini {

    public static final Gemini GEMINI_2_5_PRO = new Gemini("gemini-2.5-pro");

    public static final Gemini GEMINI_2_5_FLASH = new Gemini("gemini-2.5-flash");

    public static final Gemini GEMINI_2_0_FLASH = new Gemini("gemini-2.0-flash");

    public static final Gemini GEMINI_2_0_FLASH_LITE = new Gemini("gemini-2.0-flash-lite");

    private String model;

    Gemini(String model) {
        this.model = model;
    }

    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getChatCompletionsUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getChatCompletionsUrl(String baseUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUrl(boolean stream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUrl(boolean stream, boolean useVertex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUrl(String baseUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUrl(String baseUrl, boolean stream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUrl(boolean stream, String project, String location) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUrl(boolean stream, String project, String location, String apiVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getUrl(boolean stream, boolean chatCompletions, boolean useVertex, String project, String location, String apiVersion, String baseUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
