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
package ai.djl.training;

import ai.djl.util.JsonUtils;
import java.util.Collections;
import java.util.Map;

/**
 * A class that is responsible for holding the training result produced by {@link Trainer}.
 */
public class TrainingResult {

    private int epoch;

    private Map<String, Float> evaluations = Collections.emptyMap();

    public Float getTrainLoss() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Float getValidateLoss() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Float getTrainEvaluation(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Float getValidateEvaluation(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getEpoch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEpoch(int epoch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Float> getEvaluations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEvaluations(Map<String, Float> evaluations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
