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
package ai.djl.integration.tests.training;

import ai.djl.Model;
import ai.djl.basicmodelzoo.basic.Mlp;
import ai.djl.engine.Engine;
import ai.djl.integration.util.TestUtils;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Block;
import ai.djl.nn.Blocks;
import ai.djl.nn.Parameter;
import ai.djl.nn.SequentialBlock;
import ai.djl.nn.core.Linear;
import ai.djl.testing.Assertions;
import ai.djl.testing.TestRequirements;
import ai.djl.training.DefaultTrainingConfig;
import ai.djl.training.EasyTrain;
import ai.djl.training.GradientCollector;
import ai.djl.training.Trainer;
import ai.djl.training.TrainingConfig;
import ai.djl.training.dataset.ArrayDataset;
import ai.djl.training.dataset.Batch;
import ai.djl.training.initializer.Initializer;
import ai.djl.training.listener.EvaluatorTrainingListener;
import ai.djl.training.loss.Loss;
import ai.djl.training.optimizer.Optimizer;
import ai.djl.training.tracker.Tracker;
import ai.djl.translate.Batchifier;
import ai.djl.translate.TranslateException;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.IOException;

public class GradientCollectorIntegrationTest {

    @Test
    public void testAutograd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testZeroGradients() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testClearGradients() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testAccumulateGradients() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    @SuppressWarnings({ "try", "PMD.UseTryWithResources" })
    public void testMultipleGradientCollectors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testFreezeParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testTrain() throws IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
