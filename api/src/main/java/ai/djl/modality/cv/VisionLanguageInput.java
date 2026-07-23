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
package ai.djl.modality.cv;

import ai.djl.modality.Input;
import ai.djl.translate.TranslateException;
import ai.djl.util.JsonUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.annotations.SerializedName;
import java.io.IOException;

/**
 * The input container for a vision language model.
 */
public class VisionLanguageInput {

    private Image image;

    private String text;

    @SerializedName("candidate_labels")
    private String[] candidates;

    @SerializedName("hypothesis_template")
    private String hypothesisTemplate;

    /**
     * Constructs a new {@code ImageTextInput} instance.
     *
     * @param image the image input
     * @param text the prompt
     */
    public VisionLanguageInput(Image image, String text) {
        this(image, text, null, null);
    }

    /**
     * Constructs a new {@code ImageTextInput} instance.
     *
     * @param image the image input
     * @param candidates the candidate labels
     */
    public VisionLanguageInput(Image image, String[] candidates) {
        this(image, null, candidates, null);
    }

    /**
     * Constructs a new {@code ImageTextInput} instance.
     *
     * @param image the image input
     * @param text the prompt
     * @param candidates the candidate labels
     * @param hypothesisTemplate the hypothesis template
     */
    public VisionLanguageInput(Image image, String text, String[] candidates, String hypothesisTemplate) {
        this.image = image;
        this.text = text;
        this.candidates = candidates;
        this.hypothesisTemplate = hypothesisTemplate;
    }

    public static VisionLanguageInput parseInput(Input input) throws TranslateException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Image getImage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setImage(Image image) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setText(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String[] getCandidates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCandidates(String[] candidates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getHypothesisTemplate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHypothesisTemplate(String hypothesisTemplate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
