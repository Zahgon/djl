/*
 * Copyright 2018 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.ndarray.types;

import ai.djl.ndarray.NDArray;
import ai.djl.util.Pair;
import ai.djl.util.PairList;
import java.io.DataInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.LongStream;
import java.util.stream.Stream;

/**
 * A class that presents the {@link NDArray}'s shape information.
 */
public class Shape {

    private long[] shape;

    private LayoutType[] layout;

    /**
     * Constructs and initializes a {@code Shape} with specified dimension as {@code (long...
     * shape)}.
     *
     * @param shape the dimensions of the shape
     * @throws IllegalArgumentException Thrown if any element in Shape is invalid. It should not be
     *     less than -1. Also thrown if the shape and layout do not have equal sizes.
     */
    public Shape(long... shape) {
        this(shape, Arrays.stream(shape).mapToObj(x -> LayoutType.UNKNOWN).toArray(LayoutType[]::new));
    }

    /**
     * Constructs and initializes a {@code Shape} with specified dimension.
     *
     * @param shape the dimensions of the shape
     * @throws IllegalArgumentException Thrown if any element in Shape is invalid. It should not be
     *     less than -1. Also thrown if the shape and layout do not have equal sizes.
     */
    public Shape(List<Long> shape) {
        this(shape.stream().mapToLong(l -> l).toArray(), shape.stream().map(x -> LayoutType.UNKNOWN).toArray(LayoutType[]::new));
    }

    /**
     * Constructs and initializes a {@code Shape} with specified shape and layout pairList.
     *
     * @param shape the dimensions and layout of the shape
     * @throws IllegalArgumentException Thrown if any element in Shape is invalid. It should not be
     *     less than -1 .Also thrown if the shape and layout do not have equal sizes.
     */
    public Shape(PairList<Long, LayoutType> shape) {
        this(shape.keys().stream().mapToLong(l -> l).toArray(), shape.values().toArray(new LayoutType[shape.size()]));
    }

    /**
     * Constructs and initializes a {@code Shape} with specified dimension and layout.
     *
     * @param shape the size of each axis of the shape
     * @param layout the {@link LayoutType} of each axis in the shape
     * @throws IllegalArgumentException Thrown if any element in Shape is invalid. It should not be
     *     less than -1. Also thrown for an invalid layout. Also thrown if the shape and layout do
     *     not have equal sizes.
     */
    public Shape(long[] shape, String layout) {
        this(shape, LayoutType.fromValue(layout));
    }

    /**
     * Constructs and initializes a {@code Shape} with specified dimension and layout.
     *
     * @param shape the size of each axis of the shape
     * @param layout the {@link LayoutType} of each axis in the shape
     * @throws IllegalArgumentException Thrown if any element in Shape is invalid. It should not be
     *     less than -1. Also thrown if the shape and layout do not have equal sizes.
     */
    public Shape(long[] shape, LayoutType[] layout) {
        if (Arrays.stream(shape).anyMatch(s -> s < -1)) {
            throw new IllegalArgumentException("The shape must be >= -1");
        }
        if (shape.length != layout.length) {
            throw new IllegalArgumentException("The shape and layout must have the same length");
        }
        this.shape = shape;
        this.layout = layout;
    }

    public static Shape update(Shape shape, int dimension, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long[] getShape() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long get(int dimension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getLastDimension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LayoutType getLayoutType(int dimension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long size(int... dimensions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int dimension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getUnknownValueCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Shape slice(int beginIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Shape slice(int beginIndex, int endIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Shape filterByLayoutType(Predicate<LayoutType> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Shape map(Function<Pair<Long, LayoutType>, Pair<Long, LayoutType>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Stream<Pair<Long, LayoutType>> stream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Shape add(long... axes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Shape addAll(Shape other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long head() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long tail() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTrailingOnes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLeadingOnes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isScalar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasZeroDimension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLayoutKnown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LayoutType[] getLayout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toLayoutString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getEncoded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Shape decode(DataInputStream dis) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Shape decode(ByteBuffer bb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRankOne() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PairList<DataType, Shape> parseShapes(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
