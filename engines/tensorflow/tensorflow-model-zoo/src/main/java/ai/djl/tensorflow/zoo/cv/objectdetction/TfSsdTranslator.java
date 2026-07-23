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
package ai.djl.tensorflow.zoo.cv.objectdetction;

import ai.djl.modality.cv.Image;
import ai.djl.modality.cv.output.BoundingBox;
import ai.djl.modality.cv.output.DetectedObjects;
import ai.djl.modality.cv.output.Rectangle;
import ai.djl.modality.cv.translator.ObjectDetectionTranslator;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.translate.ArgumentsUtil;
import ai.djl.translate.TranslatorContext;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * A {@link TfSsdTranslator} that post-process the {@link NDArray} into {@link DetectedObjects} with
 * boundaries. Reference implementation: <a
 * href="https://tfhub.dev/google/openimages_v4/ssd/mobilenet_v2/1">SSD</a>.
 */
public class TfSsdTranslator extends ObjectDetectionTranslator {

    private int maxBoxes;

    private String numDetectionsOutputName;

    private String boundingBoxOutputName;

    private String scoresOutputName;

    private String classLabelOutputName;

    /**
     * Creates the SSD translator from the given builder.
     *
     * @param builder the builder for the translator
     */
    protected TfSsdTranslator(Builder builder) {
        super(builder);
        this.maxBoxes = builder.maxBoxes;
        this.numDetectionsOutputName = builder.numDetectionsOutputName;
        this.boundingBoxOutputName = builder.boundingBoxOutputName;
        this.scoresOutputName = builder.scoresOutputName;
        this.classLabelOutputName = builder.classLabelOutputName;
    }

    @Override
    public NDList processInput(TranslatorContext ctx, Image input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DetectedObjects processOutput(TranslatorContext ctx, NDList list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder(Map<String, ?> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder for TensorFlow SSD translator.
     */
    public static class Builder extends ObjectDetectionBuilder<Builder> {

        int maxBoxes = 10;

        String numDetectionsOutputName = "num_detections";

        String boundingBoxOutputName = "detection_boxes";

        String scoresOutputName = "detection_scores";

        String classLabelOutputName = "detection_class_labels";

        public Builder optNumDetectionsOutputName(String numDetectionsOutputName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optBoundingBoxOutputName(String boundingBoxOutputName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optScoresOutputName(String scoresOutputName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optClassLabelOutputName(String classLabelOutputName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optMaxBoxes(int maxBoxes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Builder self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected void configPreProcess(Map<String, ?> arguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected void configPostProcess(Map<String, ?> arguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TfSsdTranslator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
