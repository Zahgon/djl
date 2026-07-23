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
package ai.djl.training;

import ai.djl.Device;
import ai.djl.Model;
import ai.djl.metric.Metrics;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Parameter;
import ai.djl.nn.UninitializedParameterException;
import ai.djl.training.dataset.Batch;
import ai.djl.training.dataset.Dataset;
import ai.djl.training.evaluator.Evaluator;
import ai.djl.training.listener.EpochTrainingListener;
import ai.djl.training.listener.EvaluatorTrainingListener;
import ai.djl.training.listener.TrainingListener;
import ai.djl.training.loss.Loss;
import ai.djl.translate.TranslateException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.function.Consumer;

/**
 * The {@code Trainer} interface provides a session for model training.
 *
 * <p>{@code Trainer} provides an easy, and manageable interface for training. {@code Trainer} is
 * not thread-safe.
 *
 * <p>See the tutorials on:
 *
 * <ul>
 *   <li><a
 *       href="https://docs.djl.ai/master/docs/demos/jupyter/tutorial/02_train_your_first_model.html">Training
 *       your first model</a>
 *   <li><a
 *       href="https://docs.djl.ai/master/docs/demos/jupyter/transfer_learning_on_cifar10.html">Training
 *       using transfer learning</a>
 *   <li><a href="https://docs.djl.ai/master/docs/demos/jupyter/load_mxnet_model.html">Inference
 *       with an MXNet model</a>
 * </ul>
 *
 * @see <a href="https://docs.djl.ai/master/docs/development/memory_management.html">The guide on
 *     memory management</a>
 */
public class Trainer implements AutoCloseable {

    private static final Logger logger = LoggerFactory.getLogger(Trainer.class);

    private Model model;

    private NDManager manager;

    private Metrics metrics;

    private List<TrainingListener> listeners;

    private Device[] devices;

    private ParameterStore parameterStore;

    private List<Evaluator> evaluators;

    private Loss loss;

    private ExecutorService executorService;

    private boolean gradientsChecked;

    /**
     * Creates an instance of {@code Trainer} with the given {@link Model} and {@link
     * TrainingConfig}.
     *
     * @param model the model the trainer will train on
     * @param trainingConfig the configuration used by the trainer
     */
    @SuppressWarnings("this-escape")
    public Trainer(Model model, TrainingConfig trainingConfig) {
        this.model = model;
        manager = model.getNDManager().newSubManager();
        manager.setName("trainer");
        devices = trainingConfig.getDevices();
        loss = trainingConfig.getLossFunction();
        Objects.requireNonNull(loss, "You must specify a loss for the trainer");
        evaluators = new ArrayList<>(trainingConfig.getEvaluators());
        // track loss as an evaluator by default
        evaluators.add(loss);
        executorService = trainingConfig.getExecutorService();
        ParameterServer parameterServer = manager.getEngine().newParameterServer(trainingConfig.getOptimizer());
        parameterStore = new ParameterStore(manager, false);
        parameterStore.setParameterServer(parameterServer, devices);
        listeners = trainingConfig.getTrainingListeners();
        notifyListeners(listener -> listener.onTrainingBegin(this));
    }

    public void initialize(Shape... shapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterable<Batch> iterateDataset(Dataset dataset) throws IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GradientCollector newGradientCollector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDList forward(NDList input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDList forward(NDList data, NDList labels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDList evaluate(NDList input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void step() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Metrics getMetrics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMetrics(Metrics metrics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Device[] getDevices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Loss getLoss() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Model getModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<ExecutorService> getExecutorService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Evaluator> getEvaluators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void notifyListeners(Consumer<TrainingListener> listenerConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TrainingResult getTrainingResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDManager getManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("deprecation")
    @Override
    protected void finalize() throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if all gradients are zeros. This prevent users from calling step() without running
     * {@code backward}.
     */
    private void checkGradients() {
        List<NDArray> grads = new ArrayList<>();
        model.getBlock().getParameters().values().stream().filter(Parameter::requiresGradient).forEach(param -> grads.add(parameterStore.getValue(param, devices[0], true).getGradient()));
        try (NDManager scoped = manager.newSubManager()) {
            scoped.tempAttachAll(new NDList(grads));
            NDList list = new NDList(grads.stream().map(NDArray::sum).toArray(NDArray[]::new));
            float gradSum = NDArrays.stack(list).sum().getFloat();
            if (gradSum == 0f) {
                throw new IllegalStateException("Gradient values are all zeros, please call gradientCollector.backward() on" + "your target NDArray (usually loss), before calling step() ");
            }
            gradientsChecked = true;
        }
    }

    public void addMetric(String metricName, long begin) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
