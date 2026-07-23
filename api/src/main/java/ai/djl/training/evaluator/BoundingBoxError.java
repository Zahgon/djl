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
package ai.djl.training.evaluator;

import ai.djl.modality.cv.MultiBoxTarget;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * {@code BoundingBoxError} is an {@link Evaluator} that computes the error in the prediction of
 * bounding boxes in SingleShotDetection model.
 */
public class BoundingBoxError extends Evaluator {

    private Map<String, Float> ssdBoxPredictionError;

    private MultiBoxTarget multiBoxTarget = MultiBoxTarget.builder().build();

    /**
     * Creates an BoundingBoxError evaluator.
     *
     * @param name the name of the evaluator
     */
    public BoundingBoxError(String name) {
        super(name);
        ssdBoxPredictionError = new ConcurrentHashMap<>();
    }

    @Override
    public NDArray evaluate(NDList labels, NDList predictions) {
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
