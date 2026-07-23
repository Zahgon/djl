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

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;

class BeamBatchTensorList extends BatchTensorList {

    // [batch, beam, seq=1]
    private NDArray nextInputIds;

    // [batch, beam]
    private NDArray lastProbs;

    // [batch, beam, seq_past + new_seq]
    // The cache of past attentionMask. seq-dim-size == |past_seq| + |inputIds|. Will grow.
    private NDArray pastAttentionMask;

    /* Variables below are one time step behind the above state variables. Ie, they contain all the past sequence but excludes the time step that corresponds to the above input. */
    // [batch, beam, seq_past]. seq-dim-size == |past_seq| + |inputIds|. Will grow.
    private NDArray pastOutputIds;

    // (k, v) * numLayer,
    // kv: [batch, beam, heads, seq_past, kvfeature]
    // The cache of past sequence. seq-dim-size == |past_seq| + |inputIds|. Will grow.
    private NDList pastKeyValues;

    BeamBatchTensorList() {
    }

    BeamBatchTensorList(NDArray nextInputIds, NDArray pastOutputIds, NDList pastKeyValues, NDArray pastAttentionMask, NDArray lastProb) {
        this.nextInputIds = nextInputIds;
        this.pastKeyValues = pastKeyValues;
        this.pastOutputIds = pastOutputIds;
        this.pastAttentionMask = pastAttentionMask;
        this.lastProbs = lastProb;
    }

    @Override
    public BatchTensorList fromList(NDList inputList, long[] seqDimOrder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList getList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray getNextInputIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNextInputIds(NDArray nextInputIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray getLastProbs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLastProbs(NDArray lastProbs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray getPastAttentionMask() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setPastAttentionMask(NDArray pastAttentionMask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray getPastOutputIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setPastOutputIds(NDArray pastOutputIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList getPastKeyValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setPastKeyValues(NDList pastKeyValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
