/*
 * Copyright 2019 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.nn;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.util.Pair;
import ai.djl.util.PairList;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Utility class that provides some useful blocks.
 */
public final class Blocks {

    private Blocks() {
    }

    public static NDArray batchFlatten(NDArray array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray batchFlatten(NDArray array, long size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block batchFlattenBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block batchFlattenBlock(long size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block identityBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block onesBlock(PairList<DataType, Shape> shapes, String[] names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String describe(Block block, String blockName, int beginAxis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
