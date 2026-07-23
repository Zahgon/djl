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
import ai.djl.ndarray.NDScope;
import ai.djl.ndarray.index.NDIndex;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.translate.TranslateException;
import java.util.Arrays;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * {@code TextGenerator} is an LMSearch (language model search) which contains multiple
 * autoregressive search methods.
 *
 * <p>It has a Predictor from NDList to CausalLMOutput, which is called inside an autoregressive
 * inference loop.
 */
public class TextGenerator {

    private String searchName;

    private SearchConfig config;

    private Predictor<NDList, CausalLMOutput> predictor;

    private NDArray positionOffset;

    private long[] endPosition;

    /**
     * Constructs a new {@code TextGenerator} instance.
     *
     * @param predictor the language model
     * @param searchName the autoregressive search name
     * @param searchConfig the autoregressive search configuration
     */
    public TextGenerator(Predictor<NDList, CausalLMOutput> predictor, String searchName, SearchConfig searchConfig) {
        this.predictor = predictor;
        this.searchName = searchName;
        this.config = searchConfig;
    }

    @SuppressWarnings("try")
    public NDArray greedySearch(NDArray inputIds) throws TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("try")
    public NDArray beamSearch(NDArray inputIds) throws TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("try")
    public NDArray contrastiveSearch(NDArray inputIds) throws TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static BeamBatchTensorList updateSearchState(BeamBatchTensorList searchState, CausalLMOutput modelOutput, NDList generatedOutput, NDManager manager) {
        NDList pastKeyValues = searchState.getPastKeyValues();
        long numHeads = pastKeyValues.get(0).getShape().get(2);
        long kvDim = pastKeyValues.get(0).getShape().getLastDimension();
        long numBatch = searchState.getPastOutputIds().getShape().get(0);
        long numBeam = searchState.getPastOutputIds().getShape().get(1);
        long pastSeqLength = searchState.getPastOutputIds().getShape().getLastDimension();
        NDArray nextInputIds = generatedOutput.get(0);
        assert nextInputIds.getShape().getShape().length == 3 : "Wrong Shape";
        NDArray newProbs = generatedOutput.get(1);
        // [batch, beamNew]
        NDArray sourceBeamSelected = generatedOutput.get(2);
        // Act on [batch, beam, ...] dimension and the output will be [batch, beam, ...]
        NDIndex sourceBeamIndex = new NDIndex("{}, {}, ...", manager.arange(0, numBatch, 1, DataType.INT64).expandDims(1).repeat(1, numBeam), sourceBeamSelected);
        // A simple concatenation is not enough. During the beam selection process, some source
        // beams are selected several times while some source beams are not selected even once.
        // The pastOutput should be reselected to have the right correspondence to the
        // newInputIds.
        NDArray pastOutputIds = searchState.getPastOutputIds().concat(searchState.getNextInputIds(), -1).get(sourceBeamIndex);
        Function<NDArray, NDArray> fn = ndarray -> ndarray.reshape(numBatch, numBeam, numHeads, pastSeqLength + 1, kvDim).get(sourceBeamIndex);
        pastKeyValues = new NDList(modelOutput.getPastKeyValuesList().stream().map(fn).collect(Collectors.toList()));
        NDArray pastAttentionMask = searchState.getPastAttentionMask().concat(manager.ones(new Shape(numBatch, numBeam, 1), DataType.INT64), -1).get(sourceBeamIndex);
        return new BeamBatchTensorList(nextInputIds, pastOutputIds, pastKeyValues, pastAttentionMask, newProbs);
    }

