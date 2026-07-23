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
package ai.djl.genai.gemini.types;

import java.util.List;

/**
 * A data class represents Gemini schema.
 */
@SuppressWarnings("MissingJavadocMethod")
public class GroundingSupport {

    private List<Float> confidenceScores;

    private List<Integer> groundingChunkIndices;

    private Segment segment;

    GroundingSupport(Builder builder) {
        confidenceScores = builder.confidenceScores;
        groundingChunkIndices = builder.groundingChunkIndices;
        segment = builder.segment;
    }

    public List<Float> getConfidenceScores() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Integer> getGroundingChunkIndices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Segment getSegment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code GroundingSupport}.
     */
    public static final class Builder {

        List<Float> confidenceScores;

        List<Integer> groundingChunkIndices;

        Segment segment;

        public Builder confidenceScores(List<Float> confidenceScores) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder groundingChunkIndices(List<Integer> groundingChunkIndices) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder segment(Segment segment) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder segment(Segment.Builder segment) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GroundingSupport build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
