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
import ai.djl.metric.Metrics;
import ai.djl.ndarray.NDList;
import ai.djl.training.Trainer;
import ai.djl.training.evaluator.Evaluator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * {@link TrainingListener} that records evaluator results.
 *
 * <p>Results are recorded for the following stages:
 *
 * <ul>
 *   <li>{@link #TRAIN_EPOCH} - This accumulates for the whole epoch and is recorded to a metric at
 *       the end of the epoch
 *   <li>{@link #TRAIN_PROGRESS} - This accumulates for {@link #progressUpdateFrequency} batches and
 *       is recorded to a metric at the end
 *   <li>{@link #TRAIN_ALL} - This does not accumulates and records every training batch to a metric
 *   <li>{@link #VALIDATE_EPOCH} - This accumulates for the whole validation epoch and is recorded
 *       to a metric at the end of the epoch
 * </ul>
 *
 * <p>The training and validation evaluators are saved as metrics with names that can be found using
 * {@link EvaluatorTrainingListener#metricName(Evaluator, String)}. The validation evaluators are
 * also saved as model properties with the evaluator name.
 */
public class EvaluatorTrainingListener extends TrainingListenerAdapter {

    public static final String TRAIN_EPOCH = "train/epoch";

    public static final String TRAIN_PROGRESS = "train/progress";

    public static final String TRAIN_ALL = "train/all";

    public static final String VALIDATE_EPOCH = "validate/epoch";

    private int progressUpdateFrequency;

    private int progressCounter;

    private Map<String, Float> latestEvaluations;

    /**
     * Constructs an {@link EvaluatorTrainingListener} that updates the training progress the
     * default frequency.
     *
     * <p>Current default frequency is every 5 batches.
     */
    public EvaluatorTrainingListener() {
        this(5);
    }

    /**
     * Constructs an {@link EvaluatorTrainingListener} that updates the training progress the given
     * frequency.
     *
     * @param progressUpdateFrequency the number of batches to accumulate an evaluator before it is
     *     stable enough to output
     */
    public EvaluatorTrainingListener(int progressUpdateFrequency) {
        this.progressUpdateFrequency = progressUpdateFrequency;
        progressCounter = 0;
        latestEvaluations = new ConcurrentHashMap<>();
    }

    @Override
    public void onEpoch(Trainer trainer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onTrainingBatch(Trainer trainer, BatchData batchData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onValidationBatch(Trainer trainer, BatchData batchData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void updateEvaluators(Trainer trainer, BatchData batchData, String[] accumulators) {
        for (Evaluator evaluator : trainer.getEvaluators()) {
            for (Device device : batchData.getLabels().keySet()) {
                NDList labels = batchData.getLabels().get(device);
                NDList predictions = batchData.getPredictions().get(device);
                evaluator.updateAccumulators(accumulators, labels, predictions);
            }
        }
    }

    @Override
    public void onTrainingBegin(Trainer trainer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String metricName(Evaluator evaluator, String stage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Float> getLatestEvaluations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
