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
import ai.djl.modality.nlp.embedding.EmbeddingException;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.repository.Artifact;
import ai.djl.repository.MRL;
import ai.djl.training.dataset.Record;
import ai.djl.util.Progress;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * GoEmotions is a corpus of 58k carefully curated comments extracted from Reddit, with human
 * annotations to 27 emotion categories or Neutral. This version of data is filtered based on
 * rater-agreement on top of the raw data, and contains a train/test/validation split. The emotion
 * categories are: admiration, amusement, anger, annoyance, approval, caring, confusion, curiosity,
 * desire, disappointment, disapproval, disgust, embarrassment, excitement, fear, gratitude, grief,
 * joy, love, nervousness, optimism, pride, realization, relief, remorse, sadness, surprise.
 */
public class GoEmotions extends TextDataset {

    private static final String ARTIFACT_ID = "goemotions";

    private static final String VERSION = "1.0";

    List<int[]> targetData = new ArrayList<>();

    enum HeaderEnum {

        text, emotion_id, comment_id
    }

    /**
     * Creates a new instance of {@link GoEmotions}.
     *
     * @param builder the builder object to build from
     */
    GoEmotions(Builder builder) {
        super(builder);
        this.usage = builder.usage;
        mrl = builder.getMrl();
    }

    @Override
    public void prepare(Progress progress) throws IOException, EmbeddingException {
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

    public static GoEmotions.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A builder to construct a {@link GoEmotions}.
     */
    public static final class Builder extends TextDataset.Builder<GoEmotions.Builder> {

        /**
         * Constructs a new builder.
         */
        public Builder() {
            artifactId = ARTIFACT_ID;
        }

        @Override
        public GoEmotions.Builder self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GoEmotions build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        MRL getMrl() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
