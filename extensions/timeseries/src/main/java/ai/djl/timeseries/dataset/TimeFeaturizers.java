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

import ai.djl.basicdataset.tabular.utils.Featurizer;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * A utility class provides helper functions to create {@link TimeFeaturizer}.
 */
public final class TimeFeaturizers {

    private TimeFeaturizers() {
    }

    public static Featurizer getPatternTimeFeaturizer(String datePattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Featurizer getConstantTimeFeaturizer(LocalDateTime dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A featurizer implemented for feature of date type.
     */
    public static final class PatternTimeFeaturizer implements TimeFeaturizer {

        String datePattern;

        /**
         * Constructs a {@link PatternTimeFeaturizer}.
         *
         * @param datePattern the pattern that dates are found in the data table column
         */
        PatternTimeFeaturizer(String datePattern) {
            this.datePattern = datePattern;
        }

        @Override
        public LocalDateTime featurize(String input) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A featurizer always return a constant date.
     */
    public static final class ConstantTimeFeaturizer implements TimeFeaturizer {

        LocalDateTime dateTime;

        /**
         * Constructs a {@link ConstantTimeFeaturizer}.
         *
         * @param dateTime the constant date
         */
        ConstantTimeFeaturizer(LocalDateTime dateTime) {
            this.dateTime = LocalDateTime.from(dateTime);
        }

        @Override
        public LocalDateTime featurize(String input) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