    private static ContrastiveBatchTensorList updateSearchState(ContrastiveBatchTensorList searchState, CausalLMOutput candidateOutput, NDList generatedOutput, NDManager manager) {
        // Update searchState for next iteration
        assert candidateOutput.getLogits().getShape().get(1) == 1 : "dimension check: here, outputLogits corresponds to inputSeq == 1";
        long numBatch = searchState.getLogits().getShape().get(0);
        long logitsDim = searchState.getLogits().getShape().get(1);
        long pastSeqLengthPriorUpdate = searchState.getPastOutputIds().getShape().get(1);
        long numHeads = searchState.getPastKeyValues().get(0).getShape().get(1);
        long kvDim = searchState.getPastKeyValues().get(0).getShape().get(3);
        long hiddenDim = searchState.getPastHiddenStates().getShape().get(2);
        long k = candidateOutput.getLogits().getShape().get(0) / numBatch;
        // [batch, 1]
        NDArray select = generatedOutput.get(1);
        NDIndex selectIndex = new NDIndex("{}, {}, ...", manager.arange(0, numBatch, 1, DataType.INT64), select.flatten());
        // Take from candidateOutput
        // [batch, k, inputSeq=1, logitsDim] --select--> [batch, logitDim]
        NDArray nextLogits = candidateOutput.getLogits().reshape(numBatch, k, logitsDim).get(selectIndex);
        // Take from candidateOutput
        // [batch * k, heads, seq_past, feature] --select--> [batch, heads, seq_past, feature]
        Function<NDArray, NDArray> fn = ndarray -> ndarray.reshape(numBatch, k, numHeads, pastSeqLengthPriorUpdate + 1, kvDim).get(selectIndex);
        NDList nextPastKeyValue = new NDList(candidateOutput.getPastKeyValuesList().stream().map(fn).collect(Collectors.toList()));
        // To be concatenated into searchState.pastHiddenStates
        // [batch * k, inputSeq=1, hiddenDim]
        NDArray newHiddenState = candidateOutput.getHiddenState();
        assert newHiddenState.getManager() == manager : "possible leaky memory";
        NDArray nextPastHiddenStates = searchState.getPastHiddenStates().concat(newHiddenState.reshape(numBatch, k, 1, hiddenDim).get(selectIndex), 1);
        // To be concatenated into searchState.outputIds
        // [batch, seq_past]
        NDArray outputIds = generatedOutput.get(0);
        NDArray nextOutputIds = searchState.getPastOutputIds().concat(outputIds, 1);
        // [batch, seq_past]
        NDArray nextPastAttentionMask = searchState.getPastAttentionMask().concat(manager.ones(new Shape(numBatch, 1), DataType.INT64), 1);
        return new ContrastiveBatchTensorList(nextOutputIds, nextPastAttentionMask, nextPastHiddenStates, nextLogits, nextPastKeyValue, new long[] {});
    }

    private NDArray prepareAttentionMaskOffset(NDArray inputIds, SearchConfig config) {
        // prepare attentionMask and positionOffset
        // Used to initialize the search
        boolean suffixPadding = config.isSuffixPadding();
        NDManager manager = inputIds.getManager();
        int numBatch = Math.toIntExact(inputIds.getShape().get(0));
        int initSeqSize = Math.toIntExact(inputIds.getShape().get(1));
        NDArray attentionMask = manager.ones(new Shape(1, inputIds.getShape().getLastDimension()), DataType.INT64).reshape(1, -1).repeat(0, numBatch);
        // Linear search from left to find the first position that's not padTokenId.
        long[][] offset = new long[numBatch][1];
        for (int i = 0; i < numBatch; i++) {
            long[] aSequence = inputIds.get("{},:", i).toLongArray();
            int idx = 0;
            while (idx < initSeqSize) {
                if (suffixPadding && aSequence[idx] == config.getPadTokenId() || !suffixPadding && aSequence[idx] != config.getPadTokenId()) {
                    break;
                }
                idx++;
            }
            attentionMask.set(new NDIndex("{},{}:{}", i, suffixPadding ? idx : 0, suffixPadding ? initSeqSize : idx), 0);
            if (!suffixPadding) {
                offset[i][0] = idx;
            }
        }
        positionOffset = manager.create(offset);
        return attentionMask;
    }

    private NDList prepareInput(NDArray inputIds, NDArray attentionMask, long pastSeqLength, int repeat) {
        // Pack the model input
        NDArray positionIds = inputIds.getManager().arange(pastSeqLength, pastSeqLength + inputIds.getShape().getLastDimension(), 1, DataType.INT64).expandDims(0).repeat(0, inputIds.getShape().get(0));
        NDArray positionIdsShifted = positionIds.subi(positionOffset.repeat(0, repeat));
        positionIds = positionIdsShifted.maximum(positionIdsShifted.zerosLike());
        return new NDList(inputIds, positionIds, attentionMask);
    }

    public NDArray generate(NDArray inputIds) throws TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray getPositionOffset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long[] getEndPosition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
