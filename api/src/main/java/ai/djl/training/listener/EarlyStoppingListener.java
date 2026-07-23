/*
 * Copyright 2023 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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

import ai.djl.training.Trainer;
import ai.djl.training.TrainingResult;
import java.time.Duration;

/**
 * Listener that allows the training to be stopped early if the validation loss is not improving, or
 * if time has expired. <br>
 *
 * <p>Usage: Add this listener to the training config, and add it as the last one.
 *
 * <pre>
 *  new DefaultTrainingConfig(...)
 *        .addTrainingListeners(EarlyStoppingListener.builder()
 *                .setEpochPatience(1)
 *                .setEarlyStopPctImprovement(1)
 *                .setMaxDuration(Duration.ofMinutes(42))
 *                .setMinEpochs(1)
 *                .build()
 *        );
 * </pre>
 *
 * <p>Then surround the fit with a try catch that catches the {@link
 * EarlyStoppingListener.EarlyStoppedException}. <br>
 * Example:
 *
 * <pre>
 * try {
 *   EasyTrain.fit(trainer, 5, trainDataset, testDataset);
 * } catch (EarlyStoppingListener.EarlyStoppedException e) {
 *   // handle early stopping
 *   log.info("Stopped early at epoch {} because: {}", e.getEpoch(), e.getMessage());
 * }
 * </pre>
 *
 * <br>
 * Note: Ensure that Metrics are set on the trainer.
 */
public final class EarlyStoppingListener implements TrainingListener {

    private final double objectiveSuccess;

    private final int minEpochs;

    private final long maxMillis;

    private final double earlyStopPctImprovement;

    private final int epochPatience;

    private long startTimeMills;

    private double prevMetricValue;

    private int numberOfEpochsWithoutImprovements;

    private final String monitoredMetric;

    private EarlyStoppingListener(double objectiveSuccess, int minEpochs, long maxMillis, double earlyStopPctImprovement, int earlyStopPatience, String monitoredMetric) {
        this.objectiveSuccess = objectiveSuccess;
        this.minEpochs = minEpochs;
        this.maxMillis = maxMillis;
        this.earlyStopPctImprovement = earlyStopPctImprovement;
        this.epochPatience = earlyStopPatience;
        this.monitoredMetric = monitoredMetric;
    }

    @Override
    public void onEpoch(Trainer trainer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("PMD.UnnecessaryBoxing")
    private double getMetric(TrainingResult trainingResult) {
        if ("validateLoss".equals(monitoredMetric)) {
            Float vLoss = trainingResult.getValidateLoss();
            return vLoss != null ? vLoss.doubleValue() : Double.NaN;
        } else if ("trainLoss".equals(monitoredMetric)) {
            Float tLoss = trainingResult.getTrainLoss();
            return tLoss != null ? tLoss.doubleValue() : Double.NaN;
        } else {
            Float val = trainingResult.getEvaluations().get(monitoredMetric);
            return val != null ? val.doubleValue() : Double.NaN;
        }
    }

    @Override
    public void onTrainingBatch(Trainer trainer, BatchData batchData) {
        throw new UnsupportedOperationException("STUB: not implemented");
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

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A builder for a {@link EarlyStoppingListener}.
     */
    public static final class Builder {

        private final double objectiveSuccess;

        private int minEpochs;

        private long maxMillis;

        private double earlyStopPctImprovement;

        private int epochPatience;

        private String monitoredMetric;

        /**
         * Constructs a {@link Builder} with default values.
         */
        public Builder() {
            this.objectiveSuccess = 0;
            this.minEpochs = 0;
            this.maxMillis = Long.MAX_VALUE;
            this.earlyStopPctImprovement = 0;
            this.epochPatience = 0;
            this.monitoredMetric = "validateLoss";
        }

        public Builder optMinEpochs(int minEpochs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optMaxDuration(Duration duration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optMaxMillis(int maxMillis) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optEarlyStopPctImprovement(double earlyStopPctImprovement) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optEpochPatience(int epochPatience) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optMonitoredMetric(String metricName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public EarlyStoppingListener build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Thrown when training is stopped early, the message will contain the reason why it is stopped
     * early.
     */
    public static class EarlyStoppedException extends RuntimeException {

        private static final long serialVersionUID = 1L;

        private final int stopEpoch;

        /**
         * Constructs an {@link EarlyStoppedException} with the specified message and epoch.
         *
         * @param stopEpoch the epoch at which training was stopped early
         * @param message the message/reason why training was stopped early
         */
        public EarlyStoppedException(int stopEpoch, String message) {
            super(message);
            this.stopEpoch = stopEpoch;
        }

        public int getStopEpoch() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
