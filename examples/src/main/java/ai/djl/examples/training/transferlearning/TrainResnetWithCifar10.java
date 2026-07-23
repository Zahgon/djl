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
package ai.djl.examples.training.transferlearning;

import ai.djl.Model;
import ai.djl.ModelException;
import ai.djl.basicdataset.cv.classification.Cifar10;
import ai.djl.basicmodelzoo.cv.classification.ResNetV1;
import ai.djl.examples.training.util.Arguments;
import ai.djl.inference.Predictor;
import ai.djl.metric.Metrics;
import ai.djl.modality.Classifications;
import ai.djl.modality.cv.Image;
import ai.djl.modality.cv.ImageFactory;
import ai.djl.modality.cv.transform.Normalize;
import ai.djl.modality.cv.transform.ToTensor;
import ai.djl.modality.cv.translator.ImageClassificationTranslator;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Block;
import ai.djl.nn.BlockFactory;
import ai.djl.repository.zoo.Criteria;
import ai.djl.repository.zoo.ZooModel;
import ai.djl.training.DefaultTrainingConfig;
import ai.djl.training.EasyTrain;
import ai.djl.training.Trainer;
import ai.djl.training.TrainingResult;
import ai.djl.training.dataset.Dataset;
import ai.djl.training.dataset.RandomAccessDataset;
import ai.djl.training.evaluator.Accuracy;
import ai.djl.training.listener.TrainingListener;
import ai.djl.training.loss.Loss;
import ai.djl.training.util.ProgressBar;
import ai.djl.translate.Pipeline;
import ai.djl.translate.TranslateException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * An example of training an image classification (ResNet for Cifar10) model.
 *
 * <p>See this <a
 * href="https://github.com/deepjavalibrary/djl/blob/master/examples/docs/train_cifar10_resnet.md">doc</a>
 * for information about this example.
 */
public final class TrainResnetWithCifar10 {

    private static final Logger logger = LoggerFactory.getLogger(TrainResnetWithCifar10.class);

    private TrainResnetWithCifar10() {
    }

    public static void main(String[] args) throws ModelException, IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TrainingResult runExample(String[] args) throws IOException, ModelException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Model getModel(Arguments arguments) throws IOException, ModelException {
        boolean preTrained = arguments.isPreTrained();
        Criteria.Builder<Image, Classifications> builder = Criteria.builder().setTypes(Image.class, Classifications.class).optEngine(arguments.getEngine()).optProgress(new ProgressBar());
        // imperative resnet50
        if (preTrained) {
            builder.optModelUrls("djl://ai.djl.zoo/resnet/0.0.2/resnetv1");
            // load pre-trained imperative ResNet50 from DJL model zoo
            return builder.build().loadModel();
        } else {
            // construct new ResNet50 without pre-trained weights
            Model model = Model.newInstance("resnetv1", arguments.getEngine());
            Block resNet50 = ResNetV1.builder().setImageShape(new Shape(3, 32, 32)).setNumLayers(50).setOutSize(10).build();
            model.setBlock(resNet50);
            return model;
        }
    }

    static Classifications testSaveParameters(Path path, Arguments arguments) throws IOException, ModelException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static DefaultTrainingConfig setupTrainingConfig(Arguments arguments) {
        return new DefaultTrainingConfig(Loss.softmaxCrossEntropyLoss()).addEvaluator(new Accuracy()).optDevices(arguments.getMaxGpus()).addTrainingListeners(TrainingListener.Defaults.logging(arguments.getOutputDir()));
    }

    private static RandomAccessDataset getDataset(Dataset.Usage usage, Arguments arguments) throws IOException {
        Pipeline pipeline = new Pipeline(new ToTensor(), new Normalize(Cifar10.NORMALIZE_MEAN, Cifar10.NORMALIZE_STD));
        Cifar10 cifar10 = Cifar10.builder().optUsage(usage).optManager(NDManager.newBaseManager(arguments.getEngine())).setSampling(arguments.getBatchSize(), true).optLimit(arguments.getLimit()).optPipeline(pipeline).build();
        cifar10.prepare(new ProgressBar());
        return cifar10;
    }
}
