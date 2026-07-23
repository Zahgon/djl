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
public class Interval {

    private String endTime;

    private String startTime;

    Interval(Builder builder) {
        endTime = builder.endTime;
        startTime = builder.startTime;
    }

    public String getEndTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getStartTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code Interval}.
     */
    public static final class Builder {

        String endTime;

        String startTime;

        public Builder endTime(String endTime) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder startTime(String startTime) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Interval build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
