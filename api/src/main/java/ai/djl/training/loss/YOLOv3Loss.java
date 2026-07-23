/*
 * Copyright 2022 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.training.loss;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.index.NDIndex;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Activation;

/**
 * {@code YOLOv3Loss} is an implementation of {@link Loss}. It is used to compute the loss while
 * training a YOLOv3 model for object detection. It involves computing the targets given the
 * generated anchors, labels and predictions, and then computing the sum of class predictions and
 * bounding box predictions.
 */
public final class YOLOv3Loss extends Loss {

    // TODO: currently not finished, still have some bugs inside and it can only be trained with
    // PyTorch Engine
    /*
       PRESETANCHORS shapes come from the K-means clustering of COCO dataset, which image size is 416*416
       it can be reshaped into any shape like 256*256, just multiply each value with 256/416
    */
    private static final float[] PRESETANCHORS = { 116, 90, 156, 198, 373, 326, 30, 61, 62, 45, 59, 119, 10, 13, 16, 30, 33, 23 };

    private float[] anchors;

    private int numClasses;

    private int boxAttr;

    private Shape inputShape;

    private float ignoreThreshold;

    private NDManager manager;

    private static final float EPSILON = 1e-7f;

    private YOLOv3Loss(Builder builder) {
        super(builder.name);
        this.anchors = builder.anchorsArray;
        this.numClasses = builder.numClasses;
        // 5 for x,y,h,w,c
        this.boxAttr = builder.numClasses + 5;
        this.inputShape = builder.inputShape;
        this.ignoreThreshold = builder.ignoreThreshold;
    }

    public static float[] getPresetAnchors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray clipByTensor(NDArray tList, float tMin, float tMax) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray mseLoss(NDArray prediction, NDArray target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray bceLoss(NDArray prediction, NDArray target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray evaluate(NDList labels, NDList predictions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray evaluateOneOutput(int componentIndex, NDArray input, NDArray labels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDList getTarget(NDArray labels, int inH, int inW) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray calculateIOU(NDArray predx, NDArray predy, NDArray groundTruth, int componentIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Builder to construct a {@link YOLOv3Loss} object.
     */
    public static class Builder {

        private String name = "YOLOv3Loss";

        private float[] anchorsArray = PRESETANCHORS;

        private int numClasses = 20;

        private Shape inputShape = new Shape(419, 419);

        private float ignoreThreshold = 0.5f;

        public Builder setName(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setAnchorsArray(float[] anchorsArray) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setNumClasses(int numClasses) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setInputShape(Shape inputShape) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optIgnoreThreshold(float ignoreThreshold) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public YOLOv3Loss build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
