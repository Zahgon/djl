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

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * This is a class use to get multiple and granularity from frequency string.
 */
public class TimeOffset {

    private static String oPattern = "(?<multiple>\\d*)(?<granularity>\\w+)";

    private String name;

    private int offsetValue;

    /**
     * Constructs a new {@code TimeOffset} instance.
     *
     * @param name offset granularity including "D", "M" etc
     * @param offsetValue offset multiple
     */
    public TimeOffset(String name, int offsetValue) {
        this.name = name;
        this.offsetValue = offsetValue;
    }

    public static TimeOffset toOffset(String frequencyString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getMultipleOfTimeOffset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toFreqStr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
