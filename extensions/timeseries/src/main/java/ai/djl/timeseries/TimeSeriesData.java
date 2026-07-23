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
package ai.djl.timeseries;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.timeseries.dataset.FieldName;
import ai.djl.util.Pair;
import ai.djl.util.PairList;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * {@link TimeSeriesData} is a DataEntry for managing time series data in preprocess. It contains a
 * key-values entries mapping the {@link FieldName} and {@link NDArray} to generate the time
 * features.
 *
 * <p>This class provides a convenient way for user to featurize the data.
 */
public class TimeSeriesData extends PairList<String, NDArray> {

    private LocalDateTime startTime;

    private LocalDateTime forecastStartTime;

    /**
     * Constructs an empty {@code TimeSeriesData} with the specified initial capacity.
     *
     * @param initialCapacity the initial capacity of the list
     * @throws IllegalArgumentException if the specified initial capacity is negative
     */
    public TimeSeriesData(int initialCapacity) {
        super(initialCapacity);
    }

    /**
     * Constructs a {@code TimeSeriesData} containing the elements of the specified keys and values.
     *
     * @param keys the key list containing elements to be placed into this PairList
     * @param values the value list containing elements to be placed into this PairList
     * @throws IllegalArgumentException if the keys and values size are different
     */
    public TimeSeriesData(List<String> keys, List<NDArray> values) {
        super(keys, values);
    }

    /**
     * Constructs a {@code TimeSeriesData} containing the elements of the specified list of Pairs.
     *
     * @param list the list containing elements to be placed into this PairList
     */
    public TimeSeriesData(List<Pair<String, NDArray>> list) {
        super(list);
    }

    /**
     * Constructs a {@code TimeSeriesData} containing the elements of the specified map.
     *
     * @param map the map contains keys and values
     */
    public TimeSeriesData(Map<String, NDArray> map) {
        super(map);
    }

    public NDList toNDList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LocalDateTime getStartTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LocalDateTime getForecastStartTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(FieldName fieldName, NDArray value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray get(FieldName fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setField(String fieldName, NDArray value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setField(FieldName fieldName, NDArray value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStartTime(LocalDateTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setForecastStartTime(LocalDateTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(FieldName fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
