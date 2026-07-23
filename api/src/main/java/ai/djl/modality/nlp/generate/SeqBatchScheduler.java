/*
 * Copyright 2023 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.modality.nlp.generate;

import ai.djl.inference.Predictor;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.index.NDIndex;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.translate.TranslateException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * This is a scheduler, serving as an API to the consumer of the system, allowing for three major
 * actions: initForward, addBatch, fastForward, collectResults. An optimal control sequence should
 * be solved, after considering the time consumption of each action, the batch size and sequence
 * length of queueing requests. Such optimal control solver needs additional effort. Primitive
 * policy is setting several thresholds.
 */
public abstract class SeqBatchScheduler {

    private static final Logger logger = LoggerFactory.getLogger(SeqBatchScheduler.class);

    Predictor<NDList, CausalLMOutput> predictor;

    SeqBatcher seqBatcher;

    NDManager manager;

    SearchConfig config;

    Map<Long, NDArray> results;

    /**
     * Constructs a new {@code SeqBatchScheduler} instance.
     *
     * @param lmBlock the predictor that cont
     * @param config the search parameter configuration
     */
    public SeqBatchScheduler(Predictor<NDList, CausalLMOutput> lmBlock, SearchConfig config) {
        this.predictor = lmBlock;
        this.config = config;
        results = new ConcurrentHashMap<>();
    }

    /**
     * Initializes the iteration and SeqBatcher.
     *
     * @param inputIds the input token ids.
     * @param batchUids the request uid identifying a sequence
     * @return SeqBatcher Stores the search state and operate on the BatchTensorList
     * @throws TranslateException if forward fails
     */
    public abstract SeqBatcher initForward(NDArray inputIds, NDArray batchUids) throws TranslateException;

    public boolean incrementForward(int count) throws TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * An inference call in an iteration.
     *
     * @return the output token ids
     * @throws TranslateException if forward fails
     */
    protected abstract NDArray inferenceCall() throws TranslateException;

    public void addRequest(NDArray inputIds, NDArray batchUids) throws TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<Long, NDArray> collectResults() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NDArray computeOffSets(NDArray inputIds, SearchConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NDArray computeAttentionMask(NDArray inputIds, SearchConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NDArray computePositionIds(NDArray inputIds, NDArray offSets, long pastSeqLength, int repeat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
