/*
 * Copyright 2021 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.huggingface.tokenizers;

import ai.djl.huggingface.tokenizers.jni.CharSpan;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import java.util.Arrays;

/**
 * A class holds token encoding information.
 */
public class Encoding {

    private long[] ids;

    private long[] typeIds;

    private String[] tokens;

    private long[] wordIds;

    private long[] sequenceIds;

    private long[] attentionMask;

    private long[] specialTokenMask;

    private CharSpan[] charTokenSpans;

    private Encoding[] overflowing;

    private boolean exceedMaxLength;

    protected Encoding(long[] ids, long[] typeIds, String[] tokens, long[] wordIds, long[] sequenceIds, long[] attentionMask, long[] specialTokenMask, CharSpan[] charTokenSpans, boolean exceedMaxLength, Encoding[] overflowing) {
        this.ids = ids;
        this.typeIds = typeIds;
        this.tokens = tokens;
        this.wordIds = wordIds;
        this.sequenceIds = sequenceIds;
        this.attentionMask = attentionMask;
        this.specialTokenMask = specialTokenMask;
        this.charTokenSpans = charTokenSpans;
        this.exceedMaxLength = exceedMaxLength;
        this.overflowing = overflowing;
    }

    public static NDList toNDList(Encoding[] encodings, NDManager manager, boolean withTokenType, boolean int32) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDList toNDList(NDManager manager, boolean withTokenType, boolean int32) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long[] getIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long[] getTypeIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String[] getTokens() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long[] getWordIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long[] getSequenceIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long[] getAttentionMask() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long[] getSpecialTokenMask() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CharSpan[] getCharTokenSpans() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean exceedMaxLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Encoding[] getOverflowing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
