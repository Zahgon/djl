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
package ai.djl.tablesaw;

import ai.djl.basicdataset.tabular.TabularDataset;
import ai.djl.util.Progress;
import tech.tablesaw.api.Row;
import tech.tablesaw.api.Table;
import tech.tablesaw.io.ReadOptions;
import java.util.Collections;
import java.util.List;

/**
 * {@code TablesawDataset} represents the dataset that stored in a .csv file.
 */
public class TablesawDataset extends TabularDataset {

    protected ReadOptions readOptions;

    protected Table table;

    protected TablesawDataset(TablesawBuilder<?> builder) {
        super(builder);
        readOptions = builder.readOptions;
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
    public void prepare(Progress progress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TablesawBuilder<?> builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getColumnNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Used to build a {@link TablesawDataset}.
     */
    public static class TablesawBuilder<T extends TablesawBuilder<T>> extends TabularDataset.BaseBuilder<T> {

        protected ReadOptions readOptions;

        @Override
        @SuppressWarnings("unchecked")
        protected T self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T setReadOptions(ReadOptions readOptions) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TablesawDataset build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
