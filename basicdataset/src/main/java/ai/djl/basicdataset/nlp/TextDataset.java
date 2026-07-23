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
package ai.djl.basicdataset.nlp;

import ai.djl.basicdataset.BasicDatasets;
import ai.djl.basicdataset.utils.TextData;
import ai.djl.basicdataset.utils.TextData.Configuration;
import ai.djl.engine.Engine;
import ai.djl.modality.nlp.DefaultVocabulary;
import ai.djl.modality.nlp.Vocabulary;
import ai.djl.modality.nlp.embedding.EmbeddingException;
import ai.djl.modality.nlp.embedding.TextEmbedding;
import ai.djl.modality.nlp.embedding.TrainableWordEmbedding;
import ai.djl.ndarray.NDManager;
import ai.djl.repository.MRL;
import ai.djl.repository.Repository;
import ai.djl.training.dataset.RandomAccessDataset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * {@code TextDataset} is an abstract dataset that can be used for datasets for natural language
 * processing where either the source or target are text-based data.
 *
 * <p>The {@code TextDataset} fetches the data in the form of {@link String}, processes the data as
 * required, and creates embeddings for the tokens. Embeddings can be either pre-trained or trained
 * on the go. Pre-trained {@link TextEmbedding} must be set in the {@link Builder}. If no embeddings
 * are set, the dataset creates {@link TrainableWordEmbedding} based {@link TrainableWordEmbedding}
 * from the {@link Vocabulary} created within the dataset.
 */
public abstract class TextDataset extends RandomAccessDataset {

    protected TextData sourceTextData;

    protected TextData targetTextData;

    protected NDManager manager;

    protected Usage usage;

    protected MRL mrl;

    protected boolean prepared;

    protected List<Sample> samples;

    /**
     * Creates a new instance of {@link RandomAccessDataset} with the given necessary
     * configurations.
     *
     * @param builder a builder with the necessary configurations
     */
    public TextDataset(Builder<?> builder) {
        super(builder);
        sourceTextData = new TextData(TextData.getDefaultConfiguration().update(builder.sourceConfiguration));
        targetTextData = new TextData(TextData.getDefaultConfiguration().update(builder.targetConfiguration));
        manager = builder.manager;
        manager.setName("textDataset");
        usage = builder.usage;
    }

    public TextEmbedding getTextEmbedding(boolean source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Vocabulary getVocabulary(boolean source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRawText(long index, boolean source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getProcessedText(long index, boolean source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Sample> getSamples() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void preprocess(List<String> newTextData, boolean source) throws EmbeddingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A class stores {@code TextDataset} sample information.
     */
    public static final class Sample {

        private int sentenceLength;

        private long index;

        /**
         * Constructs a new {@code Sample} instance.
         *
         * @param index the index
         * @param sentenceLength the sentence length
         */
        public Sample(int index, int sentenceLength) {
            this.index = index;
            this.sentenceLength = sentenceLength;
        }

        public int getSentenceLength() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Abstract Builder that helps build a {@link TextDataset}.
     */
    public abstract static class Builder<T extends Builder<T>> extends BaseBuilder<T> {

        TextData.Configuration sourceConfiguration = new Configuration();

        TextData.Configuration targetConfiguration = new Configuration();

        NDManager manager = Engine.getInstance().newBaseManager();

        protected Repository repository;

        protected String groupId;

        protected String artifactId;

        protected Usage usage;

        /**
         * Constructs a new builder.
         */
        protected Builder() {
            repository = BasicDatasets.REPOSITORY;
            groupId = BasicDatasets.GROUP_ID;
            usage = Usage.TRAIN;
        }

        public T setSourceConfiguration(Configuration sourceConfiguration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T setTargetConfiguration(Configuration targetConfiguration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optManager(NDManager manager) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optUsage(Usage usage) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optRepository(Repository repository) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optGroupId(String groupId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optArtifactId(String artifactId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
