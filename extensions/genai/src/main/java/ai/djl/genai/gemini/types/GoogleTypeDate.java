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
public class GoogleTypeDate {

    private Integer day;

    private Integer month;

    private Integer year;

    GoogleTypeDate(Builder builder) {
        day = builder.day;
        month = builder.month;
        year = builder.year;
    }

    public Integer getDay() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMonth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getYear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code GoogleTypeDate}.
     */
    public static final class Builder {

        Integer day;

        Integer month;

        Integer year;

        public Builder day(Integer day) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder month(Integer month) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder year(Integer year) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GoogleTypeDate build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
