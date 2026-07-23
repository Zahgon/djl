/*
 * Copyright 2020 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.basicdataset.utils;

import ai.djl.basicdataset.nlp.TextDataset;
import ai.djl.modality.nlp.DefaultVocabulary;
import ai.djl.modality.nlp.Vocabulary;
import ai.djl.modality.nlp.embedding.EmbeddingException;
import ai.djl.modality.nlp.embedding.TextEmbedding;
import ai.djl.modality.nlp.embedding.TrainableTextEmbedding;
import ai.djl.modality.nlp.embedding.TrainableWordEmbedding;
import ai.djl.modality.nlp.preprocess.LowerCaseConvertor;
import ai.djl.modality.nlp.preprocess.PunctuationSeparator;
import ai.djl.modality.nlp.preprocess.SimpleTokenizer;
import ai.djl.modality.nlp.preprocess.TextProcessor;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDManager;
import ai.djl.nn.AbstractBlock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/**
 * {@link TextData} is a utility for managing textual data within a {@link
 * ai.djl.training.dataset.Dataset}.
 *
 * <p>See {@link TextDataset} for an example.
 */
public class TextData {

    private List<NDArray> textEmbeddingList;

    private List<String> rawText;

    private List<TextProcessor> textProcessors;

    private List<String> reservedTokens;

    private TextEmbedding textEmbedding;

    private Vocabulary vocabulary;

    private String unknownToken;

    private int embeddingSize;

    private int size;

    /**
     * Constructs a new {@link TextData}.
     *
     * @param config the configuration for the {@link TextData}
     */
    public TextData(Configuration config) {
        this.textProcessors = config.textProcessors;
        this.textEmbedding = config.textEmbedding;
        this.vocabulary = config.vocabulary;
        this.embeddingSize = config.embeddingSize;
        this.unknownToken = config.unknownToken;
        this.reservedTokens = config.reservedTokens;
    }

    public static Configuration getDefaultConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void preprocess(NDManager manager, List<String> newTextData) throws EmbeddingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTextProcessors(List<TextProcessor> textProcessors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTextEmbedding(TextEmbedding textEmbedding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TextEmbedding getTextEmbedding() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEmbeddingSize(int embeddingSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Vocabulary getVocabulary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray getEmbedding(NDManager manager, long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRawText(long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getProcessedText(long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The configuration for creating a {@link TextData} value in a {@link
     * ai.djl.training.dataset.Dataset}.
     */
    public static final class Configuration {

        private List<TextProcessor> textProcessors;

        private TextEmbedding textEmbedding;

        private Vocabulary vocabulary;

        private Integer embeddingSize;

        private String unknownToken;

        private List<String> reservedTokens;

        public Configuration setTextProcessors(List<TextProcessor> textProcessors) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Configuration setTextEmbedding(TextEmbedding textEmbedding) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Configuration setVocabulary(Vocabulary vocabulary) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Configuration setEmbeddingSize(int embeddingSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Configuration setUnknownToken(String unknownToken) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Configuration setReservedTokens(List<String> reservedTokens) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Configuration update(Configuration other) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
