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

import java.util.ArrayList;
import java.util.List;

/**
 * A data class represents Gemini schema.
 */
@SuppressWarnings("MissingJavadocMethod")
public class Tool {

    private List<FunctionDeclaration> functionDeclarations;

    private GoogleSearch googleSearch;

    private GoogleSearchRetrieval googleSearchRetrieval;

    private Retrieval retrieval;

    Tool(Builder builder) {
        functionDeclarations = builder.functionDeclarations;
        googleSearch = builder.googleSearch;
        googleSearchRetrieval = builder.googleSearchRetrieval;
        retrieval = builder.retrieval;
    }

    public List<FunctionDeclaration> getFunctionDeclarations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GoogleSearch getGoogleSearch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GoogleSearchRetrieval getGoogleSearchRetrieval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Retrieval getRetrieval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code Tool}.
     */
    public static final class Builder {

        List<FunctionDeclaration> functionDeclarations = new ArrayList<>();

        GoogleSearch googleSearch;

        GoogleSearchRetrieval googleSearchRetrieval;

        Retrieval retrieval;

        public Builder functionDeclarations(List<FunctionDeclaration> functionDeclarations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addFunctionDeclaration(FunctionDeclaration functionDeclaration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addFunctionDeclaration(FunctionDeclaration.Builder functionDeclaration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder googleSearch(GoogleSearch googleSearch) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder googleSearch(GoogleSearch.Builder googleSearch) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder googleSearchRetrieval(GoogleSearchRetrieval googleSearchRetrieval) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder googleSearchRetrieval(GoogleSearchRetrieval.Builder googleSearchRetrieval) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder retrieval(Retrieval retrieval) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder retrieval(Retrieval.Builder retrieval) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Tool build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
