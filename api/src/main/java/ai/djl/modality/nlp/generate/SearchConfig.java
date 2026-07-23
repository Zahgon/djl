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

/**
 * {@code SearchConfig} is a class whose fields are parameters used for autoregressive search / text
 * generation.
 */
public class SearchConfig {

    private int k;

    private float alpha;

    private int beam;

    private int maxSeqLength;

    private long padTokenId;

    private long eosTokenId;

    private boolean suffixPadding;

    /**
     * Constructs a new {@code ContrastiveSearchConfig} instance with default values.
     */
    public SearchConfig() {
        this.k = 4;
        this.alpha = 0.6f;
        this.beam = 3;
        this.maxSeqLength = 30;
        this.eosTokenId = 50256;
        this.padTokenId = 50256;
    }

    public int getK() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setK(int k) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public float getAlpha() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAlpha(float alpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getBeam() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBeam(int beam) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxSeqLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxSeqLength(int maxSeqLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getPadTokenId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPadTokenId(long padTokenId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getEosTokenId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSuffixPadding() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSuffixPadding(boolean suffixPadding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
