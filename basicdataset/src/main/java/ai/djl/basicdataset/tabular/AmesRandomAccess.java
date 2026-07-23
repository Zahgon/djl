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
import ai.djl.repository.Artifact;
import ai.djl.repository.MRL;
import ai.djl.repository.Repository;
import ai.djl.util.JsonUtils;
import ai.djl.util.Progress;
import org.apache.commons.csv.CSVFormat;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Ames house pricing dataset from
 * https://www.kaggle.com/c/house-prices-advanced-regression-techniques/data.
 *
 * <p>80 features
 *
 * <p>Training Set: 1460 Records
 *
 * <p>Test Set: 1459 Records
 *
 * <p>Can enable/disable features Set one hot vector for categorical variables
 *
 * <p>Call {@link Builder#addAllFeatures()} to include all features from the dataset. The label is a
 * numeric column named "saleprice".
 */
public class AmesRandomAccess extends CsvDataset {

    private static final String ARTIFACT_ID = "ames";

    private static final String VERSION = "1.0";

    private Usage usage;

    private MRL mrl;

    private boolean prepared;

    AmesRandomAccess(Builder builder) {
        super(builder);
        usage = builder.usage;
        mrl = builder.getMrl();
    }

    @Override
    public void prepare(Progress progress) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A builder to construct a {@link AmesRandomAccess}.
     */
    public static final class Builder extends CsvBuilder<Builder> {

        Repository repository;

        String groupId;

        String artifactId;

        Usage usage;

        AmesFeatures af;

        /**
         * Constructs a new builder.
         */
        Builder() {
            repository = BasicDatasets.REPOSITORY;
            groupId = BasicDatasets.GROUP_ID;
            artifactId = ARTIFACT_ID;
            usage = Usage.TRAIN;
            csvFormat = CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).setIgnoreHeaderCase(true).setTrim(true).get();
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

        public Builder addFeature(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addFeature(String name, boolean onehotEncode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addAllFeatures() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<String> getAvailableFeatures() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AmesRandomAccess build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void parseFeatures() {
            if (af == null) {
                try (InputStream is = Objects.requireNonNull(AmesRandomAccess.class.getResourceAsStream("ames.json"));
                    Reader reader = new InputStreamReader(is, StandardCharsets.UTF_8)) {
                    af = JsonUtils.GSON.fromJson(reader, AmesFeatures.class);
                } catch (IOException e) {
                    throw new AssertionError("Failed to read ames.json from classpath", e);
                }
            }
        }

        MRL getMrl() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class AmesFeatures {

        List<String> featureArray;

        Set<String> categorical;

        public void setFeatureArray(List<String> featureArray) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setCategorical(Set<String> categorical) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
