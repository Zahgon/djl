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
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.NDScope;
import ai.djl.ndarray.index.NDIndex;
import ai.djl.ndarray.types.Shape;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * {@code SeqBatcher} stores the search state (BatchTensorList), the control variables (e.g.
 * seqLength, offSets, etc), and batch operations (merge, trim, exitCriteria, etc) on
 * BatchTensorList.
 */
public class SeqBatcher {

    NDManager manager;

    long batchSize;

    long seqLength;

    /**
     * [batch] stores the uid and is trimmed or enhanced correspondingly to the batch.
     */
    NDArray batchUid;

    /**
     * Minheap with lazy removal, map: batchIdx -> offset.
     */
    NDArray offSets;

    /**
     * This is a struct that contains NDArrays with batch dimension.
     */
    BatchTensorList data;

    /**
     * batchIndex -> seqEndPosition.
     */
    private Map<Long, Long> exitIndexEndPosition;

    SeqBatcher(BatchTensorList data, NDArray batchUid, NDArray offSets, NDManager manager) {
        this.manager = manager.newSubManager();
        this.data = data;
        this.batchUid = batchUid.getShape().dimension() == 2 ? batchUid : batchUid.reshape(-1, 1);
        this.offSets = offSets.getShape().dimension() == 2 ? offSets : offSets.reshape(-1, 1);
        batchSize = data.getPastOutputIds().getShape().get(0);
        seqLength = data.getPastOutputIds().getShape().get(1);
        exitIndexEndPosition = new ConcurrentHashMap<>();
    }

    public BatchTensorList getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addBatch(SeqBatcher seqBatcherNew) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Merges two batchers together.
     *
     * <p>Modify the batch dimension and the left padding.
     *
     * @param seqBatcher1 the first seqBatcher
     * @param seqBatcher2 the second seqBatcher
     * @param seqDelta the sequence length difference
     */
    private void merge(SeqBatcher seqBatcher1, SeqBatcher seqBatcher2, long seqDelta) {
        if (seqDelta < 0) {
            SeqBatcher swapTmp = seqBatcher1;
            seqBatcher1 = seqBatcher2;
            seqBatcher2 = swapTmp;
            seqDelta = -seqDelta;
        }
        try (NDScope scope = new NDScope()) {
            scope.suppressNotUsedWarning();
            NDList list1 = seqBatcher1.data.getList();
            NDList list2 = seqBatcher2.data.getList();
            NDList merged = new NDList(list1.size());
            long[] seqDimOrder = seqBatcher1.data.getSeqDimOrder();
            for (int i = 0; i < list1.size(); i++) {
                NDArray batch1 = list1.get(i);
                NDArray batch2 = list2.get(i);
                if (seqDelta == 0) {
                    // no need to pad
                    batch1 = batch1.concat(batch2, 0);
                    merged.add(batch1);
                    continue;
                }
                long[] shape1 = batch1.getShape().getShape();
                long[] shape2 = batch2.getShape().getShape();
                long padTokenId = 220;
                // Augment the larger, batch1
                long[] shapeDelta = batch1.getShape().getShape();
                shapeDelta[0] = shape2[0];
                NDArray deltaArray;
                if (i == 0) {
                    // The outputTokenIds is padded with padTokenId
                    deltaArray = manager.full(new Shape(shapeDelta), padTokenId, batch1.getDataType());
                } else {
                    // The rest e.g. attentionMask, kvCache, hiddenStates are padded with 0
                    deltaArray = manager.zeros(new Shape(shapeDelta), batch1.getDataType());
                }
                batch1 = batch1.concat(deltaArray, 0);
                // Get the ndIndex used to set the extended part of batch1 to be batch2.
                NDIndex ndIndex;
                // Find the ordinal number of the sequence dimension
                if (seqDimOrder[i] > 0) {
                    // Has a valid sequence dimension
                    ndIndex = new NDIndex("{}:", seqBatcher1.batchSize);
                    int order = 1;
                    while (order < seqDimOrder[i]) {
                        ndIndex = ndIndex.addAllDim();
                        order++;
                    }
                    assert seqDelta + shape2[order] == shape1[order] : "Wrong shapes. batch1 and batch2 are not mergable";
                    ndIndex = ndIndex.addSliceDim(seqDelta, shape1[order]).addEllipseDim();
                } else {
                    // Only batch dimension, no valid sequence dimension
                    ndIndex = new NDIndex("{}:, ...", seqBatcher1.batchSize);
                }
                // Copy batch2 to the extended part in batch1
                batch1.set(ndIndex, batch2);
                merged.add(batch1);
            }
            data = data.fromList(merged, data.getSeqDimOrder());
            batchSize = seqBatcher1.batchSize + seqBatcher2.batchSize;
            batchUid = seqBatcher1.batchUid.concat(seqBatcher2.batchUid, 0);
            offSets = seqBatcher1.offSets.concat(seqBatcher2.offSets.addi(seqDelta), 0);
            seqLength = seqBatcher1.seqLength;
            // memory
            NDScope.unregister(batchUid, offSets);
            NDScope.unregister(merged);
        }
    }

    public void exitCriteria(NDArray outputIds, long maxLength, long eosTokenId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<Long, NDArray> collectAndTrim() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean sequenceComplete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
