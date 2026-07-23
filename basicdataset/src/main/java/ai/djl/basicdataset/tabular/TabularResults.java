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
package ai.djl.basicdataset.tabular;

import java.util.List;

/**
 * A list of results from running a tabular model.
 */
public class TabularResults {

    private List<TabularResult> results;

    /**
     * Constructs a {@link TabularResults} with the given results.
     *
     * @param results the results
     */
    public TabularResults(List<TabularResult> results) {
        this.results = results;
    }

    public TabularResult getFeature(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TabularResult getFeature(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<TabularResult> getAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A single result corresponding to a single feature.
     */
    public static final class TabularResult {

        private String name;

        private Object result;

        /**
         * Constructs the result.
         *
         * @param name the feature name
         * @param result the computed feature result
         */
        public TabularResult(String name, Object result) {
            this.name = name;
            this.result = result;
        }

        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Object getResult() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
