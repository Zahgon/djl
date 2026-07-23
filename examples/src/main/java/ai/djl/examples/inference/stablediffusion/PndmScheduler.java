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
package ai.djl.examples.inference.stablediffusion;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.index.NDIndex;

public class PndmScheduler {

    private static final int TRAIN_TIMESTEPS = 1000;

    private static final float BETA_START = 0.00085f;

    private static final float BETA_END = 0.012f;

    private NDManager manager;

    private NDArray alphasCumProd;

    private float finalAlphaCumProd;

    private int counter;

    private NDArray curSample;

    private NDList ets;

    private int stepSize;

    private int[] timesteps;

    public PndmScheduler(NDManager manager) {
        this.manager = manager;
        NDArray betas = manager.linspace((float) Math.sqrt(BETA_START), (float) Math.sqrt(BETA_END), TRAIN_TIMESTEPS).square();
        NDArray alphas = manager.ones(betas.getShape()).sub(betas);
        alphasCumProd = alphas.cumProd(0);
        finalAlphaCumProd = alphasCumProd.get(0).toFloatArray()[0];
        ets = new NDList();
    }

    public NDArray addNoise(NDArray latent, NDArray noise, int timesteps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initTimesteps(int inferenceSteps, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray step(NDArray modelOutput, int timestep, NDArray sample) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[] getTimesteps() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTimesteps(int[] timesteps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private NDArray getPrevSample(NDArray sample, int timestep, int prevTimestep, NDArray modelOutput) {
        float alphaProdT = alphasCumProd.toFloatArray()[timestep];
        float alphaProdTPrev;
        if (prevTimestep >= 0) {
            alphaProdTPrev = alphasCumProd.toFloatArray()[prevTimestep];
        } else {
            alphaProdTPrev = finalAlphaCumProd;
        }
        float betaProdT = 1 - alphaProdT;
        float betaProdTPrev = 1 - alphaProdTPrev;
        float sampleCoeff = (float) Math.sqrt(alphaProdTPrev / alphaProdT);
        float modelOutputCoeff = alphaProdT * (float) Math.sqrt(betaProdTPrev) + (float) Math.sqrt(alphaProdT * betaProdT * alphaProdTPrev);
        sample = sample.mul(sampleCoeff);
        modelOutput = modelOutput.mul(alphaProdTPrev - alphaProdT).div(modelOutputCoeff).neg();
        return sample.add(modelOutput);
    }
}
