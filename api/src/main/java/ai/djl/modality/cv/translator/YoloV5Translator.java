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
package ai.djl.modality.cv.translator;

import ai.djl.modality.cv.output.BoundingBox;
import ai.djl.modality.cv.output.DetectedObjects;
import ai.djl.modality.cv.output.Rectangle;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.types.DataType;
import ai.djl.translate.ArgumentsUtil;
import ai.djl.translate.TranslatorContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * A translator for YoloV5 models. This was tested with ONNX exported Yolo models. For details check
 * <a href="https://github.com/ultralytics/yolov5">here</a>
 */
public class YoloV5Translator extends ObjectDetectionTranslator {

    private YoloOutputType yoloOutputLayerType;

    private float nmsThreshold;

    /**
     * Constructs an ImageTranslator with the provided builder.
     *
     * @param builder the data to build with
     */
    protected YoloV5Translator(Builder builder) {
        super(builder);
        yoloOutputLayerType = builder.outputType;
        nmsThreshold = builder.nmsThreshold;
    }

    public static YoloV5Translator.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static YoloV5Translator.Builder builder(Map<String, ?> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected DetectedObjects nms(int imageWidth, int imageHeight, List<Rectangle> boxes, List<Integer> classIds, List<Float> scores) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected DetectedObjects processFromBoxOutput(int imageWidth, int imageHeight, NDList list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private DetectedObjects processFromDetectOutput() {
        throw new UnsupportedOperationException("detect layer output is not supported yet, check correct YoloV5 export format");
    }

    @Override
    public DetectedObjects processOutput(TranslatorContext ctx, NDList list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A enum represents the Yolo output type.
     */
    public enum YoloOutputType {

        BOX, DETECT, AUTO
    }

    /**
     * The builder for {@link YoloV5Translator}.
     */
    public static class Builder extends ObjectDetectionBuilder<Builder> {

        YoloOutputType outputType = YoloOutputType.AUTO;

        float nmsThreshold = 0.4f;

        public Builder optOutputType(YoloOutputType outputType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optNmsThreshold(float nmsThreshold) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Builder self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected void configPostProcess(Map<String, ?> arguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public YoloV5Translator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
