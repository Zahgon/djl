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
import ai.djl.engine.Engine;
import ai.djl.nn.Parameter;
import ai.djl.training.evaluator.Evaluator;
import ai.djl.training.initializer.Initializer;
import ai.djl.training.listener.TrainingListener;
import ai.djl.training.loss.Loss;
import ai.djl.training.optimizer.Adam;
import ai.djl.training.optimizer.Optimizer;
import ai.djl.util.PairList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.function.Predicate;

/**
 * {@code DefaultTrainingConfig} is an implementation of the {@link TrainingConfig} interface.
 */
public class DefaultTrainingConfig implements TrainingConfig {

    private PairList<Initializer, Predicate<Parameter>> initializers = new PairList<>();

    private Optimizer optimizer;

    private Device[] devices;

    private Loss loss;

    private ExecutorService executorService;

    private List<Evaluator> evaluators;

    private List<TrainingListener> listeners;

    /**
     * Creates an instance of {@code DefaultTrainingConfig} with the given {@link Loss}. {@code
     * DefaultTrainingConfig} creates a default {@link TrainingConfig}, {@link Adam} as optimiser,
     * and the given {@link Loss}. The evaluators and listeners are left to the user's discretion.
     *
     * @param loss the loss to use for training
     */
    public DefaultTrainingConfig(Loss loss) {
        this.loss = loss;
        optimizer = Adam.builder().build();
        evaluators = new ArrayList<>();
        listeners = new ArrayList<>();
    }

    public DefaultTrainingConfig optInitializer(Initializer initializer, Parameter.Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DefaultTrainingConfig optInitializer(Initializer initializer, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DefaultTrainingConfig optInitializer(Initializer initializer, Predicate<Parameter> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DefaultTrainingConfig optDevices(Device[] devices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DefaultTrainingConfig optOptimizer(Optimizer optimizer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DefaultTrainingConfig optExecutorService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DefaultTrainingConfig optExecutorService(ExecutorService executorService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends Evaluator> DefaultTrainingConfig addEvaluators(Collection<T> evaluators) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DefaultTrainingConfig addEvaluator(Evaluator evaluator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DefaultTrainingConfig addTrainingListeners(TrainingListener... listeners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Device[] getDevices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PairList<Initializer, Predicate<Parameter>> getInitializers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optimizer getOptimizer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Loss getLossFunction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExecutorService getExecutorService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Evaluator> getEvaluators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<TrainingListener> getTrainingListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
