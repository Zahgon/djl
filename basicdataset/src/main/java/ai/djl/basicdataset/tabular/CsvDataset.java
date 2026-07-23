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
package ai.djl.basicdataset.tabular;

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
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;
import java.util.zip.GZIPInputStream;

/**
 * {@code CsvDataset} represents the dataset that stored in a .csv file.
 */
public class CsvDataset extends TabularDataset {

    protected URL csvUrl;

    protected CSVFormat csvFormat;

    protected List<CSVRecord> csvRecords;

    protected CsvDataset(CsvBuilder<?> builder) {
        super(builder);
        csvUrl = builder.csvUrl;
        csvFormat = builder.csvFormat;
    }

    @Override
    public String getCell(long rowIndex, String featureName) {
        throw new UnsupportedOperationException("STUB: not implemented");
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

    public static CsvBuilder<?> builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getColumnNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Used to build a {@link CsvDataset}.
     */
    public static class CsvBuilder<T extends CsvBuilder<T>> extends TabularDataset.BaseBuilder<T> {

        protected URL csvUrl;

        protected CSVFormat csvFormat;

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

        public CsvDataset build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
