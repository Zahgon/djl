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
package ai.djl.basicdataset.cv;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * A metadata class to represent the structure of annotations in Coco.
 */
public class CocoMetadata {

    private List<Image> images;

    private List<Annotation> annotations;

    private List<Category> categories;

    public List<Annotation> getAnnotations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Category> getCategories() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Image> getImages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * An annotation applied to an image in the coco dataset.
     */
    public static final class Annotation {

        @SerializedName("image_id")
        private long imageId;

        private long id;

        @SerializedName("bbox")
        private double[] bBox;

        private double area;

        @SerializedName("category_id")
        private long categoryId;

        public long getImageId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public double[] getBoundingBox() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getCategoryId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public double getArea() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An image in the coco dataset.
     */
    public static final class Image {

        private int id;

        @SerializedName("coco_url")
        private String cocoUrl;

        private int height;

        private int width;

        public long getId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getCocoUrl() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getHeight() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getWidth() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An annotation category in the coco dataset.
     */
    public static final class Category {

        private long id;

        public long getId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
