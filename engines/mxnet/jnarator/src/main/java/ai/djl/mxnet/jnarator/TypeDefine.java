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

public class TypeDefine {

    private DataType dataType;

    private boolean callBack;

    private String value;

    private List<Parameter> parameters = new ArrayList<>();

    public DataType getDataType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDataType(DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCallBack() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCallBack(boolean callBack) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValue(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Parameter> getParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static TypeDefine parse(CParser.InitDeclaratorListContext init, CParser.DeclarationSpecifiersContext specs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
