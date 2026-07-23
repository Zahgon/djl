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
package ai.djl.examples.inference.timeseries;

import ai.djl.Application;
import ai.djl.ModelException;
import ai.djl.basicdataset.BasicDatasets;
import ai.djl.basicdataset.tabular.utils.DynamicBuffer;
import ai.djl.basicdataset.tabular.utils.Feature;
import ai.djl.inference.Predictor;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.repository.Artifact;
import ai.djl.repository.MRL;
import ai.djl.repository.Repository;
import ai.djl.repository.zoo.Criteria;
import ai.djl.repository.zoo.ZooModel;
import ai.djl.timeseries.Forecast;
import ai.djl.timeseries.SampleForecast;
import ai.djl.timeseries.TimeSeriesData;
import ai.djl.timeseries.dataset.FieldName;
import ai.djl.timeseries.translator.DeepARTranslatorFactory;
import ai.djl.training.loss.Loss;
import ai.djl.training.util.ProgressBar;
import ai.djl.translate.TranslateException;
import ai.djl.util.Progress;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.URL;
import java.nio.FloatBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class M5ForecastingDeepAR {

    private static final Logger logger = LoggerFactory.getLogger(M5ForecastingDeepAR.class);

    private M5ForecastingDeepAR() {
    }

    public static void main(String[] args) throws IOException, TranslateException, ModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, Float> predict() throws IOException, TranslateException, ModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void saveNDArray(NDArray array) throws IOException {
        Path path = Paths.get("build").resolve(array.getName() + ".npz");
        try (OutputStream os = Files.newOutputStream(path)) {
            new NDList(new NDList(array)).encode(os, NDList.Encoding.NPZ);
        }
    }

    /**
     * M5 Forecasting - Accuracy from <a
     * href="https://www.kaggle.com/competitions/m5-forecasting-accuracy">https://www.kaggle.com/competitions/m5-forecasting-accuracy</a>
     *
     * <p>Each csvRecord contains a target from "d_1" to "d_1941".
     */
    private static final class M5Dataset implements Iterable<NDList>, Iterator<NDList> {

        private NDManager manager;

        private List<Feature> target;

        private List<CSVRecord> csvRecords;

        private long size;

        private long current;

        M5Dataset(Builder builder) {
            manager = builder.manager;
            target = builder.target;
            try {
                prepare(builder);
            } catch (Exception e) {
                throw new AssertionError("Failed to read files.", e);
            }
            size = csvRecords.size();
        }

        private void prepare(Builder builder) throws IOException {
            MRL mrl = builder.getMrl();
            Artifact artifact = mrl.getDefaultArtifact();
            mrl.prepare(artifact, null);
            Path root = mrl.getRepository().getResourceDirectory(artifact);
            Path csvFile = root.resolve("weekly_sales_train_evaluation.csv");
            URL csvUrl = csvFile.toUri().toURL();
            try (Reader reader = new InputStreamReader(new BufferedInputStream(csvUrl.openStream()), StandardCharsets.UTF_8)) {
                CSVParser csvParser = CSVParser.parse(reader, builder.csvFormat);
                csvRecords = csvParser.getRecords();
            }
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NDList next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Builder builder() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private NDList getRowFeatures(NDManager manager, long index, List<Feature> selected) {
            DynamicBuffer bb = new DynamicBuffer();
            for (Feature feature : selected) {
                String name = feature.getName();
                String value = getCell(index, name);
                feature.getFeaturizer().featurize(bb, value);
            }
            FloatBuffer buf = bb.getBuffer();
            return new NDList(manager.create(buf, new Shape(bb.getLength())));
        }

        private String getCell(long rowIndex, String featureName) {
            CSVRecord record = csvRecords.get(Math.toIntExact(rowIndex));
            return record.get(featureName);
        }

        @Override
        public Iterator<NDList> iterator() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static final class Builder {

            NDManager manager;

            List<Feature> target;

            CSVFormat csvFormat;

            Repository repository;

            String groupId;

            String artifactId;

            String version;

            Builder() {
                repository = BasicDatasets.REPOSITORY;
                groupId = BasicDatasets.GROUP_ID;
                artifactId = "m5forecast-unittest";
                version = "1.0";
                csvFormat = CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).setIgnoreHeaderCase(true).setTrim(true).get();
                target = new ArrayList<>();
                for (int i = 1; i <= 277; i++) {
                    target.add(new Feature("w_" + i, true));
                }
            }

            public Builder optRepository(Repository repository) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Builder setManager(NDManager manager) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public M5Dataset build() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            MRL getMrl() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }

    /**
     * An evaluator that calculates performance metrics.
     */
    public static final class M5Evaluator {

        private float[] quantiles;

        Map<String, Float> totalMetrics;

        Map<String, Integer> totalNum;

        public M5Evaluator(float... quantiles) {
            this.quantiles = quantiles;
            totalMetrics = new ConcurrentHashMap<>();
            totalNum = new ConcurrentHashMap<>();
            init();
        }

        public Map<String, Float> getMetricsPerTs(NDArray gtTarget, NDArray pastTarget, Forecast forecast) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void aggregateMetrics(Map<String, Float> metrics) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Map<String, Float> computeTotalMetrics() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void init() {
            List<String> metricNames = new ArrayList<>(Arrays.asList("RMSSE", "MSE", "abs_error", "abs_target_sum", "abs_target_mean", "MAPE", "sMAPE", "ND"));
            for (float quantile : quantiles) {
                metricNames.add(String.format("QuantileLoss[%.2f]", quantile));
                metricNames.add(String.format("Coverage[%.2f]", quantile));
            }
            for (String metricName : metricNames) {
                totalMetrics.put(metricName, 0f);
                totalNum.put(metricName, 0);
            }
        }
    }
}
