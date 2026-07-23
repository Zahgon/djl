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
package ai.djl.integration.tests.model_zoo.classification;

import ai.djl.Application;
import ai.djl.MalformedModelException;
import ai.djl.Model;
import ai.djl.basicmodelzoo.BasicModelZoo;
import ai.djl.basicmodelzoo.cv.classification.ResNetV1;
import ai.djl.inference.Predictor;
import ai.djl.integration.util.TestUtils;
import ai.djl.modality.Classifications;
import ai.djl.modality.cv.Image;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Block;
import ai.djl.nn.Parameter;
import ai.djl.repository.zoo.Criteria;
import ai.djl.repository.zoo.ModelNotFoundException;
import ai.djl.repository.zoo.ZooModel;
import ai.djl.testing.Assertions;
import ai.djl.training.DefaultTrainingConfig;
import ai.djl.training.EasyTrain;
import ai.djl.training.Trainer;
import ai.djl.training.TrainingConfig;
import ai.djl.training.dataset.Batch;
import ai.djl.training.initializer.Initializer;
import ai.djl.training.loss.Loss;
import ai.djl.translate.Batchifier;
import ai.djl.translate.NoopTranslator;
import ai.djl.translate.TranslateException;
import ai.djl.util.PairList;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

public class ResnetTest {

    @Test
    public void testTrain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testWithIntermediate() throws TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testLoadPredict() throws IOException, ModelNotFoundException, TranslateException, MalformedModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testLoadTrain() throws IOException, ModelNotFoundException, MalformedModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ZooModel<Image, Classifications> getModel() throws IOException, ModelNotFoundException, MalformedModelException {
        // Resnet50-cifar10 model only available in MXNet
        TestUtils.requiresEngine("MXNet");
        Criteria<Image, Classifications> criteria = Criteria.builder().optApplication(Application.CV.IMAGE_CLASSIFICATION).setTypes(Image.class, Classifications.class).optGroupId(BasicModelZoo.GROUP_ID).optArtifactId("resnet").optFilter("layers", "50").optFilter("dataset", "cifar10").build();
        return criteria.loadModel();
    }
}
