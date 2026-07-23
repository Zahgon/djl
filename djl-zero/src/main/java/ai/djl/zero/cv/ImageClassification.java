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
package ai.djl.zero.cv;

import ai.djl.Application.CV;
import ai.djl.MalformedModelException;
import ai.djl.Model;
import ai.djl.basicdataset.cv.classification.ImageClassificationDataset;
import ai.djl.basicdataset.cv.classification.ImageNet;
import ai.djl.basicdataset.cv.classification.Mnist;
import ai.djl.basicmodelzoo.cv.classification.MobileNetV2;
import ai.djl.basicmodelzoo.cv.classification.ResNetV1;
import ai.djl.modality.Classifications;
import ai.djl.modality.cv.Image;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Block;
import ai.djl.repository.zoo.Criteria;
import ai.djl.repository.zoo.ModelNotFoundException;
import ai.djl.repository.zoo.ZooModel;
import ai.djl.training.DefaultTrainingConfig;
import ai.djl.training.EasyTrain;
import ai.djl.training.Trainer;
import ai.djl.training.TrainingConfig;
import ai.djl.training.dataset.Dataset;
import ai.djl.training.evaluator.Accuracy;
import ai.djl.training.listener.TrainingListener;
import ai.djl.training.loss.Loss;
import ai.djl.translate.TranslateException;
import ai.djl.translate.Translator;
import ai.djl.zero.Performance;
import ai.djl.zero.RequireZoo;
import java.io.IOException;
import java.util.List;

/**
 * ImageClassification takes an image and classifies the main subject of the image.
 */
public final class ImageClassification {

    private ImageClassification() {
    }

    public static <I> ZooModel<I, Classifications> pretrained(Class<I> input, Classes classes, Performance performance) throws MalformedModelException, ModelNotFoundException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ZooModel<Image, Classifications> train(ImageClassificationDataset dataset, Performance performance) throws IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The possible classes to classify the images into.
     *
     * <p>The classes available depends on the data that the model was trained with.
     */
    public enum Classes {

        /**
         * Imagenet is a standard dataset of 1000 diverse classes.
         *
         * <p>The dataset can be found at {@link ImageNet}. You can <a
         * href="https://djl-ai.s3.amazonaws.com/mlrepo/model/cv/image_classification/ai/djl/mxnet/synset.txt">view
         * the list of classes here</a>.
         */
        IMAGENET,
        /**
         * Classify images of the digits 0-9.
         *
         * <p>This contains models trained using the {@link Mnist} dataset.
         */
        DIGITS
    }
}
