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

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.timeseries.Forecast;
import ai.djl.timeseries.SampleForecast;
import ai.djl.timeseries.TimeSeriesData;
import ai.djl.timeseries.dataset.FieldName;
import ai.djl.timeseries.timefeature.Lag;
import ai.djl.timeseries.timefeature.TimeFeature;
import ai.djl.timeseries.transform.InstanceSampler;
import ai.djl.timeseries.transform.PredictionSplitSampler;
import ai.djl.timeseries.transform.convert.Convert;
import ai.djl.timeseries.transform.feature.Feature;
import ai.djl.timeseries.transform.field.Field;
import ai.djl.timeseries.transform.split.Split;
import ai.djl.translate.ArgumentsUtil;
import ai.djl.translate.Translator;
import ai.djl.translate.TranslatorContext;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;

/**
 * The {@link Translator} for DeepAR time series forecasting tasks.
 */
public class DeepARTranslator extends BaseTimeSeriesTranslator {

    private boolean useFeatDynamicReal;

    private boolean useFeatStaticReal;

    private boolean useFeatStaticCat;

    private int historyLength;

    private static final String[] PRED_INPUT_FIELDS = { FieldName.FEAT_STATIC_CAT.name(), FieldName.FEAT_STATIC_REAL.name(), "PAST_" + FieldName.FEAT_TIME.name(), "PAST_" + FieldName.TARGET.name(), "PAST_" + FieldName.OBSERVED_VALUES.name(), "FUTURE_" + FieldName.FEAT_TIME.name() };

    private static final FieldName[] TIME_SERIES_FIELDS = { FieldName.FEAT_TIME, FieldName.OBSERVED_VALUES };

    private List<BiFunction<NDManager, List<LocalDateTime>, NDArray>> timeFeatures;

    private InstanceSampler instanceSampler;

    private String[] predictInputFields;

    /**
     * Constructs a new {@code DeepARTranslator} instance.
     *
     * @param builder the data to build with
     */
    public DeepARTranslator(Builder builder) {
        super(builder);
        this.useFeatDynamicReal = builder.useFeatDynamicReal;
        this.useFeatStaticReal = builder.useFeatStaticReal;
        this.useFeatStaticCat = builder.useFeatStaticCat;
        List<Integer> lagsSeq = Lag.getLagsForFreq(freq);
        this.timeFeatures = TimeFeature.timeFeaturesFromFreqStr(freq);
        this.historyLength = contextLength + lagsSeq.get(lagsSeq.size() - 1);
        this.instanceSampler = PredictionSplitSampler.newTestSplitSampler();
        if (builder.useIsPad) {
            int len = PRED_INPUT_FIELDS.length;
            predictInputFields = new String[len + 1];
            System.arraycopy(PRED_INPUT_FIELDS, 0, predictInputFields, 0, len);
            predictInputFields[len] = "PAST_" + FieldName.IS_PAD.name();
        } else {
            predictInputFields = PRED_INPUT_FIELDS;
        }
    }

    @Override
    public Forecast processOutput(TranslatorContext ctx, NDList list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList processInput(TranslatorContext ctx, TimeSeriesData input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder(Map<String, ?> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder for DeepAR translator.
     */
    public static class Builder extends BaseBuilder<Builder> {

        // preProcess args
        boolean useFeatDynamicReal;

        boolean useFeatStaticReal;

        boolean useFeatStaticCat;

        boolean useIsPad;

        Builder() {
        }

        @Override
        protected Builder self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected void configPreProcess(Map<String, ?> arguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DeepARTranslator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
