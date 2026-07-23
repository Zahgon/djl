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
package ai.djl.timeseries.model.deepar;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.AbstractBlock;
import ai.djl.nn.Block;
import ai.djl.nn.recurrent.LSTM;
import ai.djl.timeseries.block.FeatureEmbedder;
import ai.djl.timeseries.block.MeanScaler;
import ai.djl.timeseries.block.NopScaler;
import ai.djl.timeseries.block.Scaler;
import ai.djl.timeseries.dataset.FieldName;
import ai.djl.timeseries.distribution.output.DistributionOutput;
import ai.djl.timeseries.distribution.output.StudentTOutput;
import ai.djl.timeseries.timefeature.Lag;
import ai.djl.timeseries.timefeature.TimeFeature;
import ai.djl.timeseries.transform.ExpectedNumInstanceSampler;
import ai.djl.timeseries.transform.InstanceSampler;
import ai.djl.timeseries.transform.PredictionSplitSampler;
import ai.djl.timeseries.transform.TimeSeriesTransform;
import ai.djl.timeseries.transform.convert.AsArray;
import ai.djl.timeseries.transform.convert.VstackFeatures;
import ai.djl.timeseries.transform.feature.AddAgeFeature;
import ai.djl.timeseries.transform.feature.AddObservedValuesIndicator;
import ai.djl.timeseries.transform.feature.AddTimeFeature;
import ai.djl.timeseries.transform.field.RemoveFields;
import ai.djl.timeseries.transform.field.SelectField;
import ai.djl.timeseries.transform.field.SetField;
import ai.djl.timeseries.transform.split.InstanceSplit;
import ai.djl.training.ParameterStore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Implements the deepar model.
 *
 * <p>This closely follows the <a
 * href="https://linkinghub.elsevier.com/retrieve/pii/S0169207019301888">Salinas et al. 2020</a> and
 * its <a href="https://github.com/awslabs/gluonts">gluonts</a> implementation.
 */
public abstract class DeepARNetwork extends AbstractBlock {

    private static final String[] TRAIN_INPUT_FIELDS = { FieldName.FEAT_STATIC_CAT.name(), FieldName.FEAT_STATIC_REAL.name(), "PAST_" + FieldName.FEAT_TIME.name(), "PAST_" + FieldName.TARGET.name(), "PAST_" + FieldName.OBSERVED_VALUES.name(), "PAST_" + FieldName.IS_PAD.name(), "FUTURE_" + FieldName.FEAT_TIME.name(), "FUTURE_" + FieldName.TARGET.name(), "FUTURE_" + FieldName.OBSERVED_VALUES.name() };

    private static final String[] PRED_INPUT_FIELDS = { FieldName.FEAT_STATIC_CAT.name(), FieldName.FEAT_STATIC_REAL.name(), "PAST_" + FieldName.FEAT_TIME.name(), "PAST_" + FieldName.TARGET.name(), "PAST_" + FieldName.OBSERVED_VALUES.name(), "FUTURE_" + FieldName.FEAT_TIME.name(), "PAST_" + FieldName.IS_PAD.name() };

    protected String freq;

    protected int historyLength;

    protected int contextLength;

    protected int predictionLength;

    protected boolean useFeatDynamicReal;

    protected boolean useFeatStaticCat;

    protected boolean useFeatStaticReal;

    protected DistributionOutput distrOutput;

    protected List<Integer> cardinality;

    protected List<Integer> embeddingDimension;

    protected List<Integer> lagsSeq;

    protected int numParallelSamples;

    protected FeatureEmbedder embedder;

    protected Block paramProj;

    protected LSTM rnn;

    protected Scaler scaler;

    DeepARNetwork(Builder builder) {
        freq = builder.freq;
        predictionLength = builder.predictionLength;
        contextLength = builder.contextLength != 0 ? builder.contextLength : predictionLength;
        distrOutput = builder.distrOutput;
        cardinality = builder.cardinality;
        useFeatStaticReal = builder.useFeatStaticReal;
        useFeatDynamicReal = builder.useFeatDynamicReal;
        useFeatStaticCat = builder.useFeatStaticCat;
        numParallelSamples = builder.numParallelSamples;
        paramProj = addChildBlock("param_proj", distrOutput.getArgsProj());
        if (builder.embeddingDimension != null || builder.cardinality == null) {
            embeddingDimension = builder.embeddingDimension;
        } else {
            embeddingDimension = new ArrayList<>();
            for (int cat : cardinality) {
                embeddingDimension.add(Math.min(50, (cat + 1) / 2));
            }
        }
        lagsSeq = builder.lagsSeq == null ? Lag.getLagsForFreq(builder.freq) : builder.lagsSeq;
        historyLength = contextLength + lagsSeq.stream().max(Comparator.naturalOrder()).get();
        embedder = addChildBlock("feature_embedder", FeatureEmbedder.builder().setCardinalities(cardinality).setEmbeddingDims(embeddingDimension).build());
        if (builder.scaling) {
            scaler = addChildBlock("scaler", MeanScaler.builder().setDim(1).optKeepDim(true).optMinimumScale(1e-10f).build());
        } else {
            scaler = addChildBlock("scaler", NopScaler.builder().setDim(1).optKeepDim(true).build());
        }
        rnn = addChildBlock("rnn_lstm", LSTM.builder().setNumLayers(builder.numLayers).setStateSize(builder.hiddenSize).optDropRate(builder.dropRate).optBatchFirst(true).optReturnState(true).build());
    }

