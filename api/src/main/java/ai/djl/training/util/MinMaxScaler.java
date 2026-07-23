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
package ai.djl.training.util;

import ai.djl.ndarray.NDArray;

/**
 * Transform arrays by scaling each value to a given range. The desired range of transformed data
 * can be set using {@code optRange}. the range defaults to 0...1.
 *
 * <p>After fitting the scaler the fitted values are attached to the same NDManager as the input
 * array.
 *
 * @author erik.bamberg@web.de
 */
public class MinMaxScaler implements AutoCloseable {

    private NDArray fittedMin;

    private NDArray fittedMax;

    private NDArray fittedRange;

    private float minRange;

    private float maxRange = 1f;

    private boolean detached;

    public MinMaxScaler fit(NDArray data, int[] axises) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MinMaxScaler fit(NDArray data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray transform(NDArray data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray transformi(NDArray data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Scales array from std if range is not default range otherwise return the unchanged array.
     *
     * <p>this is an in-place operation.
     *
     * @param std input array to scale
     * @return scaled array
     */
    private NDArray scale(NDArray std) {
        // we don't have to scale by custom range when range is default 0..1
        if (maxRange != 1f || minRange != 0f) {
            return std.muli(maxRange - minRange).addi(minRange);
        }
        return std;
    }

    /**
     * Inverses scale array from std if range is not default range otherwise return the unchanged
     * array as a duplicate.
     *
     * @param std input array to scale
     * @return re-scaled array
     */
    private NDArray inverseScale(NDArray std) {
        // we don't have to scale by custom range when range is default 0..1
        if (maxRange != 1f || minRange != 0f) {
            return std.sub(minRange).divi(maxRange - minRange);
        }
        return std.duplicate();
    }

    /**
     * Inverses scale array from std if range is not default range otherwise return the array
     * itself.
     *
     * <p>this is an in-place operation.
     *
     * @param std input array to scale in-place
     * @return re-scaled array
     */
    private NDArray inverseScalei(NDArray std) {
        // we don't have to scale by custom range when range is default 0..1
        if (maxRange != 1f || minRange != 0f) {
            return std.subi(minRange).divi(maxRange - minRange);
        }
        return std;
    }

    public NDArray inverseTransform(NDArray data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray inverseTransformi(NDArray data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if this MinMaxScaler is already fitted and throws exception otherwise.
     *
     * @throws IllegalStateException when not Fitted
     */
    private void throwsIllegalStateWhenNotFitted() {
        if (fittedRange == null) {
            throw new IllegalStateException("Min Max Scaler is not fitted");
        }
    }

    public MinMaxScaler detach() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MinMaxScaler optRange(float minRange, float maxRange) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray getMin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray getMax() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
