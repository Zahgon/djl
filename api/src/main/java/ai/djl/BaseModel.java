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
package ai.djl;

import ai.djl.inference.Predictor;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Block;
import ai.djl.nn.SymbolBlock;
import ai.djl.training.ParameterStore;
import ai.djl.training.Trainer;
import ai.djl.training.TrainingConfig;
import ai.djl.translate.Translator;
import ai.djl.util.Pair;
import ai.djl.util.PairList;
import ai.djl.util.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/**
 * {@code BaseModel} is the basic implementation of {@link Model}.
 */
public abstract class BaseModel implements Model {

    private static final Logger logger = LoggerFactory.getLogger(BaseModel.class);

    private static final int MODEL_VERSION = 1;

    protected Path modelDir;

    protected Block block;

    protected String modelName;

    protected NDManager manager;

    protected DataType dataType;

    protected boolean wasLoaded;

    protected PairList<String, Shape> inputData;

    protected Map<String, Object> artifacts = new ConcurrentHashMap<>();

    protected Map<String, String> properties = new ConcurrentHashMap<>();

    protected BaseModel(String modelName) {
        this.modelName = modelName;
    }

    @Override
    public Block getBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBlock(Block block) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDManager getNDManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Trainer newTrainer(TrainingConfig trainingConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <I, O> Predictor<I, O> newPredictor(Translator<I, O> translator, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDataType(DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DataType getDataType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void load(InputStream is, Map<String, ?> options) throws IOException, MalformedModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PairList<String, Shape> describeInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PairList<String, Shape> describeOutput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String[] getArtifactNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T> T getArtifact(String name, Function<InputStream, T> function) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public URL getArtifact(String artifactName) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InputStream getArtifactAsStream(String name) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setProperty(String key, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getProperty(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, String> getProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setModelDir(Path modelDir) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void loadBlock(String prefix, Map<String, ?> options) throws IOException, MalformedModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void save(Path modelPath, String newModelName) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Path getModelPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("deprecation")
    @Override
    protected void finalize() throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Path paramPathResolver(String prefix, Map<String, ?> options) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean readParameters(Path paramFile, Map<String, ?> options) throws IOException, MalformedModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean readParameters(InputStream paramStream, Map<String, ?> options) throws IOException, MalformedModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
