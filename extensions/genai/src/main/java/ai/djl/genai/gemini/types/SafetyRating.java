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

/**
 * A data class represents Gemini schema.
 */
@SuppressWarnings("MissingJavadocMethod")
public class SafetyRating {

    private Boolean blocked;

    private HarmCategory category;

    private HarmBlockThreshold overwrittenThreshold;

    private HarmProbability probability;

    private Float probabilityScore;

    private HarmSeverity severity;

    private Float severityScore;

    SafetyRating(Builder builder) {
        blocked = builder.blocked;
        category = builder.category;
        overwrittenThreshold = builder.overwrittenThreshold;
        probability = builder.probability;
        probabilityScore = builder.probabilityScore;
        severity = builder.severity;
        severityScore = builder.severityScore;
    }

    public Boolean getBlocked() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HarmCategory getCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HarmBlockThreshold getOverwrittenThreshold() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HarmProbability getProbability() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Float getProbabilityScore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HarmSeverity getSeverity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Float getSeverityScore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code SafetyRating}.
     */
    public static final class Builder {

        Boolean blocked;

        HarmCategory category;

        HarmBlockThreshold overwrittenThreshold;

        HarmProbability probability;

        Float probabilityScore;

        HarmSeverity severity;

        Float severityScore;

        public Builder blocked(Boolean blocked) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder category(HarmCategory category) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder overwrittenThreshold(HarmBlockThreshold overwrittenThreshold) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder probability(HarmProbability probability) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder probabilityScore(Float probabilityScore) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder severity(HarmSeverity severity) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder severityScore(Float severityScore) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SafetyRating build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
