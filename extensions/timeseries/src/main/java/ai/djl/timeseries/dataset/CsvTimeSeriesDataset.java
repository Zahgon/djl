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

import ai.djl.basicdataset.tabular.utils.DynamicBuffer;
import ai.djl.basicdataset.tabular.utils.Feature;
import ai.djl.basicdataset.tabular.utils.PreparedFeaturizer;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.Shape;
import ai.djl.timeseries.TimeSeriesData;
import ai.djl.util.Pair;
import ai.djl.util.PairList;
import ai.djl.util.Progress;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.FloatBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.GZIPInputStream;

/**
 * {@code CsvTimeSeriesDataset} represents the dataset that store in a .csv file.
 */
public class CsvTimeSeriesDataset extends TimeSeriesDataset {

    protected PairList<FieldName, List<Feature>> fieldFeatures;

    protected Feature startTimeFeature;

    protected URL csvUrl;

    protected CSVFormat csvFormat;

    protected List<CSVRecord> csvRecords;

    protected CsvTimeSeriesDataset(CsvBuilder<?> builder) {
        super(builder);
        fieldFeatures = builder.fieldFeatures;
        startTimeFeature = builder.startTimeFeatures;
        csvUrl = builder.csvUrl;
        csvFormat = builder.csvFormat;
    }

    @Override
    protected long availableSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void prepare(Progress progress) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private InputStream getCsvStream() throws IOException {
        if (csvUrl.getFile().endsWith(".gz")) {
            return new GZIPInputStream(csvUrl.openStream());
        }
        return new BufferedInputStream(csvUrl.openStream());
    }

    @Override
    public TimeSeriesData getTimeSeriesData(NDManager manager, long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void prepareFeaturizers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LocalDateTime getStartTime(long rowIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDList getRowFeatures(NDManager manager, long index, List<Feature> selected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getCell(long rowIndex, String featureName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Used to build a {@code CsvTimeSeriesDataset}.
     */
    public static class CsvBuilder<T extends CsvBuilder<T>> extends TimeSeriesBuilder<T> {

        protected PairList<FieldName, List<Feature>> fieldFeatures;

        protected Feature startTimeFeatures;

        protected URL csvUrl;

        protected CSVFormat csvFormat;

        protected CsvBuilder() {
            fieldFeatures = new PairList<>(DATASET_FIELD_NAMES.length);
            for (FieldName fieldName : DATASET_FIELD_NAMES) {
                fieldFeatures.add(fieldName, new ArrayList<>());
            }
        }

        @Override
        @SuppressWarnings("unchecked")
        protected T self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optCsvFile(Path csvFile) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optCsvUrl(String csvUrl) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T setCsvFormat(CSVFormat csvFormat) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T addFieldFeature(FieldName fieldName, Feature feature) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected void validate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CsvTimeSeriesDataset build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
