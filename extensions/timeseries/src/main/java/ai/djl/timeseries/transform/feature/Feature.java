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
package ai.djl.timeseries.transform.feature;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.Shape;
import ai.djl.timeseries.TimeSeriesData;
import ai.djl.timeseries.dataset.FieldName;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.temporal.TemporalAmount;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

/**
 * this is a class use to add feature in {@link TimeSeriesData}.
 */
public final class Feature {

    private Feature() {
    }

    public static void addObservedValuesIndicator(NDManager manager, FieldName targetField, FieldName outputField, TimeSeriesData data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void addTimeFeature(NDManager manager, FieldName startField, FieldName targetField, FieldName outputField, List<BiFunction<NDManager, List<LocalDateTime>, NDArray>> timeFeatures, int predictionLength, String freq, TimeSeriesData data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void addTimeFeature(NDManager manager, FieldName startField, FieldName targetField, FieldName outputField, List<BiFunction<NDManager, List<LocalDateTime>, NDArray>> timeFeatures, int predictionLength, String freq, TimeSeriesData data, boolean isTrain) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TimeSeriesData addAgeFeature(NDManager manager, FieldName targetField, FieldName outputField, int predictionLength, boolean logScale, TimeSeriesData data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TimeSeriesData addAgeFeature(NDManager manager, FieldName targetField, FieldName outputField, int predictionLength, boolean logScale, TimeSeriesData data, boolean isTrain) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void addAgeFeature(NDManager manager, FieldName targetField, FieldName outputField, int predictionLength, TimeSeriesData data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int targetTransformationLength(NDArray target, int predictionLength, boolean isTrain) {
        return (int) target.getShape().tail() + (isTrain ? 0 : predictionLength);
    }

    private static NDArray dummyValueImputation(NDManager manager, NDArray value, float dummyValue) {
        NDArray dummyArray = manager.full(value.getShape(), dummyValue);
        return NDArrays.where(value.isNaN(), dummyArray, value);
    }
}
