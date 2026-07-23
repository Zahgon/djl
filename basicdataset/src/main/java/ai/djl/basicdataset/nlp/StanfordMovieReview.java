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
package ai.djl.basicdataset.nlp;

import ai.djl.Application.NLP;
import ai.djl.modality.nlp.embedding.EmbeddingException;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.repository.Artifact;
import ai.djl.repository.MRL;
import ai.djl.training.dataset.Record;
import ai.djl.util.Progress;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * The {@link StanfordMovieReview} dataset contains a {@link
 * ai.djl.Application.NLP#SENTIMENT_ANALYSIS} set of movie reviews and their sentiment ratings.
 *
 * <p>The data is sourced from reviews located on IMDB (see <a
 * href="https://ai.stanford.edu/~amaas/data/sentiment/">here</a> for details).
 */
public class StanfordMovieReview extends TextDataset {

    private static final String VERSION = "1.0";

    private static final String ARTIFACT_ID = "stanford-movie-review";

    private List<Boolean> reviewSentiments;

    private List<Integer> reviewImdbScore;

    /**
     * Creates a new instance of {@link StanfordMovieReview} with the given necessary
     * configurations.
     *
     * @param builder a builder with the necessary configurations
     */
    protected StanfordMovieReview(Builder builder) {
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

    private void prepareDataSentiment(Path path, boolean sentiment, List<String> reviewTexts) throws IOException {
        File dir = path.toFile();
        if (!dir.exists()) {
            throw new IllegalArgumentException("Could not find Stanford Movie Review dataset");
        }
        File[] files = dir.listFiles(File::isFile);
        if (files == null) {
            throw new IllegalArgumentException("Could not find files in Stanford Movie Review dataset");
        }
        for (File reviewFile : files) {
            Path reviewPath = reviewFile.toPath();
            String reviewText = new String(Files.readAllBytes(reviewPath), StandardCharsets.UTF_8);
            String[] splitName = reviewFile.getName().split("\\.")[0].split("_");
            reviewTexts.add(reviewText);
            reviewSentiments.add(sentiment);
            reviewImdbScore.add(Integer.parseInt(splitName[1]));
        }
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
     * A builder for a {@link StanfordMovieReview}.
     */
    public static class Builder extends TextDataset.Builder<Builder> {

        /**
         * Constructs a new builder.
         */
        public Builder() {
            artifactId = ARTIFACT_ID;
        }

        @Override
        protected Builder self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public StanfordMovieReview build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        MRL getMrl() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
