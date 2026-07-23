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
package ai.djl.nn;

import ai.djl.MalformedModelException;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.training.initializer.Initializer;
import ai.djl.training.initializer.XavierInitializer;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Objects;

/**
 * {@code Parameter} is a container class that holds a learnable parameter of a model.
 *
 * <p>Every {@code Parameter} is associated with a {@link Block}. The output of the block's forward
 * function depends on the values in the {@code Parameter}. During training, the values in the
 * {@code Parameter} are updated to reflect the training data. This process forms the crux of
 * learning.
 *
 * @see <a href="https://d2l.djl.ai/chapter_deep-learning-computation/parameters.html">The D2L
 *     chapter on parameter management</a>
 */
public class Parameter implements AutoCloseable {

    private static final byte VERSION = 1;

    private String id;

    private String name;

    private Shape shape;

    private Type type;

    private Initializer initializer;

    private NDArray array;

    private boolean requiresGrad;

    Parameter(Builder builder) {
        this.id = NDManager.nextUid();
        this.name = builder.name;
        this.shape = builder.shape;
        this.type = builder.type;
        this.array = builder.array;
        this.requiresGrad = builder.requiresGrad;
        this.initializer = (builder.initializer != null) ? builder.initializer : type.getInitializer();
    }

    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setArray(NDArray array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setShape(Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Shape getShape() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray getArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean requiresGradient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void freeze(boolean freeze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInitializer(Initializer initializer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Initializer getInitializer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initialize(NDManager manager, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void save(DataOutputStream dos) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void load(NDManager manager, DataInputStream dis) throws IOException, MalformedModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Parameter.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enumerates the types of {@link Parameter}.
     */
    public enum Type {

        WEIGHT(new XavierInitializer(XavierInitializer.RandomType.GAUSSIAN, XavierInitializer.FactorType.IN, 2)),
        BIAS(Initializer.ZEROS),
        GAMMA(Initializer.ONES),
        BETA(Initializer.ZEROS),
        RUNNING_MEAN(Initializer.ZEROS),
        RUNNING_VAR(Initializer.ONES),
        OTHER(null);

        private final transient Initializer initializer;

        Type(Initializer initializer) {
            this.initializer = initializer;
        }

        public Initializer getInitializer() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A Builder to construct a {@code Parameter}.
     */
    public static final class Builder {

        String name;

        Shape shape;

        Type type;

        Initializer initializer;

        NDArray array;

        boolean requiresGrad = true;

        public Builder setName(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder setType(Type type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optShape(Shape shape) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optInitializer(Initializer initializer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optArray(NDArray array) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optRequiresGrad(boolean requiresGrad) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Parameter build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
