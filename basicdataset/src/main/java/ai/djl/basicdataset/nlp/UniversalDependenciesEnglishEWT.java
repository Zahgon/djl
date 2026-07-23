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

import ai.djl.Application.NLP;
import ai.djl.basicdataset.BasicDatasets;
import ai.djl.modality.nlp.embedding.EmbeddingException;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.repository.Artifact;
import ai.djl.repository.MRL;
import ai.djl.training.dataset.Record;
import ai.djl.util.Progress;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * A Gold Standard Universal Dependencies Corpus for English, built over the source material of the
 * English Web Treebank LDC2012T13.
 *
 * @see <a href="https://catalog.ldc.upenn.edu/LDC2012T13">English Web Treebank LDC2012T13</a>
 */
public class UniversalDependenciesEnglishEWT extends TextDataset {

    private static final String VERSION = "2.0";

    private static final String ARTIFACT_ID = "universal-dependencies-en-ewt";

    private List<List<Integer>> universalPosTags;

    /**
     * Creates a new instance of {@code UniversalDependenciesEnglish}.
     *
     * @param builder the builder object to build from
     */
    protected UniversalDependenciesEnglishEWT(Builder builder) {
        super(builder);
        this.usage = builder.usage;
        mrl = builder.getMrl();
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void prepare(Progress progress) throws IOException, EmbeddingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Record get(NDManager manager, long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected long availableSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A builder for a {@link UniversalDependenciesEnglishEWT}.
     */
    public static class Builder extends TextDataset.Builder<Builder> {

        /**
         * Constructs a new builder.
         */
        public Builder() {
            groupId = BasicDatasets.GROUP_ID + ".universal-dependencies";
            artifactId = ARTIFACT_ID;
        }

        @Override
        public Builder self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public UniversalDependenciesEnglishEWT build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        MRL getMrl() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An enum class for Universal POS tags which mark the core part-of-speech categories.
     *
     * @see <a href="https://universaldependencies.org/u/pos/">Universal POS tags</a>
     */
    enum UniversalPosTag {

        ADJ,
        ADV,
        INTJ,
        NOUN,
        PROPN,
        VERB,
        ADP,
        AUX,
        CCONJ,
        DET,
        NUM,
        PART,
        PRON,
        SCONJ,
        PUNCT,
        SYM,
        X
    }
}
