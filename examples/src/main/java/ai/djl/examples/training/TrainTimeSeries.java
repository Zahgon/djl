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
package ai.djl.examples.training;

import ai.djl.Model;
import ai.djl.ModelException;
import ai.djl.basicdataset.BasicDatasets;
import ai.djl.basicdataset.tabular.utils.Feature;
import ai.djl.examples.inference.timeseries.M5ForecastingDeepAR;
import ai.djl.examples.training.util.Arguments;
import ai.djl.inference.Predictor;
import ai.djl.metric.Metrics;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Parameter;
import ai.djl.timeseries.Forecast;
import ai.djl.timeseries.TimeSeriesData;
import ai.djl.timeseries.dataset.FieldName;
import ai.djl.timeseries.dataset.M5Forecast;
import ai.djl.timeseries.dataset.TimeFeaturizers;
import ai.djl.timeseries.distribution.DistributionLoss;
import ai.djl.timeseries.distribution.output.DistributionOutput;
import ai.djl.timeseries.distribution.output.NegativeBinomialOutput;
import ai.djl.timeseries.evaluator.Rmsse;
import ai.djl.timeseries.model.deepar.DeepARNetwork;
import ai.djl.timeseries.timefeature.TimeFeature;
import ai.djl.timeseries.transform.TimeSeriesTransform;
import ai.djl.timeseries.translator.DeepARTranslator;
import ai.djl.training.DefaultTrainingConfig;
import ai.djl.training.EasyTrain;
import ai.djl.training.Trainer;
import ai.djl.training.TrainingResult;
import ai.djl.training.dataset.Batch;
import ai.djl.training.dataset.Dataset;
import ai.djl.training.initializer.XavierInitializer;
import ai.djl.training.listener.SaveModelTrainingListener;
import ai.djl.training.listener.TrainingListener;
import ai.djl.training.util.ProgressBar;
import ai.djl.translate.TranslateException;
import ai.djl.util.Progress;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * An example of training a deepar timeseries model.
 */
public final class TrainTimeSeries {

    private static final Logger logger = LoggerFactory.getLogger(TrainTimeSeries.class);

    private static String freq = "W";

    private static int predictionLength = 4;

    private static LocalDateTime startTime = LocalDateTime.parse("2011-01-29T00:00");

    private TrainTimeSeries() {
    }

    public static void main(String[] args) throws IOException, TranslateException, ModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TrainingResult runExample(String[] args) throws IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, Float> predict(String outputDir) throws IOException, TranslateException, ModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static DefaultTrainingConfig setupTrainingConfig(Arguments arguments, DistributionOutput distributionOutput) {
        String outputDir = arguments.getOutputDir();
        SaveModelTrainingListener listener = new SaveModelTrainingListener(outputDir);
        listener.setSaveModelCallback(trainer -> {
            TrainingResult result = trainer.getTrainingResult();
            Model model = trainer.getModel();
            float rmsse = result.getValidateEvaluation("RMSSE");
            model.setProperty("RMSSE", String.format("%.5f", rmsse));
            model.setProperty("Loss", String.format("%.5f", result.getValidateLoss()));
        });
        return new DefaultTrainingConfig(new DistributionLoss("Loss", distributionOutput)).addEvaluator(new Rmsse(distributionOutput)).optDevices(arguments.getMaxGpus()).optInitializer(new XavierInitializer(), Parameter.Type.WEIGHT).addTrainingListeners(TrainingListener.Defaults.logging(outputDir)).addTrainingListeners(listener);
    }

    /**
     * Create the deepar model with specified distribution output.
     *
     * @param distributionOutput the distribution output
     * @param training if training create trainingNetwork else predictionNetwork
     * @return deepar model
     */
    private static DeepARNetwork getDeepARModel(DistributionOutput distributionOutput, boolean training) {
        // here is feat_static_cat's cardinality which depend on your dataset
        List<Integer> cardinality = new ArrayList<>();
        cardinality.add(3);
        cardinality.add(10);
        cardinality.add(3);
        cardinality.add(7);
        cardinality.add(3049);
        DeepARNetwork.Builder builder = DeepARNetwork.builder().setCardinality(cardinality).setFreq(freq).setPredictionLength(predictionLength).optDistrOutput(distributionOutput).optContextLength(8).optUseFeatStaticCat(true);
        return training ? builder.buildTrainingNetwork() : builder.buildPredictionNetwork();
    }

    private static M5Forecast getDataset(List<TimeSeriesTransform> transformation, int contextLength, Dataset.Usage usage) throws IOException {
        // In order to create a TimeSeriesDataset, you must specify the transformation of the data
        // preprocessing
        M5Forecast.Builder builder = M5Forecast.builder().optUsage(usage).optRepository(BasicDatasets.REPOSITORY).optGroupId(BasicDatasets.GROUP_ID).optArtifactId("m5forecast-unittest").setTransformation(transformation).setContextLength(contextLength).setSampling(32, usage == Dataset.Usage.TRAIN);
        int maxWeek = usage == Dataset.Usage.TRAIN ? 273 : 277;
        for (int i = 1; i <= maxWeek; i++) {
            builder.addFeature("w_" + i, FieldName.TARGET);
        }
        M5Forecast m5Forecast = builder.addFeature("state_id", FieldName.FEAT_STATIC_CAT).addFeature("store_id", FieldName.FEAT_STATIC_CAT).addFeature("cat_id", FieldName.FEAT_STATIC_CAT).addFeature("dept_id", FieldName.FEAT_STATIC_CAT).addFeature("item_id", FieldName.FEAT_STATIC_CAT).addFieldFeature(FieldName.START, new Feature("date", TimeFeaturizers.getConstantTimeFeaturizer(startTime))).build();
        m5Forecast.prepare(new ProgressBar());
        return m5Forecast;
    }
}
