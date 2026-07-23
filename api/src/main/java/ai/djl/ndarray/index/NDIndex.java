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
package ai.djl.ndarray.index;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.index.dim.NDIndexAll;
import ai.djl.ndarray.index.dim.NDIndexBooleans;
import ai.djl.ndarray.index.dim.NDIndexElement;
import ai.djl.ndarray.index.dim.NDIndexFixed;
import ai.djl.ndarray.index.dim.NDIndexNull;
import ai.djl.ndarray.index.dim.NDIndexPick;
import ai.djl.ndarray.index.dim.NDIndexSlice;
import ai.djl.ndarray.index.dim.NDIndexTake;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/**
 * The {@code NDIndex} allows you to specify a subset of an NDArray that can be used for fetching or
 * updating.
 *
 * <p>It accepts a different index option for each dimension, given in the order of the dimensions.
 * Each dimension has options corresponding to:
 *
 * <ul>
 *   <li>Return all dimensions - Pass null to addIndices
 *   <li>A single value in the dimension - Pass the value to addIndices with a negative index -i
 *       corresponding to [dimensionLength - i]
 *   <li>A range of values - Use addSliceDim
 * </ul>
 *
 * <p>We recommend creating the NDIndex using {@link #NDIndex(String, Object...)}.
 *
 * @see #NDIndex(String, Object...)
 */
public class NDIndex {

    /* Android regex requires escape } char as well */
    private static final Pattern ITEM_PATTERN = Pattern.compile("(\\*)|((-?\\d+|\\{\\})?:(-?\\d+|\\{\\})?(:(-?\\d+|\\{\\}))?)|(-?\\d+|\\{\\})|null");

    private int rank;

    private List<NDIndexElement> indices;

    private int ellipsisIndex;

    /**
     * Creates an empty {@link NDIndex} to append values to.
     */
    public NDIndex() {
        rank = 0;
        indices = new ArrayList<>();
        ellipsisIndex = -1;
    }

    /**
     * Creates a {@link NDIndex} given the index values.
     *
     * <p>Here are some examples of the indices format.
     *
     * <pre>
     *     NDArray a = manager.ones(new Shape(5, 4, 3));
     *
     *     // Gets a subsection of the NDArray in the first axis.
     *     assertEquals(a.get(new NDIndex("2")).getShape(), new Shape(4, 3));
     *
     *     // Gets a subsection of the NDArray indexing from the end (-i == length - i).
     *     assertEquals(a.get(new NDIndex("-2")).getShape(), new Shape(4, 3));
     *
     *     // Gets everything in the first axis and a subsection in the second axis.
     *     // You can use either : or * to represent everything
     *     assertEquals(a.get(new NDIndex(":, 2")).getShape(), new Shape(5, 3));
     *     assertEquals(a.get(new NDIndex("*, 2")).getShape(), new Shape(5, 3));
     *
     *     // Gets a range of values along the second axis that is inclusive on the bottom and exclusive on the top.
     *     assertEquals(a.get(new NDIndex(":, 1:3")).getShape(), new Shape(5, 2, 3));
     *
     *     // Excludes either the min or the max of the range to go all the way to the beginning or end.
     *     assertEquals(a.get(new NDIndex(":, :3")).getShape(), new Shape(5, 3, 3));
     *     assertEquals(a.get(new NDIndex(":, 1:")).getShape(), new Shape(5, 4, 3));
     *
     *     // Uses the value after the second colon in a slicing range, the step, to get every other result.
     *     assertEquals(a.get(new NDIndex(":, 1::2")).getShape(), new Shape(5, 2, 3));
     *
     *     // Uses a negative step to reverse along the dimension.
     *     assertEquals(a.get(new NDIndex("-1")).getShape(), new Shape(5, 4, 3));
     *
     *     // Uses a variable argument to the index
     *     // It can replace any number in any of these formats with {} and then the value of {}
     *     // is specified in an argument following the indices string.
     *     assertEquals(a.get(new NDIndex("{}, {}:{}", 0, 1, 3)).getShape(), new Shape(2, 3));
     *
     *     // Uses ellipsis to insert many full slices
     *     assertEquals(a.get(new NDIndex("...")).getShape(), new Shape(5, 4, 3));
     *
     *     // Uses ellipsis to select all the dimensions except for last axis where we only get a subsection.
     *     assertEquals(a.get(new NDIndex("..., 2")).getShape(), new Shape(5, 4));
     *
     *     // Uses null to add an extra axis to the output array
     *     assertEquals(a.get(new NDIndex(":2, null, 0, :2")).getShape(), new Shape(2, 1, 2));
     *
     *     // Gets entries of an NDArray with mixed index
     *     index1 = manager.create(new long[] {0, 1, 1}, new Shape(2));
     *     bool1 = manager.create(new boolean[] {true, false, true});
     *     assertEquals(a.get(new NDIndex(":{}, {}, {}, {}" 2, index1, bool1, null).getShape(), new Shape(2, 2, 1));
     *
     * </pre>
     *
     * @param indices a comma separated list of indices corresponding to either subsections,
     *     everything, or slices on a particular dimension
     * @param args arguments to replace the variable "{}" in the indices string. Can be an integer,
     *     long, boolean {@link NDArray}, or integer {@link NDArray}.
     * @see <a href="https://docs.scipy.org/doc/numpy/reference/arrays.indexing.html">Numpy
     *     Indexing</a>
     */
    public NDIndex(String indices, Object... args) {
        this();
        addIndices(indices, args);
    }

