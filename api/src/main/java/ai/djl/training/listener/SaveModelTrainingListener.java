/*
 * Copyright 2020 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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

import ai.djl.Model;
import ai.djl.training.Trainer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.function.Consumer;

/**
 * A {@link TrainingListener} that saves a model and can save checkpoints.
 */
public class SaveModelTrainingListener extends TrainingListenerAdapter {

    private static final Logger logger = LoggerFactory.getLogger(SaveModelTrainingListener.class);

    private String outputDir;

    private String overrideModelName;

    private Consumer<Trainer> onSaveModel;

    private int checkpoint;

    private int epoch;

    /**
     * Constructs a {@link SaveModelTrainingListener} using the model's name.
     *
     * @param outputDir the directory to output the checkpointed models in
     */
    public SaveModelTrainingListener(String outputDir) {
        this(outputDir, null, -1);
    }

    /**
     * Constructs a {@link SaveModelTrainingListener}.
     *
     * @param overrideModelName an override model name to save checkpoints with
     * @param outputDir the directory to output the checkpointed models in
     */
    public SaveModelTrainingListener(String outputDir, String overrideModelName) {
        this(outputDir, overrideModelName, -1);
    }

    /**
     * Constructs a {@link SaveModelTrainingListener}.
     *
     * @param overrideModelName an override model name to save checkpoints with
     * @param outputDir the directory to output the checkpointed models in
     * @param checkpoint adds a checkpoint every n epochs
     */
    public SaveModelTrainingListener(String outputDir, String overrideModelName, int checkpoint) {
        this.outputDir = outputDir;
        this.checkpoint = checkpoint;
        if (outputDir == null) {
            throw new IllegalArgumentException("Can not save checkpoint without specifying an output directory");
        }
        this.overrideModelName = overrideModelName;
    }

    @Override
    public void onEpoch(Trainer trainer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onTrainingEnd(Trainer trainer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOverrideModelName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOverrideModelName(String overrideModelName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCheckpoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCheckpoint(int checkpoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSaveModelCallback(Consumer<Trainer> onSaveModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void saveModel(Trainer trainer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
