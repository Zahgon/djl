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
package ai.djl.integration.tests.nn;

import ai.djl.Model;
import ai.djl.integration.util.TestUtils;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.index.NDIndex;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Parameter;
import ai.djl.nn.pooling.Pool;
import ai.djl.training.DefaultTrainingConfig;
import ai.djl.training.Trainer;
import ai.djl.training.TrainingConfig;
import ai.djl.training.initializer.Initializer;
import ai.djl.training.loss.Loss;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PoolingOperationsTest {

    TrainingConfig config = new DefaultTrainingConfig(Loss.l2Loss()).optInitializer(Initializer.ONES, Parameter.Type.WEIGHT);

    @Test
    public void testMaxPool1d() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testMaxPool2d() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testMaxPool3d() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testGlobalMaxPool1d() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testGlobalMaxPool2d() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testGlobalMaxPool3d() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testAvgPool1d() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testAvgPool2d() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testAvgPool3d() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testGlobalAvgPool1d() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testGlobalAvgPool2d() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testGlobalAvgPool3d() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testLpPool1d() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testLpPool2d() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // lpPool3d is not supported in PyTorch engine
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testLpPool3d() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testGlobalLpPool1d() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testGlobalLpPool2d() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testGlobalLpPool3d() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
