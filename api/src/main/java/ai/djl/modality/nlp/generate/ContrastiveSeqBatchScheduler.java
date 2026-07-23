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
import ai.djl.ndarray.NDScope;
import ai.djl.ndarray.index.NDIndex;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.translate.TranslateException;
import java.util.Arrays;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * {@code ContrastiveSeqBatchScheduler} is a class which implements the contrastive search algorithm
 * used in SeqBatchScheduler.
 */
public class ContrastiveSeqBatchScheduler extends SeqBatchScheduler {

    /**
     * Constructs a new {@code ContrastiveSeqBatchScheduler} instance.
     *
     * @param lmBlock the predictor containing language model
     * @param config the autoregressive search configuration
     */
    public ContrastiveSeqBatchScheduler(Predictor<NDList, CausalLMOutput> lmBlock, SearchConfig config) {
        super(lmBlock, config);
    }

    @Override
    public SeqBatcher initForward(NDArray inputIds, NDArray batchUids) throws TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray inferenceCall() throws TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
