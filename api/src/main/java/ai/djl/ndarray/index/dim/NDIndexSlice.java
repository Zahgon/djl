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
package ai.djl.ndarray.index.dim;

/**
 * An NDIndexElement that returns a range of values in the specified dimension.
 */
public class NDIndexSlice implements NDIndexElement {

    private Long min;

    private Long max;

    private Long step;

    /**
     * Constructs a {@code NDIndexSlice} instance with specified range and step.
     *
     * @param min the start of the range
     * @param max the end of the range
     * @param step the step between each slice
     * @throws IllegalArgumentException Thrown if the step is zero
     */
    public NDIndexSlice(Long min, Long max, Long step) {
        this.min = min;
        this.max = max;
        this.step = step;
        if (step != null && step == 0) {
            throw new IllegalArgumentException("The step can not be zero");
        }
    }

    public Long getMin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getMax() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getStep() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getRank() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
