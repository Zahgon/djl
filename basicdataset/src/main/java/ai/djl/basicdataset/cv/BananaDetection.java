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

import ai.djl.Application;
import ai.djl.basicdataset.BasicDatasets;
import ai.djl.modality.cv.Image;
import ai.djl.modality.cv.ImageFactory;
import ai.djl.modality.cv.output.Point;
import ai.djl.modality.cv.output.Rectangle;
import ai.djl.modality.cv.transform.ToTensor;
import ai.djl.repository.Artifact;
import ai.djl.repository.MRL;
import ai.djl.repository.Repository;
import ai.djl.training.dataset.RandomAccessDataset;
import ai.djl.translate.Pipeline;
import ai.djl.translate.TranslateException;
import ai.djl.util.JsonUtils;
import ai.djl.util.PairList;
import ai.djl.util.Progress;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Banana image detection dataset contains a 3 x 256 x 256 image in the dataset with a banana of
 * varying sizes in each image. There are 1000 training images and 100 testing images.
 */
public class BananaDetection extends ObjectDetectionDataset {

    private static final String VERSION = "1.0";

    private static final String ARTIFACT_ID = "banana";

    private final Usage usage;

    private final List<Path> imagePaths;

    private final PairList<Long, Rectangle> labels;

    private final MRL mrl;

    private boolean prepared;

    /**
     * Creates a new instance of {@link RandomAccessDataset} with the given necessary
     * configurations.
     *
     * @param builder a builder with the necessary configurations
     */
    public BananaDetection(Builder builder) {
        super(builder);
        usage = builder.usage;
        mrl = builder.getMrl();
        imagePaths = new ArrayList<>();
        labels = new PairList<>();
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PairList<Long, Rectangle> getObjects(long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getClasses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected long availableSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void prepare(Progress progress) throws IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Image getImage(long index) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Integer> getImageWidth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Integer> getImageHeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A builder for a {@link BananaDetection}.
     */
    public static final class Builder extends ImageDataset.BaseBuilder<BananaDetection.Builder> {

        Repository repository;

        String groupId;

        String artifactId;

        Usage usage;

        /**
         * Constructs a new builder.
         */
        Builder() {
            repository = BasicDatasets.REPOSITORY;
            groupId = BasicDatasets.GROUP_ID;
            artifactId = ARTIFACT_ID;
            usage = Usage.TRAIN;
        }

        @Override
        public BananaDetection.Builder self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BananaDetection.Builder optUsage(Usage usage) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BananaDetection.Builder optRepository(Repository repository) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BananaDetection.Builder optGroupId(String groupId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BananaDetection.Builder optArtifactId(String artifactId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BananaDetection build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        MRL getMrl() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
