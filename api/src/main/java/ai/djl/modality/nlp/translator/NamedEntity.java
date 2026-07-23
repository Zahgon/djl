/*
 * Copyright 2022 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.modality.nlp.translator;

import ai.djl.util.JsonUtils;

/**
 * A class that represents a {@code NamedEntity} object.
 */
public class NamedEntity {

    private String entity;

    private float score;

    private int index;

    private String word;

    private int start;

    private int end;

    /**
     * Constructs a new instance of {@code NamedEntity}.
     *
     * @param entity the class of the entity
     * @param score the score of the entity
     * @param index the position of the entity in the original sentence
     * @param word the token of the entity
     * @param start the start index of the word in the sentence
     * @param end the end index of the word in the sentence
     */
    public NamedEntity(String entity, float score, int index, String word, int start, int end) {
        this.entity = entity;
        this.score = score;
        this.index = index;
        this.word = word;
        this.start = start;
        this.end = end;
    }

    public String getEntity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public float getScore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getWord() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getStart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getEnd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
