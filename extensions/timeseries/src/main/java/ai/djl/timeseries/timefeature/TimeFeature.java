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
package ai.djl.timeseries.timefeature;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDManager;
import java.time.LocalDateTime;
import java.time.temporal.ChronoField;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;
import java.util.function.Function;

/**
 * this is a class to generate time feature by frequency.
 */
public final class TimeFeature {

    private static final Map<String, List<BiFunction<NDManager, List<LocalDateTime>, NDArray>>> FEATURES_BY_OFFSETS = init();

    private TimeFeature() {
    }

    public static NDArray secondOfMinute(NDManager manager, List<LocalDateTime> index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray minuteOfHour(NDManager manager, List<LocalDateTime> index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray hourOfDay(NDManager manager, List<LocalDateTime> index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray dayOfWeek(NDManager manager, List<LocalDateTime> index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray dayOfMonth(NDManager manager, List<LocalDateTime> index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray dayOfYear(NDManager manager, List<LocalDateTime> index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray monthOfYear(NDManager manager, List<LocalDateTime> index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray weekOfYear(NDManager manager, List<LocalDateTime> index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static float[] getFeature(List<LocalDateTime> index, Function<LocalDateTime, Number> function) {
        float[] data = new float[index.size()];
        int i = 0;
        for (LocalDateTime time : index) {
            data[i++] = function.apply(time).floatValue();
        }
        return data;
    }

    public static List<BiFunction<NDManager, List<LocalDateTime>, NDArray>> timeFeaturesFromFreqStr(String freqStr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Map<String, List<BiFunction<NDManager, List<LocalDateTime>, NDArray>>> init() {
        Map<String, List<BiFunction<NDManager, List<LocalDateTime>, NDArray>>> map = new ConcurrentHashMap<>();
        map.put("Y", Collections.emptyList());
        map.put("Q", Collections.singletonList(TimeFeature::monthOfYear));
        map.put("M", Collections.singletonList(TimeFeature::monthOfYear));
        map.put("W", Arrays.asList(TimeFeature::dayOfMonth, TimeFeature::weekOfYear));
        map.put("D", Arrays.asList(TimeFeature::dayOfWeek, TimeFeature::dayOfMonth, TimeFeature::dayOfYear));
        map.put("H", Arrays.asList(TimeFeature::hourOfDay, TimeFeature::dayOfWeek, TimeFeature::dayOfMonth, TimeFeature::dayOfYear));
        map.put("T", Arrays.asList(TimeFeature::minuteOfHour, TimeFeature::hourOfDay, TimeFeature::dayOfWeek, TimeFeature::dayOfMonth, TimeFeature::dayOfYear));
        map.put("S", Arrays.asList(TimeFeature::secondOfMinute, TimeFeature::minuteOfHour, TimeFeature::hourOfDay, TimeFeature::dayOfWeek, TimeFeature::dayOfMonth, TimeFeature::dayOfYear));
        return map;
    }
}
