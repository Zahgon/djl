/*
 * Copyright 2025 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.modality.cv.transform;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.types.Shape;
import ai.djl.translate.Transform;

/**
 * A {@link Transform} that pad the image to square.
 */
public class Pad implements Transform {

    private double value;

    /**
     * Constructs a new {@code Pad} instance.
     *
     * @param value the padding value
     */
    public Pad(double value) {
        this.value = value;
    }

    @Override
    public NDArray transform(NDArray array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
