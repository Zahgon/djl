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
package ai.djl.mxnet.jnarator;

import ai.djl.mxnet.jnarator.parser.CParser;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class FuncInfo {

    private String name;

    private DataType returnType;

    private List<Parameter> parameters = new ArrayList<>();

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DataType getReturnType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setReturnType(DataType returnType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Parameter> getParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setParameters(List<Parameter> parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addParameter(Parameter parameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static FuncInfo parse(CParser.DeclarationContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
