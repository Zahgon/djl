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
package ai.djl.ndarray;

import ai.djl.ndarray.types.Shape;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * A class containing utility methods for NDArray operations.
 */
public final class NDUtils {

    private NDUtils() {
    }

    public static Shape getShapeFromEmptyNDArrayForReductionOp(Shape shape, int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void checkConcatInput(NDList list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
