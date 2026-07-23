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
package ai.djl.repository.zoo;

import ai.djl.Device;
import ai.djl.Model;
import ai.djl.inference.Predictor;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Block;
import ai.djl.training.Trainer;
import ai.djl.training.TrainingConfig;
import ai.djl.translate.Translator;
import ai.djl.util.PairList;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Path;
import java.util.Map;
import java.util.function.Function;

/**
 * A {@code ZooModel} is a {@link Model} loaded from a model zoo and includes a default {@link
 * Translator}.
 *
 * @param <I> the model input type
 * @param <O> the model output type
 */
public class ZooModel<I, O> implements Model {

    private Model model;

    private Translator<I, O> translator;

    /**
     * Constructs a {@code ZooModel} given the model and translator.
     *
     * @param model the model to wrap
     * @param translator the translator
     */
    public ZooModel(Model model, Translator<I, O> translator) {
        this.model = model;
        this.translator = translator;
    }

    @Override
    public void load(Path modelPath, String prefix, Map<String, ?> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void load(InputStream modelStream, Map<String, ?> options) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Model getWrappedModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void save(Path modelPath, String modelName) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Path getModelPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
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
    public String getProperty(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setProperty(String key, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, String> getProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Trainer newTrainer(TrainingConfig trainingConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Predictor<I, O> newPredictor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Predictor<I, O> newPredictor(Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <P, Q> Predictor<P, Q> newPredictor(Translator<P, Q> translator, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Translator<I, O> getTranslator() {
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

    @Override
    public <T> T getArtifact(String name, Function<InputStream, T> function) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public URL getArtifact(String name) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InputStream getArtifactAsStream(String name) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDManager getNDManager() {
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
    public void cast(DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
