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
package ai.djl.basicdataset.tabular.utils;

import ai.djl.modality.Classifications;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;

/**
 * A utility class provides helper functions to create {@link Featurizer}.
 */
public final class Featurizers {

    private static final Featurizer NUMERIC_FEATURIZER = new NumericFeaturizer();

    private Featurizers() {
    }

    public static Featurizer getNumericFeaturizer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Featurizer getNumericFeaturizer(boolean normalize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Featurizer getStringFeaturizer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Featurizer getStringFeaturizer(boolean onehotEncode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Featurizer getStringFeaturizer(Map<String, Integer> map, boolean onehotEncode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Featurizer getEpochDayFeaturizer(String datePattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class NumericFeaturizer implements Featurizer {

        @Override
        public void featurize(DynamicBuffer buf, String input) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int dataRequired() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object deFeaturize(float[] data) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class NormalizedNumericFeaturizer implements PreparedFeaturizer {

        private float mean;

        private float std;

        @Override
        public void featurize(DynamicBuffer buf, String input) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void prepare(List<String> inputs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void calculateMean(List<String> inputs) {
            double sum = 0;
            for (String input : inputs) {
                sum += Float.parseFloat(input);
            }
            mean = (float) (sum / inputs.size());
        }

        private void calculateStd(List<String> inputs) {
            double sum = 0;
            for (String input : inputs) {
                sum += Math.pow(Float.parseFloat(input) - mean, 2);
            }
            std = (float) Math.sqrt(sum / inputs.size());
        }

        @Override
        public int dataRequired() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object deFeaturize(float[] data) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private abstract static class BaseStringFeaturizer implements Featurizer {

        protected Map<String, Integer> map;

        protected List<String> classNames;

        public BaseStringFeaturizer(Map<String, Integer> map) {
            this.map = map;
            if (map != null) {
                buildClassNames();
            }
        }

        @Override
        public int dataRequired() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object deFeaturize(float[] data) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected final void buildClassNames() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class OneHotStringFeaturizer extends BaseStringFeaturizer {

        public OneHotStringFeaturizer(Map<String, Integer> map) {
            super(map);
        }

        @Override
        public void featurize(DynamicBuffer buf, String input) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class PreparedOneHotStringFeaturizer extends OneHotStringFeaturizer implements PreparedFeaturizer {

        public PreparedOneHotStringFeaturizer() {
            super(null);
        }

        @Override
        public void prepare(List<String> inputs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class StringFeaturizer extends BaseStringFeaturizer {

        private boolean autoMap;

        StringFeaturizer() {
            super(new HashMap<>());
            this.autoMap = true;
        }

        StringFeaturizer(Map<String, Integer> map) {
            super(map);
        }

        @Override
        public void featurize(DynamicBuffer buf, String input) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object deFeaturize(float[] data) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A featurizer implemented for feature of date type using epoch day (number of days since
     * 1970-01-01).
     */
    private static final class EpochDayFeaturizer implements Featurizer {

        String datePattern;

        /**
         * Constructs a {@code EpochDayFeaturizer}.
         *
         * @param datePattern the pattern that dates are found in the data table column
         */
        EpochDayFeaturizer(String datePattern) {
            this.datePattern = datePattern;
        }

        @Override
        public void featurize(DynamicBuffer buf, String input) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int dataRequired() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object deFeaturize(float[] data) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
