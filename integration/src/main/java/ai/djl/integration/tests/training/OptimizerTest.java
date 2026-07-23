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

import ai.djl.Device;
import ai.djl.Model;
import ai.djl.integration.util.TestUtils;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Block;
import ai.djl.nn.Parameter;
import ai.djl.nn.core.Linear;
import ai.djl.testing.Assertions;
import ai.djl.training.DefaultTrainingConfig;
import ai.djl.training.EasyTrain;
import ai.djl.training.Trainer;
import ai.djl.training.TrainingConfig;
import ai.djl.training.dataset.Batch;
import ai.djl.training.initializer.Initializer;
import ai.djl.training.loss.Loss;
import ai.djl.training.optimizer.Optimizer;
import ai.djl.training.tracker.Tracker;
import ai.djl.translate.Batchifier;
import org.testng.annotations.Test;

public class OptimizerTest {

    private static final int BATCH_SIZE = 10;

    private static final int CHANNELS = 10;

    @Test
    public void testSgd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testSgdWithMomentum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testNag() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testAdam() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testAdamW() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testAdagrad() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testRMSProp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testRMSPropAlex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testAdadelta() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private NDArray runOptimizer(NDManager manager, Trainer trainer, Block block, int batchSize) {
        NDArray data = manager.ones(new Shape(batchSize, CHANNELS)).mul(2);
        NDArray label = data.mul(2);
        Batch batch = new Batch(manager.newSubManager(), new NDList(data), new NDList(label), batchSize, Batchifier.STACK, Batchifier.STACK, 0, 0);
        EasyTrain.trainBatch(trainer, batch);
        trainer.step();
        return NDArrays.stack(new NDList(block.getParameters().stream().map(paramPair -> paramPair.getValue().getArray().mean()).toArray(NDArray[]::new)));
    }
}
