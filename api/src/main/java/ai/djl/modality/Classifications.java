/*
 * Copyright 2019 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.modality;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.types.DataType;
import ai.djl.translate.Ensembleable;
import ai.djl.util.JsonSerializable;
import ai.djl.util.JsonUtils;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * {@code Classifications} is the container that stores the classification results for
 * classification on a single input.
 */
public class Classifications implements JsonSerializable, Ensembleable<Classifications> {

    private static final long serialVersionUID = 1L;

    @SuppressWarnings("serial")
    protected List<String> classNames;

    @SuppressWarnings("serial")
    protected List<Double> probabilities;

    protected int topK;

    /**
     * Constructs a {@code Classifications} using a parallel list of classNames and probabilities.
     *
     * @param classNames the names of the classes
     * @param probabilities the probabilities for each class for the input
     */
    public Classifications(List<String> classNames, List<Double> probabilities) {
        this.classNames = classNames;
        this.probabilities = probabilities;
        this.topK = 5;
    }

    /**
     * Constructs a {@code Classifications} using list of classNames parallel to an NDArray of
     * probabilities.
     *
     * @param classNames the names of the classes
     * @param probabilities the probabilities for each class for the input
     */
    public Classifications(List<String> classNames, NDArray probabilities) {
        this(classNames, probabilities, 5);
    }

    /**
     * Constructs a {@code Classifications} using list of classNames parallel to an NDArray of
     * probabilities.
     *
     * @param classNames the names of the classes
     * @param probabilities the probabilities for each class for the input
     * @param topK the number of top classes to return
     */
    public Classifications(List<String> classNames, NDArray probabilities, int topK) {
        this.classNames = classNames;
        if (probabilities.getDataType() == DataType.FLOAT32) {
            // Avoid converting float32 to float64 as this is not supported on MPS device
            this.probabilities = new ArrayList<>();
            for (float prob : probabilities.toFloatArray()) {
                this.probabilities.add((double) prob);
            }
        } else {
            NDArray array = probabilities.toType(DataType.FLOAT64, false);
            this.probabilities = Arrays.stream(array.toDoubleArray()).boxed().collect(Collectors.toList());
            array.close();
        }
        this.topK = topK;
    }

    public List<String> getClassNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Double> getProbabilities() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void setTopK(int topK) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends Classification> List<T> items() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <T extends Classification> T item(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends Classification> List<T> topK() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends Classification> List<T> topK(int k) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends Classification> T best() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends Classification> T get(String className) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonElement serialize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Classifications ensembleWith(Iterator<Classifications> it) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A {@code Classification} stores the classification result for a single class on a single
     * input.
     */
    public static class Classification {

        private String className;

        private double probability;

        /**
         * Constructs a single class result for a classification.
         *
         * @param className the class name of the result
         * @param probability the probability of the result
         */
        public Classification(String className, double probability) {
            this.className = className;
            this.probability = probability;
        }

        public String getClassName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public double getProbability() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
