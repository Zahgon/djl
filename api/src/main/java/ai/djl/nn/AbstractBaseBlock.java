/*
 * Copyright 2022 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.training.ParameterStore;
import ai.djl.training.initializer.Initializer;
import ai.djl.util.Pair;
import ai.djl.util.PairList;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;

/**
 * This provides shared functionality for both the DJL-based {@link AbstractBlock}s and the imported
 * {@link AbstractSymbolBlock}s.
 */
public abstract class AbstractBaseBlock implements Block {

    /**
     * The model version of this block, used for checking if parameters are still valid during
     * parameter loading.
     */
    protected byte version;

    /**
     * The shape of the input for this block, set by the initialization process.
     */
    protected Shape[] inputShapes;

    protected DataType[] outputDataTypes;

    /**
     * List of names for the input, named inputs should be manually set in sub class.
     */
    protected List<String> inputNames = Collections.emptyList();

    /**
     * Constructs a new {@link AbstractBaseBlock} instance.
     */
    public AbstractBaseBlock() {
        this((byte) 1);
    }

    /**
     * Builds an empty block with the given version for parameter serialization.
     *
     * @param version the version to use for parameter serialization.
     */
    public AbstractBaseBlock(byte version) {
        this.version = version;
    }

    @Override
    public final NDList forward(ParameterStore parameterStore, NDList inputs, boolean training, PairList<String, Object> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList forward(ParameterStore parameterStore, NDList data, NDList labels, PairList<String, Object> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A helper for {@link Block#forward(ParameterStore, NDList, boolean, PairList)} after
     * initialization.
     *
     * @param parameterStore the parameter store
     * @param inputs the input NDList
     * @param training true for a training forward pass
     * @param params optional parameters
     * @return the output of the forward pass
     */
    protected abstract NDList forwardInternal(ParameterStore parameterStore, NDList inputs, boolean training, PairList<String, Object> params);

    protected NDList forwardInternal(ParameterStore parameterStore, NDList data, NDList labels, PairList<String, Object> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PairList<String, Shape> describeInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setInitializer(Initializer initializer, Parameter.Type params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setInitializer(Initializer initializer, String paramName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setInitializer(Initializer initializer, Predicate<Parameter> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void initialize(NDManager manager, DataType dataType, Shape... inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void beforeInitialize(Shape... inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void initializeChildBlocks(NDManager manager, DataType dataType, Shape... inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void prepare(Shape[] inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ParameterList getParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void cast(DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void saveParameters(DataOutputStream os) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void loadParameters(NDManager manager, DataInputStream is) throws IOException, MalformedModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void saveMetadata(DataOutputStream os) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void loadMetadata(byte loadVersion, DataInputStream is) throws IOException, MalformedModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void saveInputShapes(DataOutputStream os) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void readInputShapes(DataInputStream is) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Shape[] getInputShapes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DataType[] getOutputDataTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
