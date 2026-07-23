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
package ai.djl.fasttext;

import ai.djl.Device;
import ai.djl.nn.Parameter;
import ai.djl.training.TrainingConfig;
import ai.djl.training.evaluator.Evaluator;
import ai.djl.training.initializer.Initializer;
import ai.djl.training.listener.TrainingListener;
import ai.djl.training.loss.Loss;
import ai.djl.training.optimizer.Optimizer;
import ai.djl.util.PairList;
import ai.djl.util.Utils;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.function.Predicate;

/**
 * An interface that is responsible for holding the configuration required by fastText training.
 */
public class FtTrainingConfig implements TrainingConfig {

    private FtTrainingMode trainingMode;

    private Path outputDir;

    private String modelName;

    private int epoch;

    private int minWordCount;

    private int minLabelCount;

    private int maxNgramLength;

    private int minCharLength;

    private int maxCharLength;

    private int bucket;

    private float samplingThreshold;

    private String labelPrefix;

    private float learningRate;

    private int learningRateUpdateRate;

    private int wordVecSize;

    private int contextWindow;

    private int numNegativesSampled;

    private int threads;

    private String loss;

    FtTrainingConfig(Builder builder) {
        trainingMode = builder.trainingMode;
        outputDir = builder.outputDir;
        modelName = builder.modelName;
        epoch = builder.epoch;
        minWordCount = builder.minWordCount;
        minLabelCount = builder.minLabelCount;
        maxNgramLength = builder.maxNgramLength;
        minCharLength = builder.minCharLength;
        maxCharLength = builder.maxCharLength;
        bucket = builder.bucket;
        samplingThreshold = builder.samplingThreshold;
        labelPrefix = builder.labelPrefix;
        learningRate = builder.learningRate;
        learningRateUpdateRate = builder.learningRateUpdateRate;
        wordVecSize = builder.wordVecSize;
        contextWindow = builder.contextWindow;
        numNegativesSampled = builder.numNegativesSampled;
        threads = builder.threads;
        loss = builder.loss;
    }

    public FtTrainingMode getTrainingMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Path getOutputDir() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getModelName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getEpoch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMinWordCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMinLabelCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxNgramLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMinCharLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxCharLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getBucket() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public float getSamplingThreshold() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLabelPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public float getLearningRate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLearningRateUpdateRate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getWordVecSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getContextWindow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNumNegativesSampled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getThreads() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLoss() {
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

    public String[] toCommand(String input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A builder to construct a {@code FtTrainingConfig}.
     */
    public static final class Builder {

        FtTrainingMode trainingMode = FtTrainingMode.SUPERVISED;

        Path outputDir;

        String modelName;

        int epoch = -1;

        int minWordCount = -1;

        int minLabelCount = -1;

        int maxNgramLength = -1;

        int minCharLength = -1;

        int maxCharLength = -1;

        int bucket = -1;

        float samplingThreshold = -1f;

        String labelPrefix;

        float learningRate = -1f;

        int learningRateUpdateRate = -1;

        int wordVecSize = -1;

        int contextWindow = -1;

        int numNegativesSampled = -1;

        int threads = -1;

        String loss;

        Builder() {
        }

        public Builder setOutputDir(Path outputDir) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setModelName(String modelName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optTrainingMode(FtTrainingMode trainingMode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optEpoch(int epoch) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optMinWordCount(int minWordCount) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optMinLabelCount(int minLabelCount) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optMaxNGramLength(int maxNgramLength) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optMinCharLength(int minCharLength) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optMaxCharLength(int maxCharLength) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optBucket(int bucket) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optSamplingThreshold(float samplingThreshold) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optLabelPrefix(String labelPrefix) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optLearningRate(float learningRate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optLearningRateUpdateRate(int learningRateUpdateRate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optWordVecSize(int wordVecSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optContextWindow(int contextWindow) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optNumNegativesSampled(int numNegativesSampled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optThreads(int threads) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optLoss(FtLoss loss) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public FtTrainingConfig build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Loss functions that fastText supports.
     */
    public enum FtLoss {

        NS, HS, SOFTMAX, OVA
    }
}
