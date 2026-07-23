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
package ai.djl.timeseries.dataset;

import ai.djl.Application;
import ai.djl.basicdataset.BasicDatasets;
import ai.djl.basicdataset.tabular.utils.Feature;
import ai.djl.basicdataset.tabular.utils.Featurizers;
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
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * M5 Forecasting - Accuracy from <a
 * href="https://www.kaggle.com/competitions/m5-forecasting-accuracy">https://www.kaggle.com/competitions/m5-forecasting-accuracy</a>
 *
 * <p>To improve the model performance, we coarse grain the target of the dataset by summing the
 * sale amount every seven days. And set the column names of sum as 'w_i'. This can reduce
 * occurrence of invalid values 0 and reduce the noise learned by model.
 */
public class M5Forecast extends CsvTimeSeriesDataset {

    private static final String ARTIFACT_ID = "m5forecast";

    private static final String VERSION = "1.0";

    private Usage usage;

    private MRL mrl;

    private boolean prepared;

    private List<Integer> cardinality;

    /**
     * Creates a new instance of {@link M5Forecast} with the given necessary configurations.
     *
     * @param builder a builder with the necessary configurations
     */
    protected M5Forecast(Builder builder) {
        super(builder);
        usage = builder.usage;
        mrl = builder.getMrl();
        cardinality = builder.cardinality;
    }

    @Override
    public void prepare(Progress progress) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Integer> getCardinality() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getUsagePath(Usage usage) {
        // We coarse graining the data by summing the sale amount every 7 days and rename the .csv
        // file as 'weekly_***'
        switch(usage) {
            case TRAIN:
                return "weekly_sales_train_validation.csv";
            case TEST:
                return "weekly_sales_train_evaluation.csv";
            case VALIDATION:
            default:
                throw new UnsupportedOperationException("Data not available.");
        }
    }

    /**
     * Used to build a {@code M5Forecast}.
     */
    public static class Builder extends CsvBuilder<Builder> {

        Repository repository;

        String groupId;

        String artifactId;

        Usage usage;

        M5Features mf;

        List<Integer> cardinality;

        Builder() {
            repository = BasicDatasets.REPOSITORY;
            groupId = BasicDatasets.GROUP_ID;
            artifactId = ARTIFACT_ID;
            usage = Usage.TRAIN;
            csvFormat = CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).setIgnoreHeaderCase(true).setTrim(true).get();
            cardinality = new ArrayList<>();
        }

        MRL getMrl() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Builder self() {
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

        public Builder optUsage(Usage usage) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addFeature(String name, FieldName fieldName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addFeature(String name, FieldName fieldName, boolean onehotEncode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<String> getAvailableFeatures() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public M5Forecast build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void parseFeatures() {
            if (mf == null) {
                try (InputStream is = M5Forecast.class.getResourceAsStream("m5forecast_parser.json");
                    Reader reader = new InputStreamReader(is, StandardCharsets.UTF_8)) {
                    mf = JsonUtils.GSON.fromJson(reader, M5Features.class);
                } catch (IOException e) {
                    throw new AssertionError("Failed to read m5forecast_parser.json from classpath", e);
                }
            }
        }
    }

    private static final class M5Features {

        List<String> featureArray;

        Set<String> categorical;

        // categorical = String in featureArray its value indicate a String in featureToMap
        Map<String, Map<String, Integer>> featureToMap;

        public void setFeatureArray(List<String> featureArray) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setCategorical(Set<String> categorical) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setFeatureToMap(Map<String, Map<String, Integer>> featureToMap) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
