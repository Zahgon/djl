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

import ai.djl.modality.cv.transform.ToTensor;
import ai.djl.training.dataset.Dataset;
import ai.djl.translate.Pipeline;
import ai.djl.util.ClassLoaderUtils;
import ai.djl.util.JsonUtils;
import ai.djl.util.Progress;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

/**
 * ImageNet is an image classification dataset from http://image-net.org 2012 Classification
 * dataset.
 *
 * <p>Each image might have different {@link ai.djl.ndarray.types.Shape}s.
 */
public class ImageNet extends AbstractImageFolder {

    private String[] wordNetIds;

    private String[] classNames;

    private String[] classFull;

    private Path root;

    ImageNet(Builder builder) {
        super(builder);
        String usagePath = getUsagePath(builder.usage);
        root = Paths.get(mrl.getRepository().getBaseUri()).resolve(usagePath);
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String[] getWordNetIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String[] getClassNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String[] getClassFull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void prepare(Progress progress) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void loadSynset() {
        ClassLoader cl = ClassLoaderUtils.getContextClassLoader();
        try (InputStream classStream = cl.getResourceAsStream("imagenet/classes.json")) {
            if (classStream == null) {
                throw new AssertionError("Missing imagenet/classes.json in jar resource");
            }
            Reader reader = new InputStreamReader(classStream, StandardCharsets.UTF_8);
            String[][] classes = JsonUtils.GSON.fromJson(reader, String[][].class);
            wordNetIds = new String[classes.length];
            classNames = new String[classes.length];
            classFull = new String[classes.length];
            for (int i = 0; i < classes.length; i++) {
                wordNetIds[i] = classes[i][0];
                classNames[i] = classes[i][1];
                classFull[i] = classes[i][2];
                synset.add(wordNetIds[i] + ", " + classNames[i] + ", " + classFull[i]);
            }
        } catch (IOException e) {
            throw new AssertionError("Failed to read imagenet/classes.json file.", e);
        }
    }

    private String getUsagePath(Dataset.Usage usage) {
        String usagePath;
        switch(usage) {
            case TRAIN:
                usagePath = "train";
                return usagePath;
            case VALIDATION:
                usagePath = "val";
                return usagePath;
            case TEST:
                throw new UnsupportedOperationException("Test data not available.");
            default:
                throw new UnsupportedOperationException("Data not available.");
        }
    }

    @Override
    protected Path getImagePath(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A builder for a {@link ImageNet}.
     */
    public static class Builder extends ImageFolderBuilder<Builder> {

        private Usage usage = Usage.TRAIN;

        Builder() {
        }

        public Builder optUsage(Usage usage) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ImageNet build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
