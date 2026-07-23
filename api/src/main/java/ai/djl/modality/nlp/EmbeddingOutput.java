/*
 * Copyright 2025 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.modality.nlp;

import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * A class represents text embedding output.
 */
public class EmbeddingOutput {

    @SerializedName("dense_vecs")
    private float[] denseEmbedding;

    @SerializedName("lexical_weights")
    private LinkedHashMap<String, Float> // NOPMD
    lexicalWeights;

    public float[] getDenseEmbedding() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDenseEmbedding(float[] denseEmbedding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Float> getLexicalWeights() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addTokenWeights(String tokenId, float weights) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
