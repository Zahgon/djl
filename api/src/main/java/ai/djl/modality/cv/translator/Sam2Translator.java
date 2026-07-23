/*
 * Copyright 2024 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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

import ai.djl.Model;
import ai.djl.ModelException;
import ai.djl.inference.Predictor;
import ai.djl.modality.cv.Image;
import ai.djl.modality.cv.ImageFactory;
import ai.djl.modality.cv.output.BoundingBox;
import ai.djl.modality.cv.output.DetectedObjects;
import ai.djl.modality.cv.output.Mask;
import ai.djl.modality.cv.output.Point;
import ai.djl.modality.cv.output.Rectangle;
import ai.djl.modality.cv.transform.Normalize;
import ai.djl.modality.cv.transform.Resize;
import ai.djl.modality.cv.transform.ToTensor;
import ai.djl.modality.cv.translator.Sam2Translator.Sam2Input;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.translate.ArgumentsUtil;
import ai.djl.translate.NoBatchifyTranslator;
import ai.djl.translate.NoopTranslator;
import ai.djl.translate.Pipeline;
import ai.djl.translate.Translator;
import ai.djl.translate.TranslatorContext;
import ai.djl.util.JsonUtils;
import com.google.gson.annotations.SerializedName;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * A {@link Translator} that handles mask generation task.
 */
public class Sam2Translator implements NoBatchifyTranslator<Sam2Input, DetectedObjects> {

    private static final float[] MEAN = { 0.485f, 0.456f, 0.406f };

    private static final float[] STD = { 0.229f, 0.224f, 0.225f };

    private Pipeline pipeline;

    private Predictor<NDList, NDList> predictor;

    private String encoderPath;

    private String encodeMethod;

    /**
     * Constructs a {@code Sam2Translator} instance.
     */
    public Sam2Translator(Builder builder) {
        pipeline = new Pipeline();
        pipeline.add(new Resize(1024, 1024));
        pipeline.add(new ToTensor());
        pipeline.add(new Normalize(MEAN, STD));
        this.encoderPath = builder.encoderPath;
        this.encodeMethod = builder.encodeMethod;
    }

    @Override
    public void prepare(TranslatorContext ctx) throws IOException, ModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList processInput(TranslatorContext ctx, Sam2Input input) throws Exception {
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
     * The builder for Sam2Translator.
     */
    public static class Builder {

        String encoderPath;

        String encodeMethod;

        Builder(Map<String, ?> arguments) {
            encoderPath = ArgumentsUtil.stringValue(arguments, "encoder");
            encodeMethod = ArgumentsUtil.stringValue(arguments, "encode_method");
        }

        public Builder optEncoderPath(String encoderPath) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optEncodeMethod(String encodeMethod) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Sam2Translator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A class represents the segment anything input.
     */
    public static final class Sam2Input {

        private Image image;

        private Point[] points;

        private int[] labels;

        private boolean visualize;

        /**
         * Constructs a {@code Sam2Input} instance.
         *
         * @param image the image
         * @param points the locations on the image
         * @param labels the labels for the locations (0: background, 1: foreground)
         */
        public Sam2Input(Image image, Point[] points, int[] labels) {
            this(image, points, labels, false);
        }

        /**
         * Constructs a {@code Sam2Input} instance.
         *
         * @param image the image
         * @param points the locations on the image
         * @param labels the labels for the locations (0: background, 1: foreground)
         * @param visualize true if output visualized image
         */
        public Sam2Input(Image image, Point[] points, int[] labels, boolean visualize) {
            this.image = image;
            this.points = points;
            this.labels = labels;
            this.visualize = visualize;
        }

        public Image getImage() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isVisualize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<Point> getPoints() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<Rectangle> getBoxes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        float[] toLocationArray(int width, int height) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        float[][] getLabels() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Sam2Input fromJson(String input) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Builder builder(Image image) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * The builder for {@code Sam2Input}.
         */
        public static final class Builder {

            private Image image;

            private List<Point> points;

            private List<Integer> labels;

            private boolean visualize;

            Builder(Image image) {
                this.image = image;
                points = new ArrayList<>();
                labels = new ArrayList<>();
            }

            public Builder addPoint(int x, int y) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Builder addPoint(int x, int y, int label) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Builder addPoint(Point point, int label) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Builder addBox(int x, int y, int right, int bottom) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Builder visualize() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Sam2Input build() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        private static final class Location {

            String type;

            int[] data;

            int label;

            public void setType(String type) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public void setData(int[] data) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public void setLabel(int label) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        private static final class Prompt {

            @SerializedName("image_url")
            String image;

            Location[] prompt;

            boolean visualize;

            public void setImage(String image) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public void setPrompt(Location[] prompt) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public void setVisualize(boolean visualize) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }
}