    /**
     * Creates an NDIndex with the given indices as specified values on the NDArray.
     *
     * @param indices the indices with each index corresponding to the dimensions and negative
     *     indices starting from the end
     */
    public NDIndex(long... indices) {
        this();
        addIndices(indices);
    }

    public static NDIndex sliceAxis(int axis, long min, long max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getRank() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getEllipsisIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDIndexElement get(int dimension) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NDIndexElement> getIndices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final NDIndex addIndices(String indices, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final NDIndex addIndices(long... indices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDIndex addBooleanIndex(NDArray index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDIndex addEllipseDim() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDIndex addAllDim() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDIndex addAllDim(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDIndex addSliceDim(long min, long max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDIndex addSliceDim(long min, long max, long step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDIndex addPickDim(NDArray index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Stream<NDIndexElement> stream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int addIndexItem(String indexItem, int argIndex, Object[] args) {
        indexItem = indexItem.trim();
        Matcher m = ITEM_PATTERN.matcher(indexItem);
        if (!m.matches()) {
            throw new IllegalArgumentException("Invalid argument index: " + indexItem);
        }
        // "null" case
        if ("null".equals(indexItem)) {
            indices.add(new NDIndexNull());
            return argIndex;
        }
        // "*" case
        String star = m.group(1);
        if (star != null) {
            indices.add(new NDIndexAll());
            return argIndex;
        }
        // "number" number only case
        String digit = m.group(7);
        if (digit != null) {
            if ("{}".equals(digit)) {
                Object arg = args[argIndex];
                if (arg instanceof Integer) {
                    indices.add(new NDIndexFixed((Integer) arg));
                    return argIndex + 1;
                } else if (arg instanceof Long) {
                    indices.add(new NDIndexFixed((Long) arg));
                    return argIndex + 1;
                } else if (arg instanceof NDArray) {
                    NDArray array = (NDArray) arg;
                    if (array.getDataType().isBoolean()) {
                        indices.add(new NDIndexBooleans(array));
                        return argIndex + 1;
                    } else if (array.getDataType().isInteger() || array.getDataType().isFloating()) {
                        indices.add(new NDIndexTake(array));
                        return argIndex + 1;
                    }
                } else if (arg == null) {
                    indices.add(new NDIndexNull());
                    return argIndex + 1;
                }
                throw new IllegalArgumentException("Unknown argument: " + arg);
            } else {
                indices.add(new NDIndexFixed(Long.parseLong(digit)));
                return argIndex;
            }
        }
        // Slice
        Long min = null;
        Long max = null;
        Long step = null;
        if (m.group(3) != null) {
            min = parseSliceItem(m.group(3), argIndex, args);
            if ("{}".equals(m.group(3))) {
                argIndex++;
            }
        }
        if (m.group(4) != null) {
            max = parseSliceItem(m.group(4), argIndex, args);
            if ("{}".equals(m.group(4))) {
                argIndex++;
            }
        }
        if (m.group(6) != null) {
            step = parseSliceItem(m.group(6), argIndex, args);
            if ("{}".equals(m.group(6))) {
                argIndex++;
            }
        }
        if (min == null && max == null && step == null) {
            indices.add(new NDIndexAll());
        } else {
            indices.add(new NDIndexSlice(min, max, step));
        }
        return argIndex;
    }

    private Long parseSliceItem(String sliceItem, int argIndex, Object... args) {
        if ("{}".equals(sliceItem)) {
            Object arg = args[argIndex];
            if (arg instanceof Integer) {
                return ((Integer) arg).longValue();
            } else if (arg instanceof Long) {
                return (Long) arg;
            }
            throw new IllegalArgumentException("Unknown slice argument: " + arg);
        } else {
            return Long.parseLong(sliceItem);
        }
    }
}
