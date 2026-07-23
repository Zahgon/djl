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
package ai.djl.mxnet.engine;

import ai.djl.Device;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.ndarray.types.SparseFormat;
import ai.djl.util.PairList;

/**
 * An internal helper for creating the MXNet operator parameters.
 */
public class MxOpParams extends PairList<String, Object> {

    // mxnet cpu take index
    private static final String MXNET_CPU = "cpu(0)";

    public void setShape(Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDevice(Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDataType(DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSparseFormat(SparseFormat sparseFormat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setParam(String paramName, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addParam(String paramName, Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addParam(String paramName, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addParam(String paramName, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addParam(String paramName, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addParam(String paramName, double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addParam(String paramName, float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addParam(String paramName, boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addParam(String paramName, Number value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addTupleParam(String paramName, int... tuple) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addTupleParam(String paramName, long... tuple) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addTupleParam(String paramName, float... tuple) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
