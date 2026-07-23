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
package ai.djl.timeseries.transform.field;

import ai.djl.ndarray.NDArray;
import ai.djl.timeseries.TimeSeriesData;
import ai.djl.timeseries.dataset.FieldName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * A utility class that used to operate field name in {@link TimeSeriesData}.
 */
public final class Field {

    private Field() {
    }

    public static void removeFields(List<FieldName> fieldNames, TimeSeriesData data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setField(FieldName outputField, NDArray value, TimeSeriesData data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TimeSeriesData selectField(String[] inputFields, TimeSeriesData data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
