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
package ai.djl.timeseries.transform.split;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.index.NDIndex;
import ai.djl.ndarray.types.Shape;
import ai.djl.timeseries.TimeSeriesData;
import ai.djl.timeseries.dataset.FieldName;
import ai.djl.timeseries.transform.InstanceSampler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * this is a class use to split the time series data of {@link TimeSeriesData}.
 */
public final class Split {

    private Split() {
    }

    public static void instanceSplit(NDManager manager, FieldName targetField, FieldName isPadField, FieldName startField, FieldName forecastStartField, InstanceSampler instanceSampler, int pastLength, int futureLength, int leadTime, boolean outputNTC, FieldName[] timeSeriesFields, float dummyValue, TimeSeriesData data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void instanceSplit(NDManager manager, FieldName targetField, FieldName isPadField, FieldName startField, FieldName forecastStartField, InstanceSampler instanceSampler, int pastLength, int futureLength, FieldName[] timeSeriesFields, float dummyValue, TimeSeriesData data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String past(FieldName name) {
        return "PAST_" + name.name();
    }

    private static String future(FieldName name) {
        return "FUTURE_" + name.name();
    }
}
