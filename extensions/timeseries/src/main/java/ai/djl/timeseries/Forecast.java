/*
 * Copyright 2022 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.timeseries;

import ai.djl.ndarray.NDArray;
import java.time.LocalDateTime;

/**
 * An abstract class representing the forecast results for the time series data.
 */
public abstract class Forecast {

    protected LocalDateTime startDate;

    protected int predictionLength;

    protected String freq;

    /**
     * Constructs a {@code Forecast} instance.
     *
     * @param startDate the time series start date
     * @param predictionLength the time length of prediction
     * @param freq the prediction frequency
     */
    public Forecast(LocalDateTime startDate, int predictionLength, String freq) {
        this.startDate = startDate;
        this.predictionLength = predictionLength;
        this.freq = freq;
    }

    /**
     * Computes a quantile from the predicted distribution.
     *
     * @param q quantile to compute
     * @return value of the quantile across the prediction range
     */
    public abstract NDArray quantile(float q);

    public NDArray quantile(String q) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Computes and returns the forecast mean.
     *
     * @return forecast mean
     */
    public abstract NDArray mean();

    public NDArray median() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String freq() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPredictionLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
