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
package ai.djl.basicdataset.tabular;

import ai.djl.basicdataset.tabular.utils.DynamicBuffer;
import ai.djl.basicdataset.tabular.utils.Feature;
import ai.djl.basicdataset.tabular.utils.Featurizers;
import ai.djl.basicdataset.tabular.utils.PreparedFeaturizer;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.Shape;
import ai.djl.training.dataset.RandomAccessDataset;
import ai.djl.training.dataset.Record;
import ai.djl.translate.TranslatorOptions;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * A abstract class for creating tabular datasets.
 */
public abstract class TabularDataset extends RandomAccessDataset {

    protected List<Feature> features;

    protected List<Feature> labels;

    /**
     * Creates a new instance of {@link RandomAccessDataset} with the given necessary
     * configurations.
     *
     * @param builder a builder with the necessary configurations
     */
    public TabularDataset(BaseBuilder<?> builder) {
        super(builder);
        features = builder.features;
        labels = builder.labels;
        if (features.isEmpty()) {
            throw new IllegalArgumentException("Missing features.");
        }
        if (labels.isEmpty() && !builder.allowNoLabels) {
            throw new IllegalArgumentException("Missing labels.");
        }
    }

    public int getFeatureSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLabelSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Feature> getFeatures() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Feature> getLabels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Record get(NDManager manager, long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getRowDirect(long index, List<Feature> selected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDList getRowFeatures(NDManager manager, long index, List<Feature> selected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void prepareFeaturizers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a cell in the dataset.
     *
     * @param rowIndex the row index or record index for the cell
     * @param featureName the feature or column of the cell
     * @return the value of the cell at that row and column
     */
    public abstract String getCell(long rowIndex, String featureName);

    @Override
    public TranslatorOptions matchingTranslatorOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Used to build a {@link TabularDataset}.
     *
     * @param <T> the builder type
     */
    public abstract static class BaseBuilder<T extends BaseBuilder<T>> extends RandomAccessDataset.BaseBuilder<T> {

        protected List<Feature> features;

        protected List<Feature> labels;

        protected boolean allowNoLabels;

        protected BaseBuilder() {
            features = new ArrayList<>();
            labels = new ArrayList<>();
        }

        public T addFeature(Feature... features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T addNumericFeature(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T addNumericFeature(String name, boolean normalize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T addCategoricalFeature(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T addCategoricalFeature(String name, boolean onehotEncode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T addCategoricalFeature(String name, Map<String, Integer> map, boolean onehotEncode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T addLabel(Feature... labels) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T addNumericLabel(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T addNumericLabel(String name, boolean normalize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T addCategoricalLabel(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T addCategoricalLabel(String name, boolean onehotEncode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T addCategoricalLabel(String name, Map<String, Integer> map, boolean onehotEncode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T noLabels() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
