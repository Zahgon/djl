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

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * This class contains static method for get lags from frequency.
 */
public final class Lag {

    private Lag() {
    }

    public static List<Integer> getLagsForFreq(String freqStr, int lagUb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Integer> getLagsForFreq(String freqStr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static List<List<Integer>> makeLagsForTimeStep(int numCycles, int multiplier, int delta, double multiple) {
        List<List<Integer>> ret = new ArrayList<>();
        for (int i = 1; i < numCycles + 1; i++) {
            ret.add(makeLags((int) (i * multiplier / multiple), delta));
        }
        if (multiplier == 7) {
            ret.add(makeLags((int) (30 / multiple), 1));
        } else if (multiplier == 52) {
            ret.add(Arrays.asList((int) (4. / multiple), (int) (8. / multiple), (int) (12. / multiple)));
        }
        return ret;
    }

    /**
     * Creates a set of lags around a middle point including +/- delta.
     *
     * @param middle the middle point
     * @param delta the delta
     * @return a range between [middle - delta, middle + delta]
     */
    private static List<Integer> makeLags(int middle, int delta) {
        List<Integer> ret = new ArrayList<>();
        for (int i = middle - delta; i < middle + delta + 1; i++) {
            ret.add(i);
        }
        return ret;
    }
}
