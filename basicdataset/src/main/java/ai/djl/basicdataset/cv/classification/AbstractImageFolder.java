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
package ai.djl.basicdataset.cv.classification;

import ai.djl.modality.cv.Image;
import ai.djl.modality.cv.ImageFactory;
import ai.djl.repository.MRL;
import ai.djl.repository.Repository;
import ai.djl.repository.zoo.DefaultModelZoo;
import ai.djl.translate.TranslateException;
import ai.djl.util.Pair;
import ai.djl.util.PairList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Stream;

/**
 * A dataset for loading image files stored in a folder structure.
 *
 * <p>Usually, you want to use {@link ImageFolder} instead.
 */
public abstract class AbstractImageFolder extends ImageClassificationDataset {

    private static final Logger logger = LoggerFactory.getLogger(AbstractImageFolder.class);

    private static final Set<String> EXT = new HashSet<>(Arrays.asList(".jpg", ".jpeg", ".png", ".bmp", ".wbmp", ".gif"));

    protected List<String> synset;

    protected PairList<String, Integer> items;

    protected MRL mrl;

    protected boolean prepared;

    private int maxDepth;

    private Integer imageWidth;

    private Integer imageHeight;

    protected AbstractImageFolder(ImageFolderBuilder<?> builder) {
        super(builder);
        this.maxDepth = builder.maxDepth;
        this.imageWidth = builder.imageWidth;
        this.imageHeight = builder.imageHeight;
        this.synset = new ArrayList<>();
        this.items = new PairList<>();
        String path = builder.repository.getBaseUri().toString();
        mrl = MRL.undefined(builder.repository, DefaultModelZoo.GROUP_ID, path);
    }

    @Override
    protected Image getImage(long index) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected long getClassNumber(long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected long availableSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getSynset() throws IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void listImages(Path root, List<String> classes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract Path getImagePath(String key);

    protected boolean isImage(File file) {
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

    @Override
    public List<String> getClasses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Used to build an {@link AbstractImageFolder}.
     *
     * @param <T> the builder type
     */
    public abstract static class ImageFolderBuilder<T extends ImageFolderBuilder<T>> extends BaseBuilder<T> {

        Repository repository;

        int maxDepth;

        Integer imageWidth;

        Integer imageHeight;

        protected ImageFolderBuilder() {
            maxDepth = 1;
        }

        public T setRepository(Repository repository) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T setRepositoryPath(String path) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T setRepositoryPath(Path path) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optMaxDepth(int maxDepth) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optImageSize(int size) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optImageWidth(int width) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optImageHeight(int height) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
