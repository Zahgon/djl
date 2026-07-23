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
package ai.djl.training.listener;

import ai.djl.Device;
import ai.djl.engine.Engine;
import ai.djl.metric.Metrics;
import ai.djl.training.Trainer;
import ai.djl.training.evaluator.Evaluator;
import ai.djl.training.loss.Loss;
import ai.djl.training.util.ProgressBar;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.ArrayList;
import java.util.List;

/**
 * {@link TrainingListener} that outputs the progress of training each batch and epoch into logs.
 *
 * @see <a href="https://docs.djl.ai/master/docs/development/configure_logging.html">The guide on
 *     DJL logging</a>
 */
public class LoggingTrainingListener implements TrainingListener {

    private static final Logger logger = LoggerFactory.getLogger(LoggingTrainingListener.class);

    private int frequency;

    private int numEpochs;

    private ProgressBar trainingProgressBar;

    private ProgressBar validateProgressBar;

    /**
     * Constructs a {@code LoggingTrainingListener} instance.
     */
    public LoggingTrainingListener() {
    }

    /**
     * Constructs a {@code LoggingTrainingListener} instance with specified steps.
     *
     * <p>Print out logs every {@code frequency} epoch.
     *
     * @param frequency the frequency of epoch to print out
     */
    public LoggingTrainingListener(int frequency) {
        this.frequency = frequency;
    }

    @Override
    public void onEpoch(Trainer trainer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onTrainingBatch(Trainer trainer, BatchData batchData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getTrainingStatus(Trainer trainer, int batchSize) {
        Metrics metrics = trainer.getMetrics();
        if (metrics == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getEvaluatorsStatus(metrics, trainer.getEvaluators(), EvaluatorTrainingListener.TRAIN_PROGRESS, 2));
        if (metrics.hasMetric("train")) {
            float batchTime = metrics.latestMetric("train").getValue().longValue() / 1_000_000_000f;
            sb.append(String.format(", speed: %.2f items/sec", batchSize / batchTime));
        }
        return sb.toString();
    }

    @Override
    public void onValidationBatch(Trainer trainer, BatchData batchData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onTrainingBegin(Trainer trainer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onTrainingEnd(Trainer trainer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getEvaluatorsStatus(Metrics metrics, List<Evaluator> toOutput, String stage, int limit) {
        List<String> metricOutputs = new ArrayList<>(limit + 1);
        int count = 0;
        for (Evaluator evaluator : toOutput) {
            if (++count > limit) {
                metricOutputs.add("...");
                break;
            }
            String metricName = EvaluatorTrainingListener.metricName(evaluator, stage);
            if (metrics.hasMetric(metricName)) {
                float value = metrics.latestMetric(metricName).getValue().floatValue();
                // use .2 precision to avoid new line in progress bar
                String output;
                if (Math.abs(value) < .01 || Math.abs(value) > 9999) {
                    output = String.format("%s: %.2E", evaluator.getName(), value);
                } else if (metricName.startsWith("validate_") && Float.isNaN(value)) {
                    continue;
                } else {
                    output = String.format("%s: %.2f", evaluator.getName(), value);
                }
                metricOutputs.add(output);
            } else {
                metricOutputs.add(String.format("%s: _", evaluator.getName()));
            }
        }
        return String.join(", ", metricOutputs);
    }
}
