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
package ai.djl.timeseries.model.deepar;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.types.Shape;
import ai.djl.timeseries.distribution.Distribution;
import ai.djl.training.ParameterStore;
import ai.djl.util.PairList;

/**
 * A deepar implements for prediction.
 */
public class DeepARPredictionNetwork extends DeepARNetwork {

    DeepARPredictionNetwork(Builder builder) {
        super(builder);
    }

    @Override
    protected NDList forwardInternal(ParameterStore parameterStore, NDList inputs, boolean training, PairList<String, Object> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Shape[] getOutputShapes(Shape[] inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Distribution outputDistribution(NDList params, NDArray scale, int trailingN) {
        NDList slicedParams = params;
        if (trailingN > 0) {
            slicedParams = new NDList(params.size());
            for (NDArray p : params) {
                NDArray slicedP = p.get(":, {}:", -trailingN);
                slicedP.setName(p.getName());
                slicedParams.add(slicedP);
            }
        }
        return distrOutput.distributionBuilder().setDistrArgs(slicedParams).optScale(scale).build();
    }
}
