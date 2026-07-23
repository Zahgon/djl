/*
 * Copyright 2022 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.timeseries.evaluator;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.timeseries.distribution.output.DistributionOutput;
import ai.djl.training.evaluator.Evaluator;
import ai.djl.util.Pair;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * A class used to calculate Root Mean Squared Scaled Error.
 */
public class Rmsse extends Evaluator {

    private DistributionOutput distributionOutput;

    private int axis;

    private Map<String, Float> totalLoss;

    /**
     * Creates an evaluator that computes Root Mean Squared Scaled Error across axis 1.
     *
     * <p>Please referring <a
     * href=https://www.kaggle.com/competitions/m5-forecasting-accuracy/overview/evaluation>https://www.kaggle.com/competitions/m5-forecasting-accuracy/overview/evaluation</a>
     * for more details.
     *
     * @param distributionOutput the {@link DistributionOutput} to construct the target distribution
     */
    public Rmsse(DistributionOutput distributionOutput) {
        this("RMSSE", 1, distributionOutput);
    }

    /**
     * Creates an evaluator that computes Root Mean Squared Scaled Error across axis 1.
     *
     * <p>Please referring <a
     * href=https://www.kaggle.com/competitions/m5-forecasting-accuracy/overview/evaluation>https://www.kaggle.com/competitions/m5-forecasting-accuracy/overview/evaluation</a>
     * for more details.
     *
     * @param name the name of the evaluator, default is "RMSSE"
     * @param axis the axis that represent time length in prediction, default 1
     * @param distributionOutput the {@link DistributionOutput} to construct the target distribution
     */
    public Rmsse(String name, int axis, DistributionOutput distributionOutput) {
        super(name);
        this.axis = axis;
        this.distributionOutput = distributionOutput;
        totalLoss = new ConcurrentHashMap<>();
    }

    protected Pair<Long, NDArray> evaluateHelper(NDList labels, NDList predictions) {
        throw new UnsupportedOperationException("STUB: not implemented");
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
