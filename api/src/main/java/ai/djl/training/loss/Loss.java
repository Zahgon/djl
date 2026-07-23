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
package ai.djl.training.loss;

import ai.djl.ndarray.NDList;
import ai.djl.training.evaluator.Evaluator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Loss functions (or Cost functions) are used to evaluate the model predictions against true labels
 * for optimization.
 *
 * <p>Although all evaluators can be used to measure the performance of a model, not all of them are
 * suited to being used by an optimizer. Loss functions are usually non-negative where a larger loss
 * represents worse performance. They are also real-valued to accurately compare models.
 *
 * <p>When creating a loss function, you should avoid having the loss depend on the batch size. For
 * example, if you have a loss per item in a batch and sum those losses, your loss would be {@code
 * numItemsInBatch*avgLoss}. Instead, you should take the mean of those losses to reduce out the
 * batchSize factor. Otherwise, it can make it difficult to tune the learning rate since any change
 * in the batch size would throw it off. If you have a variable batch size, it would be even more
 * difficult.
 *
 * <p>For more details about the class internals, see {@link Evaluator}.
 */
public abstract class Loss extends Evaluator {

    private Map<String, Float> totalLoss;

    /**
     * Base class for metric with abstract update methods.
     *
     * @param name The display name of the Loss
     */
    public Loss(String name) {
        super(name);
        totalLoss = new ConcurrentHashMap<>();
    }

    public static L1Loss l1Loss() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static L1Loss l1Loss(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static L1Loss l1Loss(String name, float weight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static QuantileL1Loss quantileL1Loss(float quantile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static QuantileL1Loss quantileL1Loss(String name, float quantile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static L2Loss l2Loss() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static L2Loss l2Loss(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static L2Loss l2Loss(String name, float weight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SigmoidBinaryCrossEntropyLoss sigmoidBinaryCrossEntropyLoss() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SigmoidBinaryCrossEntropyLoss sigmoidBinaryCrossEntropyLoss(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SigmoidBinaryCrossEntropyLoss sigmoidBinaryCrossEntropyLoss(String name, float weight, boolean fromSigmoid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SoftmaxCrossEntropyLoss softmaxCrossEntropyLoss() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SoftmaxCrossEntropyLoss softmaxCrossEntropyLoss(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SoftmaxCrossEntropyLoss softmaxCrossEntropyLoss(String name, float weight, int classAxis, boolean sparseLabel, boolean fromLogit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MaskedSoftmaxCrossEntropyLoss maskedSoftmaxCrossEntropyLoss() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MaskedSoftmaxCrossEntropyLoss maskedSoftmaxCrossEntropyLoss(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MaskedSoftmaxCrossEntropyLoss maskedSoftmaxCrossEntropyLoss(String name, float weight, int classAxis, boolean sparseLabel, boolean fromLogit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HingeLoss hingeLoss() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HingeLoss hingeLoss(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HingeLoss hingeLoss(String name, int margin, float weight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static L1WeightDecay l1WeightedDecay(NDList parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static L1WeightDecay l1WeightedDecay(String name, NDList parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static L1WeightDecay l1WeightedDecay(String name, float weight, NDList parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static L2WeightDecay l2WeightedDecay(NDList parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static L2WeightDecay l2WeightedDecay(String name, NDList parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static L2WeightDecay l2WeightedDecay(String name, float weight, NDList parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ElasticNetWeightDecay elasticNetWeightedDecay(NDList parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ElasticNetWeightDecay elasticNetWeightedDecay(String name, NDList parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ElasticNetWeightDecay elasticNetWeightedDecay(String name, float weight, NDList parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ElasticNetWeightDecay elasticNetWeightedDecay(String name, float weight1, float weight2, NDList parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addAccumulator(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateAccumulator(String key, NDList labels, NDList predictions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateAccumulators(String[] keys, NDList labels, NDList predictions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void resetAccumulator(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public float getAccumulator(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
