/*
 * Copyright 2021 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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

import ai.djl.ndarray.NDList;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.pytorch.engine.PtNDArray;
import ai.djl.pytorch.engine.PtNDManager;
import ai.djl.util.NativeResource;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * A class represent a PyTorch {@code IValue} data.
 *
 * <p>DJL doesn't support creating nested IValue.
 */
public class IValue extends NativeResource<Long> {

    IValue(long handle) {
        super(handle);
    }

    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTensor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBoolean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDouble() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBooleanList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLongList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDoubleList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTensorList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTuple() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IValue from(PtNDArray array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IValue from(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IValue from(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IValue from(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IValue from(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IValue listFrom(boolean... list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IValue listFrom(long... list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IValue listFrom(double... list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IValue listFrom(PtNDArray... list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IValue listFrom(IValue... list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IValue tupleFrom(IValue... list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IValue stringMapFrom(Map<String, PtNDArray> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IValue stringIValueMapFrom(Map<String, IValue> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean toBoolean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long toLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double toDouble() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toStringValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean[] toBooleanArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long[] toLongArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double[] toDoubleArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PtNDArray toTensor(PtNDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PtNDArray[] toTensorArray(PtNDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IValue[] toIValueArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, IValue> toIValueMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IValue[] toIValueTuple() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDList toNDList(PtNDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
