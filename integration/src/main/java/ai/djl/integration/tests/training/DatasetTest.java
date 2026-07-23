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
import ai.djl.basicdataset.cv.classification.Cifar10;
import ai.djl.integration.util.TestUtils;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Blocks;
import ai.djl.nn.Parameter;
import ai.djl.training.DefaultTrainingConfig;
import ai.djl.training.Trainer;
import ai.djl.training.TrainingConfig;
import ai.djl.training.dataset.ArrayDataset;
import ai.djl.training.dataset.Batch;
import ai.djl.training.dataset.BatchSampler;
import ai.djl.training.dataset.Dataset;
import ai.djl.training.dataset.RandomAccessDataset;
import ai.djl.training.dataset.RandomSampler;
import ai.djl.training.dataset.SequenceSampler;
import ai.djl.training.initializer.Initializer;
import ai.djl.training.loss.Loss;
import ai.djl.translate.TranslateException;
import ai.djl.util.Pair;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

public class DatasetTest {

    @Test
    public void testSequenceSampler() throws IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testRandomSampler() throws IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testBatchSampler() throws IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testArrayDataset() throws IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testMultithreading() throws IOException, InterruptedException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testDatasetToArray() throws IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private DefaultTrainingConfig config() {
        return new DefaultTrainingConfig(Loss.l2Loss()).optInitializer(Initializer.ONES, Parameter.Type.WEIGHT);
    }
}
