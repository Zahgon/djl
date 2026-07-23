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

class ContrastiveBatchTensorList extends BatchTensorList {

    // [batch, seq_past, hiddenDim]
    // The embed vector of the past seq. seq-dim-size = |past_seq|. Will grow.
    private NDArray pastHiddenStates;

    // [batch, vacabSize]. Only the last logits, used to recall candidate token.
    private NDArray logits;

    ContrastiveBatchTensorList(NDList list, long[] seqDimOrder) {
        super(list.get(0), list.get(1), list.subNDList(4), seqDimOrder);
        pastHiddenStates = list.get(2);
        logits = list.get(3);
    }

    ContrastiveBatchTensorList(NDArray pastOutputIds, NDArray pastAttentionMask, NDArray pastHiddenStates, NDArray logits, NDList pastKeyValues, long[] seqDimOrder) {
        super(pastOutputIds, pastAttentionMask, pastKeyValues, seqDimOrder);
        this.pastHiddenStates = pastHiddenStates;
        this.logits = logits;
    }

    public ContrastiveBatchTensorList() {
    }

    @Override
    public ContrastiveBatchTensorList fromList(NDList inputList, long[] seqDimOrder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList getList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray getPastHiddenStates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPastHiddenStates(NDArray pastHiddenStates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray getLogits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLogits(NDArray logits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
