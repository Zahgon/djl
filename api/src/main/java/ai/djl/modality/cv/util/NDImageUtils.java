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
package ai.djl.modality.cv.util;

import ai.djl.modality.cv.Image;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.types.Shape;
import ai.djl.util.RandomUtils;

/**
 * {@code NDImageUtils} is an image processing utility to load, reshape, and convert images using
 * {@link NDArray} images.
 */
public final class NDImageUtils {

    private NDImageUtils() {
    }

    public static NDArray resize(NDArray image, int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray resize(NDArray image, int width, int height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray resize(NDArray image, int width, int height, Image.Interpolation interpolation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray rotate90(NDArray image, int times) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray normalize(NDArray input, float mean, float std) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray normalize(NDArray input, float[] mean, float[] std) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray toTensor(NDArray image) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray centerCrop(NDArray image) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray centerCrop(NDArray image, int width, int height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray crop(NDArray image, int x, int y, int width, int height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray randomFlipLeftRight(NDArray image) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray randomFlipTopBottom(NDArray image) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray randomResizedCrop(NDArray image, int width, int height, double minAreaScale, double maxAreaScale, double minAspectRatio, double maxAspectRatio) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray randomBrightness(NDArray image, float brightness) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray randomHue(NDArray image, float hue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray randomColorJitter(NDArray image, float brightness, float contrast, float saturation, float hue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isCHW(Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
