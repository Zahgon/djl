/*
 * Copyright 2020 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.pytorch.jni;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.pytorch.engine.PtNDArray;
import ai.djl.pytorch.engine.PtNDManager;
import ai.djl.pytorch.engine.PtSymbolBlock;
import ai.djl.util.Pair;
import ai.djl.util.PairList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * IValueUtils is utility class to deal with IValue in PyTorch.
 */
public final class IValueUtils {

    private static final Pattern PATTERN_LIST = Pattern.compile("\\w+\\[]");

    private static final Pattern PATTERN_TUPLE = Pattern.compile("\\w+\\(\\)");

    private static final Pattern PATTERN_TUPLE_OF_TUPLE = Pattern.compile("\\w+(\\([\\d,]+\\))");

    private static final Pattern PATTERN_TUPLE_OF_MAP = Pattern.compile("(\\w+)(\\[\\d+/\\w+])");

    private static final boolean CUDA_STREAM = Boolean.getBoolean("ai.djl.pytorch.enable_cuda_stream");

    private IValueUtils() {
    }

    public static NDList forward(PtSymbolBlock block, NDList inputs, boolean isTrain) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IValue forward(PtSymbolBlock block, IValue[] inputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IValue runMethod(PtSymbolBlock block, String methodName, IValue... inputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int addToMap(Map<String, Integer> map, String key, List<PairList<String, PtNDArray>> list) {
        return map.computeIfAbsent(key, k -> {
            list.add(new PairList<>());
            return list.size() - 1;
        });
    }

    static Pair<IValue[], String> getInputs(NDList ndList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Pair<IValue, Integer> toTupleIValueRecur(List<PtNDArray> list, int[] dims, int start, int level) {
        if (dims.length - 1 == level) {
            int dim = dims[level];
            IValue[] iValues = new IValue[dim];
            for (int i = 0; i < dim; i++) {
                iValues[i] = IValue.from(list.get(i + start));
            }
            return new Pair<>(IValue.tupleFrom(iValues), Math.toIntExact((start + dim)));
        }
        IValue[] output = new IValue[dims[0]];
        for (int j = 0; j < dims[level]; j++) {
            Pair<IValue, Integer> p = toTupleIValueRecur(list, dims, start, level + 1);
            start = p.getValue();
            output[j] = p.getKey();
        }
        return new Pair<>(IValue.tupleFrom(output), start);
    }
}
