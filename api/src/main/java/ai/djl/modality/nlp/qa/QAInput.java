/*
 * Copyright 2019 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.modality.nlp.qa;

/**
 * The input container for a {@link ai.djl.Application.NLP#QUESTION_ANSWER} model.
 */
public class QAInput {

    private String question;

    private String paragraph;

    private String context;

    /**
     * Creates the BERT QA model.
     *
     * @param question the question for the model
     * @param paragraph the resource document that contains the answer
     */
    public QAInput(String question, String paragraph) {
        this.question = question;
        this.paragraph = paragraph;
    }

    public String getQuestion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getParagraph() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
