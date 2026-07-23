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
package ai.djl.examples.training;

import ai.djl.Model;
import ai.djl.basicdataset.cv.classification.Mnist;
import ai.djl.basicmodelzoo.basic.Mlp;
import ai.djl.examples.training.util.Arguments;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Block;
import ai.djl.training.DefaultTrainingConfig;
import ai.djl.training.TrainingConfig;
import ai.djl.training.TrainingResult;
import ai.djl.training.dataset.Dataset.Usage;
import ai.djl.training.dataset.RandomAccessDataset;
import ai.djl.training.evaluator.Accuracy;
import ai.djl.training.hyperparameter.EasyHpo;
import ai.djl.training.hyperparameter.param.HpInt;
import ai.djl.training.hyperparameter.param.HpSet;
import ai.djl.training.listener.SaveModelTrainingListener;
import ai.djl.training.listener.TrainingListener;
import ai.djl.training.loss.Loss;
import ai.djl.training.util.ProgressBar;
import ai.djl.translate.TranslateException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Arrays;

public final class TrainWithHpo {

    private static final Logger logger = LoggerFactory.getLogger(TrainWithHpo.class);

    private TrainWithHpo() {
    }

    public static void main(String[] args) throws IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TrainingResult runExample(String[] args) throws IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class Train extends EasyHpo {

        Arguments arguments;

        public Train(Arguments arguments) {
            this.arguments = arguments;
        }

        @Override
        protected TrainingConfig setupTrainingConfig(HpSet hpVals) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected HpSet setupHyperParams() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected RandomAccessDataset getDataset(Usage usage) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Model buildModel(HpSet hpVals) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Shape inputShape(HpSet hpVals) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected int numEpochs(HpSet hpVals) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected int numHyperParameterTests() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected void saveModel(Model model, TrainingResult result) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