    @Override
    protected void initializeChildBlocks(NDManager manager, DataType dataType, Shape... inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected NDList unrollLaggedRnn(ParameterStore ps, NDList inputs, boolean training) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected NDArray laggedSequenceValues(List<Integer> indices, NDArray priorSequence, NDArray sequence) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getContextLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getHistoryLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<TimeSeriesTransform> createTrainingTransformation(NDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<TimeSeriesTransform> createPredictionTransformation(NDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<TimeSeriesTransform> createTransformation(NDManager manager) {
        List<TimeSeriesTransform> transformation = new ArrayList<>();
        List<FieldName> removeFieldNames = new ArrayList<>();
        removeFieldNames.add(FieldName.FEAT_DYNAMIC_CAT);
        if (!useFeatStaticReal) {
            removeFieldNames.add(FieldName.FEAT_STATIC_REAL);
        }
        if (!useFeatDynamicReal) {
            removeFieldNames.add(FieldName.FEAT_DYNAMIC_REAL);
        }
        transformation.add(new RemoveFields(removeFieldNames));
        if (!useFeatStaticCat) {
            transformation.add(new SetField(FieldName.FEAT_STATIC_CAT, manager.zeros(new Shape(1))));
        }
        if (!useFeatDynamicReal) {
            transformation.add(new SetField(FieldName.FEAT_STATIC_REAL, manager.zeros(new Shape(1))));
        }
        transformation.add(new AsArray(FieldName.FEAT_STATIC_CAT, 1, DataType.INT32));
        transformation.add(new AsArray(FieldName.FEAT_STATIC_REAL, 1));
        transformation.add(new AddObservedValuesIndicator(FieldName.TARGET, FieldName.OBSERVED_VALUES));
        transformation.add(new AddTimeFeature(FieldName.START, FieldName.TARGET, FieldName.FEAT_TIME, TimeFeature.timeFeaturesFromFreqStr(freq), predictionLength, freq));
        transformation.add(new AddAgeFeature(FieldName.TARGET, FieldName.FEAT_AGE, predictionLength, true));
        FieldName[] inputFields;
        if (!useFeatDynamicReal) {
            inputFields = new FieldName[] { FieldName.FEAT_TIME, FieldName.FEAT_AGE };
        } else {
            inputFields = new FieldName[] { FieldName.FEAT_TIME, FieldName.FEAT_AGE, FieldName.FEAT_DYNAMIC_REAL };
        }
        transformation.add(new VstackFeatures(FieldName.FEAT_TIME, inputFields));
        return transformation;
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder to construct a {@code DeepARTrainingNetwork} or {@code DeepARPredictionNetwork}.
     * type of {@link ai.djl.nn.Block}.
     */
    public static final class Builder {

        private String freq;

        private int contextLength;

        private int predictionLength;

        private int numParallelSamples = 100;

        private int numLayers = 2;

        private int hiddenSize = 40;

        private float dropRate = 0.1f;

        private boolean useFeatDynamicReal;

        private boolean useFeatStaticCat;

        private boolean useFeatStaticReal;

        private boolean scaling = true;

        private DistributionOutput distrOutput = new StudentTOutput();

        private List<Integer> cardinality;

        private List<Integer> embeddingDimension;

        private List<Integer> lagsSeq;

        public Builder setFreq(String freq) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setPredictionLength(int predictionLength) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setCardinality(List<Integer> cardinality) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optDistrOutput(DistributionOutput distrOutput) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optContextLength(int contextLength) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optNumParallelSamples(int numParallelSamples) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optNumLayers(int numLayers) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optHiddenSize(int hiddenSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optDropRate(float dropRate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optEmbeddingDimension(List<Integer> embeddingDimension) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optLagsSeq(List<Integer> lagsSeq) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optUseFeatDynamicReal(boolean useFeatDynamicReal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optUseFeatStaticCat(boolean useFeatStaticCat) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optUseFeatStaticReal(boolean useFeatStaticReal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DeepARTrainingNetwork buildTrainingNetwork() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DeepARPredictionNetwork buildPredictionNetwork() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
