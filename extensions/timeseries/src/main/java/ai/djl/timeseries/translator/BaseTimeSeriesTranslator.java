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
package ai.djl.timeseries.translator;

import ai.djl.timeseries.Forecast;
import ai.djl.timeseries.TimeSeriesData;
import ai.djl.translate.ArgumentsUtil;
import ai.djl.translate.Batchifier;
import ai.djl.translate.Translator;
import java.util.Map;

/**
 * Built-in {@code Translator} that provides default TimeSeriesTranslator config process.
 */
public abstract class BaseTimeSeriesTranslator implements Translator<TimeSeriesData, Forecast> {

    protected int predictionLength;

    protected int contextLength;

    protected String freq;

    private Batchifier batchifier;

    /**
     * Constructs a new {@code TimeSeriesTranslator} instance with the provided builder.
     *
     * @param builder the data to build with
     */
    protected BaseTimeSeriesTranslator(BaseBuilder<?> builder) {
        this.batchifier = builder.batchifier;
        this.freq = builder.freq;
        this.predictionLength = builder.predictionLength;
        this.contextLength = builder.contextLength;
    }

    @Override
    public Batchifier getBatchifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A builder to extend for all classes extend the {@link BaseTimeSeriesTranslator}.
     *
     * @param <T> the concrete builder type
     */
    public abstract static class BaseBuilder<T extends BaseBuilder<T>> {

        protected Batchifier batchifier = Batchifier.STACK;

        protected int predictionLength;

        protected int contextLength;

        protected String freq;

        public T optBachifier(Batchifier batchifier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected abstract T self();

        protected void validate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected void configPreProcess(Map<String, ?> arguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected void configPostProcess(Map<String, ?> arguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
