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
package ai.djl.nn;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.nn.core.Prelu;

/**
 * Utility class that provides activation functions and blocks.
 *
 * <p>Many networks make use of the {@link ai.djl.nn.core.Linear} block and other similar linear
 * transformations. However, any number of linear transformations that are composed will only result
 * in a different linear transformation (\($f(x) = W_2(W_1x) = (W_2W_1)x = W_{combined}x\)). In
 * order to represent non-linear data, non-linear functions called activation functions are
 * interspersed between the linear transformations. This allows the network to represent non-linear
 * functions of increasing complexity.
 *
 * <p>See <a href="https://en.wikipedia.org/wiki/Activation_function">wikipedia</a> for more
 * details.
 */
public final class Activation {

    private Activation() {
    }

    public static NDArray relu(NDArray array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList relu(NDList arrays) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray relu6(NDArray array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList relu6(NDList arrays) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray sigmoid(NDArray array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList sigmoid(NDList arrays) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray tanh(NDArray array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList tanh(NDList arrays) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray softPlus(NDArray array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList softPlus(NDList arrays) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray softSign(NDArray array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList softSign(NDList arrays) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray leakyRelu(NDArray array, float alpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList leakyRelu(NDList arrays, float alpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray elu(NDArray array, float alpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList elu(NDList arrays, float alpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray selu(NDArray array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList selu(NDList arrays) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray gelu(NDArray array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList gelu(NDList arrays) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray swish(NDArray array, float beta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList swish(NDList arrays, float beta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray mish(NDArray array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList mish(NDList arrays) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block reluBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block relu6Block() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block sigmoidBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block tanhBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block softPlusBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block softSignBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block leakyReluBlock(float alpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block eluBlock(float alpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block seluBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block geluBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block swishBlock(float beta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block mishBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Block preluBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
