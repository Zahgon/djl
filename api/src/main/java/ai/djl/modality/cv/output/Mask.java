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
package ai.djl.modality.cv.output;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.types.Shape;
import ai.djl.util.JsonUtils;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * A mask with a probability for each pixel within a bounding rectangle.
 *
 * <p>This class is usually used to record the results of an Image Segmentation task.
 */
public class Mask extends Rectangle {

    private static final long serialVersionUID = 1L;

    private float[][] probDist;

    private boolean fullImageMask;

    /**
     * Constructs a Mask with the given data.
     *
     * @param x the left coordinate of the bounding rectangle
     * @param y the top coordinate of the bounding rectangle
     * @param width the width of the bounding rectangle
     * @param height the height of the bounding rectangle
     * @param dist the probability distribution for each pixel in the rectangle
     */
    public Mask(double x, double y, double width, double height, float[][] dist) {
        this(x, y, width, height, dist, false);
    }

    /**
     * Constructs a Mask with the given data.
     *
     * @param x the left coordinate of the bounding rectangle
     * @param y the top coordinate of the bounding rectangle
     * @param width the width of the bounding rectangle
     * @param height the height of the bounding rectangle
     * @param dist the probability distribution for each pixel in the rectangle
     * @param fullImageMask if the mask if for full image
     */
    public Mask(double x, double y, double width, double height, float[][] dist, boolean fullImageMask) {
        super(x, y, width, height);
        this.probDist = dist;
        this.fullImageMask = fullImageMask;
    }

    public float[][] getProbDist() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFullImageMask() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonObject serialize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static float[][] toMask(NDArray array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
