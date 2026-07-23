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
package ai.djl.basicdataset.cv.classification;

import ai.djl.Application;
import ai.djl.basicdataset.BasicDatasets;
import ai.djl.modality.cv.transform.ToTensor;
import ai.djl.repository.Artifact;
import ai.djl.repository.MRL;
import ai.djl.repository.Repository;
import ai.djl.translate.Pipeline;
import ai.djl.util.Progress;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

/**
 * FruitRottenFresh classification dataset that contains the same fruit where rotten and fresh class
 * are stored in different sub folders.
 *
 * <pre>
 * It is structured similar to ImageFolders as follows:
 *      root/freshapples/1.png
 *      root/freshapples/2.png
 *      ...
 *      root/rottenapples/1.png
 *      root/rottenapples/2.png
 *      ...
 *      root/freshbanana/1.png
 *      root/freshbanana/2.png
 *      ...
 *      root/rottenbanana/1.png
 *      root/rottenbanana/2.png
 *      ...
 * </pre>
 */
public final class FruitsFreshAndRotten extends AbstractImageFolder {

    private static final String VERSION = "1.0";

    private static final String ARTIFACT_ID = "fruit";

    private MRL mrl;

    private boolean prepared;

    private FruitsFreshAndRotten(Builder builder) {
        super(builder);
        mrl = builder.getMrl();
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Path getImagePath(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void prepare(Progress progress) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void loadSynset() {
        File root = new File(mrl.getRepository().getBaseUri());
        File[] dir = root.listFiles(f -> f.isDirectory() && !f.getName().startsWith("."));
        if (dir == null || dir.length == 0) {
            throw new IllegalArgumentException(root + " not found or didn't have any file in it");
        }
        Arrays.sort(dir);
        for (File file : dir) {
            synset.add(file.getName());
        }
    }

    /**
     * A builder for the {@link FruitsFreshAndRotten}.
     */
    public static final class Builder extends ImageFolderBuilder<Builder> {

        String groupId;

        String artifactId;

        Usage usage;

        private Repository optRepository;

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

        public FruitsFreshAndRotten build() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        MRL getMrl() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
