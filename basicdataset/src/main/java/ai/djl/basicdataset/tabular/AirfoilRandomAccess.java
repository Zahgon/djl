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
package ai.djl.basicdataset.tabular;

import ai.djl.Application.Tabular;
import ai.djl.basicdataset.BasicDatasets;
import ai.djl.basicdataset.tabular.utils.Feature;
import ai.djl.repository.Artifact;
import ai.djl.repository.MRL;
import ai.djl.repository.Repository;
import ai.djl.util.Progress;
import org.apache.commons.csv.CSVFormat;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

/**
 * Airfoil Self-Noise Data Set from <a
 * href="https://archive.ics.uci.edu/ml/datasets/Airfoil+Self-Noise">https://archive.ics.uci.edu/ml/datasets/Airfoil+Self-Noise</a>.
 *
 * <p>1503 instances 6 attributes
 */
public final class AirfoilRandomAccess extends CsvDataset {

    private static final String ARTIFACT_ID = "airfoil";

    private static final String VERSION = "1.0";

    private static final String[] COLUMNS = { "freq", "aoa", "chordlen", "freestreamvel", "ssdt", "ssoundpres" };

    private MRL mrl;

    private Usage usage;

    private boolean prepared;

    /**
     * Creates an instance of {@code RandomAccessDataset} with the arguments in {@link Builder}.
     *
     * @param builder a builder with the required arguments
     */
    AirfoilRandomAccess(Builder builder) {
        super(builder);
        usage = builder.usage;
        mrl = builder.getMrl();
    }

    @Override
    public void prepare(Progress progress) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getColumnNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A builder to construct a {@link AirfoilRandomAccess}.
     */
    public static final class Builder extends CsvBuilder<Builder> {

        Repository repository;

        String groupId;

        String artifactId;

        Usage usage;

        boolean normalize;

        /**
         * Constructs a new builder.
         */
        Builder() {
            repository = BasicDatasets.REPOSITORY;
            groupId = BasicDatasets.GROUP_ID;
            artifactId = ARTIFACT_ID;
            usage = Usage.TRAIN;
            csvFormat = CSVFormat.TDF.builder().setHeader(COLUMNS).setIgnoreHeaderCase(true).setTrim(true).get();
        }

        @Override
        public Builder self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optUsage(Usage usage) {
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

        public Builder optNormalize(boolean normalize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<String> getAvailableFeatures() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addFeature(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AirfoilRandomAccess build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        MRL getMrl() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
