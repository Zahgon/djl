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

import ai.djl.Application.CV;
import ai.djl.basicdataset.BasicDatasets;
import ai.djl.modality.cv.Image;
import ai.djl.modality.cv.ImageFactory;
import ai.djl.modality.cv.output.Point;
import ai.djl.modality.cv.output.Rectangle;
import ai.djl.modality.cv.transform.ToTensor;
import ai.djl.repository.Artifact;
import ai.djl.repository.MRL;
import ai.djl.repository.Repository;
import ai.djl.translate.Pipeline;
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
 * Pikachu image detection dataset that contains multiple Pikachus in each image.
 *
 * <p>It was based on a section from the [Dive into Deep Learning
 * book](http://d2l.ai/chapter_computer-vision/object-detection-dataset.html). It contains 1000
 * Pikachu images of different angles and sizes created using an open source 3D Pikachu model. Each
 * image contains only a single pikachu.
 */
public class PikachuDetection extends ObjectDetectionDataset {

    private static final String VERSION = "1.0";

    private static final String ARTIFACT_ID = "pikachu";

    private Usage usage;

    private List<Path> imagePaths;

    private PairList<Long, Rectangle> labels;

    private MRL mrl;

    private boolean prepared;

    protected PikachuDetection(Builder builder) {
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
    public void prepare(Progress progress) throws IOException {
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
     * A builder for a {@link PikachuDetection}.
     */
    public static final class Builder extends ImageDataset.BaseBuilder<Builder> {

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
        public Builder self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optUsage(Usage usage) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optRepository(Repository repository) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optGroupId(String groupId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optArtifactId(String artifactId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public PikachuDetection build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        MRL getMrl() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
