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
package ai.djl.translate;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.util.Pair;
import ai.djl.util.PairList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * {@code Pipeline} allows applying multiple transforms on an input {@link NDList}.
 */
public class Pipeline {

    private PairList<IndexKey, Transform> transforms;

    /**
     * Creates a new instance of {@code Pipeline} that has no {@link Transform} defined yet.
     */
    public Pipeline() {
        transforms = new PairList<>();
    }

    /**
     * Creates a new instance of {@code Pipeline} that can apply the given transforms on its input.
     *
     * <p>Since no keys are provided for these transforms, they will be applied to the first element
     * in the input {@link NDList} when the {@link #transform(NDList) transform} method is called on
     * this object.
     *
     * @param transforms the transforms to be applied when the {@link #transform(NDList) transform}
     *     method is called on this object
     */
    public Pipeline(Transform... transforms) {
        this.transforms = new PairList<>();
        for (Transform transform : transforms) {
            this.transforms.add(new IndexKey(0), transform);
        }
    }

    public Pipeline add(Transform transform) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Pipeline add(int index, Transform transform) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Pipeline add(String name, Transform transform) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Pipeline insert(int position, Transform transform) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Pipeline insert(int position, int index, Transform transform) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Pipeline insert(int position, String name, Transform transform) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDList transform(NDList input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Transform> getTransforms() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class IndexKey {

        private String key;

        private int index;

        private IndexKey(String key) {
            this.key = key;
        }

        private IndexKey(int index) {
            this.index = index;
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object obj) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
