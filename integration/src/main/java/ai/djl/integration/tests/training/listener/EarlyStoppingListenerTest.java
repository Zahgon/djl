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
package ai.djl.integration.tests.training.listener;

import ai.djl.Model;
import ai.djl.basicdataset.cv.classification.Mnist;
import ai.djl.basicmodelzoo.basic.Mlp;
import ai.djl.integration.util.TestUtils;
import ai.djl.metric.Metrics;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Activation;
import ai.djl.training.DefaultTrainingConfig;
import ai.djl.training.EasyTrain;
import ai.djl.training.Trainer;
import ai.djl.training.TrainingResult;
import ai.djl.training.dataset.Dataset;
import ai.djl.training.listener.EarlyStoppingListener;
import ai.djl.training.listener.TrainingListener;
import ai.djl.training.loss.Loss;
import ai.djl.training.optimizer.Optimizer;
import ai.djl.training.tracker.Tracker;
import ai.djl.translate.TranslateException;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import java.io.IOException;
import java.time.Duration;

public class EarlyStoppingListenerTest {

    private final Optimizer sgd = Optimizer.sgd().setLearningRateTracker(Tracker.fixed(0.1f)).build();

    private NDManager manager;

    private Mnist testMnistDataset;

    private Mnist trainMnistDataset;

    @BeforeTest
    public void setUp() throws IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @AfterTest
    public void closeResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testEarlyStoppingStopsOnEpoch2() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testEarlyStoppingStopsOnEpoch3AsMinEpochsIs3() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testEarlyStoppingStopsOnEpoch1AsMaxDurationIs1ms() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
