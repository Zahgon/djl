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
package ai.djl.ndarray;

import ai.djl.ndarray.types.Shape;
import ai.djl.util.Preconditions;
import java.util.Arrays;

/**
 * This class contains various methods for manipulating NDArrays.
 */
public final class NDArrays {

    private NDArrays() {
    }

    private static void checkInputs(NDArray[] arrays) {
        if (arrays == null || arrays.length < 2) {
            throw new IllegalArgumentException("Passed in arrays must have at least one element");
        }
        if (arrays.length > 2 && Arrays.stream(arrays).skip(1).anyMatch(array -> !arrays[0].shapeEquals(array))) {
            throw new IllegalArgumentException("The shape of all inputs must be the same");
        }
    }

    /*
    // Operations: Element Comparison
    */
    public static boolean contentEquals(NDArray a, Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean contentEquals(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean shapeEquals(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean allClose(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean allClose(NDArray a, NDArray b, double rtol, double atol, boolean equalNan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray eq(NDArray a, Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray eq(Number n, NDArray a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray eq(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray neq(NDArray a, Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray neq(Number n, NDArray a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray neq(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray gt(NDArray a, Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray gt(Number n, NDArray a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray gt(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray gte(NDArray a, Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray gte(Number n, NDArray a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray gte(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray lt(NDArray a, Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray lt(Number n, NDArray a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray lt(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray lte(NDArray a, Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray lte(Number n, NDArray a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray lte(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray where(NDArray condition, NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray maximum(NDArray a, Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray maximum(Number n, NDArray a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray maximum(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray minimum(NDArray a, Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray minimum(Number n, NDArray a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray minimum(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray booleanMask(NDArray data, NDArray index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray booleanMask(NDArray data, NDArray index, int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray sequenceMask(NDArray data, NDArray sequenceLength, float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray sequenceMask(NDArray data, NDArray sequenceLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
    // Operations: Element Arithmetic
    */
    public static NDArray add(NDArray a, Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray add(Number n, NDArray a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray add(NDArray... arrays) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray sub(NDArray a, Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray sub(Number n, NDArray a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray sub(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray mul(NDArray a, Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray mul(Number n, NDArray a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray mul(NDArray... arrays) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray div(NDArray a, Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray div(Number n, NDArray a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray div(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray mod(NDArray a, Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray mod(Number n, NDArray a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray mod(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray pow(NDArray a, Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray pow(Number n, NDArray a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray pow(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray addi(NDArray a, Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray addi(Number n, NDArray a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray addi(NDArray... arrays) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray subi(NDArray a, Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray subi(Number n, NDArray a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray subi(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray muli(NDArray a, Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray muli(Number n, NDArray a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray muli(NDArray... arrays) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray divi(NDArray a, Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray divi(Number n, NDArray a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray divi(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray modi(NDArray a, Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray modi(Number n, NDArray a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray modi(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray powi(NDArray a, Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray powi(Number n, NDArray a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray powi(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray dot(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray matMul(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray stack(NDList arrays) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray stack(NDList arrays, int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray concat(NDList arrays) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray concat(NDList arrays, int axis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray logicalAnd(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray logicalOr(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray logicalXor(NDArray a, NDArray b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray erfinv(NDArray input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray erf(NDArray input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
