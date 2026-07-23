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
package ai.djl.ml.xgboost;

import ai.djl.BaseModel;
import ai.djl.Model;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ml.dmlc.xgboost4j.java.JniUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Map;

/**
 * {@code XgbModel} is the XGBoost implementation of {@link Model}.
 */
public class XgbModel extends BaseModel {

    /**
     * Constructs a new Model on a given device.
     *
     * @param modelName the model name
     * @param manager the {@link NDManager} to holds the NDArray
     */
    XgbModel(String modelName, NDManager manager) {
        super(modelName);
        dataType = DataType.FLOAT32;
        this.manager = manager;
        manager.setName("XgbModel");
    }

    @Override
    public void load(Path modelPath, String prefix, Map<String, ?> options) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Path findModelFile(String prefix) {
        if (Files.isRegularFile(modelDir)) {
            Path file = modelDir;
            modelDir = modelDir.getParent();
            String fileName = file.toFile().getName();
            if (fileName.endsWith(".json")) {
                modelName = fileName.substring(0, fileName.length() - 5);
            } else if (fileName.endsWith(".xgb")) {
                modelName = fileName.substring(0, fileName.length() - 4);
            } else {
                modelName = fileName;
            }
            return file;
        }
        if (prefix == null) {
            prefix = modelName;
        }
        Path modelFile = modelDir.resolve(prefix);
        if (Files.notExists(modelFile) || !Files.isRegularFile(modelFile)) {
            if (prefix.endsWith(".json") || prefix.endsWith(".xgb") || prefix.endsWith(".bst")) {
                return null;
            }
            modelFile = modelDir.resolve(prefix + ".json");
            if (Files.isRegularFile(modelFile)) {
                return modelFile;
            }
            modelFile = modelDir.resolve(prefix + ".xgb");
            if (Files.isRegularFile(modelFile)) {
                return modelFile;
            }
            modelFile = modelDir.resolve(prefix + ".bst");
            if (Files.isRegularFile(modelFile)) {
                return modelFile;
            }
            modelFile = modelDir.resolve("model.xgb");
            if (Files.isRegularFile(modelFile)) {
                return modelFile;
            }
            modelFile = modelDir.resolve("model.bst");
            if (Files.isRegularFile(modelFile)) {
                return modelFile;
            }
            modelFile = modelDir.resolve("model.json");
            if (Files.isRegularFile(modelFile)) {
                return modelFile;
            }
            return null;
        }
        return modelFile;
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
