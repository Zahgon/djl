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

import ai.djl.Application.NLP;
import ai.djl.basicdataset.BasicDatasets;
import ai.djl.basicdataset.tabular.CsvDataset;
import ai.djl.repository.Artifact;
import ai.djl.repository.MRL;
import ai.djl.repository.Repository;
import ai.djl.util.Progress;
import org.apache.commons.csv.CSVFormat;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * The {@link AmazonReview} dataset contains a {@link ai.djl.Application.NLP#SENTIMENT_ANALYSIS} set
 * of reviews and their sentiment ratings.
 */
public class AmazonReview extends CsvDataset {

    private static final String VERSION = "1.0";

    private static final String ARTIFACT_ID = "amazon_reviews";

    private MRL mrl;

    private String datasetName;

    private boolean prepared;

    /**
     * Creates a new instance of {@link AmazonReview} with the given necessary configurations.
     *
     * @param builder a builder with the necessary configurations
     */
    protected AmazonReview(Builder builder) {
        super(builder);
        mrl = builder.getMrl();
        datasetName = builder.datasetName;
    }

    @Override
    public void prepare(Progress progress) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A builder to construct a {@code AmazonReview}.
     */
    public static final class Builder extends CsvBuilder<AmazonReview.Builder> {

        Repository repository;

        String groupId;

        String artifactId;

        String datasetName;

        /**
         * Constructs a new builder.
         */
        Builder() {
            repository = BasicDatasets.REPOSITORY;
            groupId = BasicDatasets.GROUP_ID;
            artifactId = ARTIFACT_ID;
            csvFormat = CSVFormat.TDF.builder().setQuote(null).setHeader().get();
            datasetName = "us_Digital_Software";
        }

        @Override
        public Builder self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optRepository(Repository repository) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optGroupId(String groupId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optArtifactId(String artifactId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optDatasetName(String datasetName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AmazonReview build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        MRL getMrl() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
