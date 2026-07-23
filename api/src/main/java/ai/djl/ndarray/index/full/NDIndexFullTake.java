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
package ai.djl.ndarray.index.full;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.index.NDIndex;
import ai.djl.ndarray.index.dim.NDIndexAll;
import ai.djl.ndarray.index.dim.NDIndexElement;
import ai.djl.ndarray.index.dim.NDIndexTake;
import ai.djl.ndarray.types.Shape;
import java.util.Optional;

/**
 * A simplified representation of a take-based {@link NDIndex}.
 */
public final class NDIndexFullTake {

    private NDArray indices;

    private int axis;

    /**
     * Constructs a new {@link NDIndexFullTake}.
     *
     * @param indices the indices to take
     * @param axis the axis to take at
     */
    private NDIndexFullTake(NDArray indices, int axis) {
        this.indices = indices;
        this.axis = axis;
    }

    public static Optional<NDIndexFullTake> fromIndex(NDIndex index, Shape target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray getIndices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAxis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
