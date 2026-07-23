/*
 * Copyright 2024 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.modality.nlp;

import ai.djl.modality.Input;
import ai.djl.translate.TranslateException;
import ai.djl.util.JsonUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.util.List;

/**
 * The input container for NLP text prompt.
 */
public final class TextPrompt {

    private String text;

    private List<String> batch;

    private TextPrompt(String text) {
        this.text = text;
    }

    private TextPrompt(List<String> batch) {
        this.batch = batch;
    }

    public boolean isBatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getBatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TextPrompt parseInput(Input input) throws TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
