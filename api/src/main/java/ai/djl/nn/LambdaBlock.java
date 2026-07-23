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
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.training.ParameterStore;
import ai.djl.util.PairList;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.function.Function;

/**
 * {@code LambdaBlock} is a {@link Block} with no parameters or children.
 *
 * <p>{@code LambdaBlock} allows converting any function that takes an {@code NDList} as input and
 * returns an {@code NDList} into a parameter-less and child-less {@link Block}. This can be useful
 * in converting activation functions, identity blocks, and more. For example, identity block can be
 * created as {@code new LambdaBlock(x -> x)}.
 */
public class LambdaBlock extends AbstractBlock {

    public static final String DEFAULT_NAME = "anonymous";

    private static final byte VERSION = 2;

    private Function<NDList, NDList> lambda;

    private String name;

    /**
     * Creates a LambdaBlock that can apply the specified function.
     *
     * @param lambda the function to apply
     */
    public LambdaBlock(Function<NDList, NDList> lambda) {
        this(lambda, DEFAULT_NAME);
    }

    /**
     * Creates a LambdaBlock that can apply the specified function.
     *
     * @param lambda the function to apply
     * @param name the function name
     */
    public LambdaBlock(Function<NDList, NDList> lambda, String name) {
        super(VERSION);
        this.lambda = lambda;
        this.name = name;
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LambdaBlock singleton(Function<NDArray, NDArray> lambda) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LambdaBlock singleton(Function<NDArray, NDArray> lambda, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected NDList forwardInternal(ParameterStore parameterStore, NDList inputs, boolean training, PairList<String, Object> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Shape[] getOutputShapes(Shape[] inputShapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void loadParameters(NDManager manager, DataInputStream is) throws IOException, MalformedModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
