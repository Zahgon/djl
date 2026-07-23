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
import ai.djl.ndarray.NDList;
import ai.djl.training.Trainer;
import ai.djl.training.dataset.Batch;
import java.util.Map;

/**
 * {@code TrainingListener} offers an interface that performs some actions when certain events have
 * occurred in the {@link Trainer}.
 *
 * <p>The methods {@link #onEpoch(Trainer) onEpoch}, {@link #onTrainingBatch(Trainer, BatchData)
 * onTrainingBatch}, {@link #onValidationBatch(Trainer, BatchData) onValidationBatch} are called
 * during training. Adding an implementation of the listener to the {@link Trainer} will perform any
 * desired action at those junctures. These could be used for collection metrics, or logging, or any
 * other purpose to enhance the training process.
 *
 * <p>There are many listeners that contain different functionality, and it is often best to combine
 * a number of listeners. We recommend starting with one of our sets of {@link
 * TrainingListener.Defaults}. Then, more listeners can be added afterwards.
 */
public interface TrainingListener {

    /**
     * Listens to the end of an epoch during training.
     *
     * @param trainer the trainer the listener is attached to
     */
    void onEpoch(Trainer trainer);

    /**
     * Listens to the end of training one batch of data during training.
     *
     * @param trainer the trainer the listener is attached to
     * @param batchData the data from the batch
     */
    void onTrainingBatch(Trainer trainer, BatchData batchData);

    /**
     * Listens to the end of validating one batch of data during validation.
     *
     * @param trainer the trainer the listener is attached to
     * @param batchData the data from the batch
     */
    void onValidationBatch(Trainer trainer, BatchData batchData);

    /**
     * Listens to the beginning of training.
     *
     * @param trainer the trainer the listener is attached to
     */
    void onTrainingBegin(Trainer trainer);

    /**
     * Listens to the end of training.
     *
     * @param trainer the trainer the listener is attached to
     */
    void onTrainingEnd(Trainer trainer);

    /**
     * Contains default {@link TrainingListener} sets.
     */
    interface Defaults {

        static TrainingListener[] basic() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static TrainingListener[] logging() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static TrainingListener[] logging(int frequency) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static TrainingListener[] logging(String outputDir) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A class to pass data from the batch into the training listeners.
     */
    class BatchData {

        private Batch batch;

        private Map<Device, NDList> labels;

        private Map<Device, NDList> predictions;

        /**
         * Constructs a new {@link BatchData}.
         *
         * @param batch the original batch
         * @param labels the labels for each device
         * @param predictions the predictions for each device
         */
        public BatchData(Batch batch, Map<Device, NDList> labels, Map<Device, NDList> predictions) {
            this.batch = batch;
            this.labels = labels;
            this.predictions = predictions;
        }

        public Batch getBatch() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Map<Device, NDList> getLabels() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Map<Device, NDList> getPredictions() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
