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

import java.util.Map;

/**
 * A data class represents Gemini schema.
 */
@SuppressWarnings("MissingJavadocMethod")
public class FunctionResponse {

    private String id;

    private String name;

    private Map<String, Object> response;

    private FunctionResponseScheduling scheduling;

    private Boolean willContinue;

    FunctionResponse(Builder builder) {
        id = builder.id;
        name = builder.name;
        response = builder.response;
        scheduling = builder.scheduling;
        willContinue = builder.willContinue;
    }

    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getResponse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FunctionResponseScheduling getScheduling() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getWillContinue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code FunctionResponse}.
     */
    public static final class Builder {

        String id;

        String name;

        Map<String, Object> response;

        FunctionResponseScheduling scheduling;

        Boolean willContinue;

        public Builder id(String id) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder name(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder response(Map<String, Object> response) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder scheduling(FunctionResponseScheduling scheduling) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder willContinue(Boolean willContinue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public FunctionResponse build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
