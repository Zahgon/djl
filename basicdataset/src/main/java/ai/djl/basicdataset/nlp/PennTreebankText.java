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
package ai.djl.basicdataset.nlp;

import ai.djl.Application;
import ai.djl.basicdataset.BasicDatasets;
import ai.djl.modality.nlp.embedding.EmbeddingException;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.repository.Artifact;
import ai.djl.repository.MRL;
import ai.djl.training.dataset.Dataset;
import ai.djl.training.dataset.Record;
import ai.djl.util.Progress;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * The Penn Treebank (PTB) project selected 2,499 stories from a three year Wall Street Journal
 * (WSJ) collection of 98,732 stories for syntactic annotation (see <a
 * href="https://catalog.ldc.upenn.edu/docs/LDC95T7/cl93.html">here</a> for details).
 */
public class PennTreebankText extends TextDataset {

    private static final String VERSION = "1.0";

    private static final String ARTIFACT_ID = "penntreebank-unlabeled-processed";

    /**
     * Creates a new instance of {@link PennTreebankText} with the given necessary configurations.
     *
     * @param builder a builder with the necessary configurations
     */
    PennTreebankText(Builder builder) {
        super(builder);
        this.usage = builder.usage;
        mrl = builder.getMrl();
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Record get(NDManager manager, long index) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected long availableSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void prepare(Progress progress) throws IOException, EmbeddingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A builder to construct a {@link PennTreebankText} .
     */
    public static class Builder extends TextDataset.Builder<Builder> {

        /**
         * Constructs a new builder.
         */
        public Builder() {
            repository = BasicDatasets.REPOSITORY;
            groupId = BasicDatasets.GROUP_ID;
            artifactId = ARTIFACT_ID;
            usage = Dataset.Usage.TRAIN;
        }

        public PennTreebankText build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        MRL getMrl() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Builder self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
