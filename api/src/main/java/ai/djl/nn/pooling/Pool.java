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
package ai.djl.nn.pooling;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Block;
import ai.djl.nn.LambdaBlock;
import ai.djl.util.Preconditions;
import java.util.Objects;

/**
 * Utility class that provides {@code Block} and methods for different pooling functions.
 *
 * @see <a href="https://d2l.djl.ai/chapter_convolutional-neural-networks/pooling.html">The D2L
 *     chapter on pooling</a>
 */
public final class Pool {

    private Pool() {
    }

    public static NDArray maxPool1d(NDArray input, Shape kernelShape, Shape stride, Shape padding, boolean ceilMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray maxPool2d(NDArray input, Shape kernelShape, Shape stride, Shape padding, boolean ceilMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray maxPool3d(NDArray input, Shape kernelShape, Shape stride, Shape padding, boolean ceilMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray globalMaxPool1d(NDArray input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray globalMaxPool2d(NDArray input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray globalMaxPool3d(NDArray input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray avgPool1d(NDArray input, Shape kernelShape, Shape stride, Shape padding, boolean ceilMode, boolean countIncludePad) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray avgPool2d(NDArray input, Shape kernelShape, Shape stride, Shape padding, boolean ceilMode, boolean countIncludePad) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray avgPool3d(NDArray input, Shape kernelShape, Shape stride, Shape padding, boolean ceilMode, boolean countIncludePad) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray globalAvgPool1d(NDArray input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray globalAvgPool2d(NDArray input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray globalAvgPool3d(NDArray input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray lpPool1d(NDArray input, float normType, Shape kernelShape, Shape stride, Shape padding, boolean ceilMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray lpPool2d(NDArray input, float normType, Shape kernelShape, Shape stride, Shape padding, boolean ceilMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray lpPool3d(NDArray input, float normType, Shape kernelShape, Shape stride, Shape padding, boolean ceilMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray globalLpPool1d(NDArray input, float normType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray globalLpPool2d(NDArray input, float normType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray globalLpPool3d(NDArray input, float normType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block maxPool1dBlock(Shape kernelShape, Shape stride, Shape padding, boolean ceilMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block maxPool1dBlock(Shape kernelShape, Shape stride, Shape padding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block maxPool1dBlock(Shape kernelShape, Shape stride) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block maxPool1dBlock(Shape kernelShape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block maxPool2dBlock(Shape kernelShape, Shape stride, Shape padding, boolean ceilMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block maxPool2dBlock(Shape kernelShape, Shape stride, Shape padding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block maxPool2dBlock(Shape kernelShape, Shape stride) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block maxPool2dBlock(Shape kernelShape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block maxPool3dBlock(Shape kernelShape, Shape stride, Shape padding, boolean ceilMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block maxPool3dBlock(Shape kernelShape, Shape stride, Shape padding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block maxPool3dBlock(Shape kernelShape, Shape stride) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block maxPool3dBlock(Shape kernelShape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block globalMaxPool1dBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block globalMaxPool2dBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block globalMaxPool3dBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block avgPool1dBlock(Shape kernelShape, Shape stride, Shape padding, boolean ceilMode, boolean countIncludePad) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block avgPool1dBlock(Shape kernelShape, Shape stride, Shape padding, boolean ceilMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block avgPool1dBlock(Shape kernelShape, Shape stride, Shape padding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block avgPool1dBlock(Shape kernelShape, Shape stride) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block avgPool1dBlock(Shape kernelShape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block avgPool2dBlock(Shape kernelShape, Shape stride, Shape padding, boolean ceilMode, boolean countIncludePad) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block avgPool2dBlock(Shape kernelShape, Shape stride, Shape padding, boolean ceilMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block avgPool2dBlock(Shape kernelShape, Shape stride, Shape padding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block avgPool2dBlock(Shape kernelShape, Shape stride) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block avgPool2dBlock(Shape kernelShape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block avgPool3dBlock(Shape kernelShape, Shape stride, Shape padding, boolean ceilMode, boolean countIncludePad) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block avgPool3dBlock(Shape kernelShape, Shape stride, Shape padding, boolean ceilMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block avgPool3dBlock(Shape kernelShape, Shape stride, Shape padding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block avgPool3dBlock(Shape kernelShape, Shape stride) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block avgPool3dBlock(Shape kernelShape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block globalAvgPool1dBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block globalAvgPool2dBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block globalAvgPool3dBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block lpPool1dBlock(float normType, Shape kernelShape, Shape stride, Shape padding, boolean ceilMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block lpPool1dBlock(float normType, Shape kernelShape, Shape stride, Shape padding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block lpPool1dBlock(float normType, Shape kernelShape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block lpPool2dBlock(float normType, Shape kernelShape, Shape stride, Shape padding, boolean ceilMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block lpPool2dBlock(float normType, Shape kernelShape, Shape stride, Shape padding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block lpPool2dBlock(float normType, Shape kernelShape, Shape stride) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block lpPool2dBlock(float normType, Shape kernelShape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block lpPool3dBlock(float normType, Shape kernelShape, Shape stride, Shape padding, boolean ceilMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block lpPool3dBlock(float normType, Shape kernelShape, Shape stride, Shape padding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block lpPool3dBlock(float normType, Shape kernelShape, Shape stride) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block lpPool3dBlock(float normType, Shape kernelShape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block globalLpPool1dBlock(float normType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block globalLpPool2dBlock(float normType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block globalLpPool3dBlock(float normType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
