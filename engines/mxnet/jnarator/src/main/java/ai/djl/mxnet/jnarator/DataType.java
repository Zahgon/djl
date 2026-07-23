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
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class DataType {

    private boolean isConst;

    private boolean functionPointer;

    private int pointerCount;

    // NOPMD
    private StringBuilder type = new StringBuilder();

    public boolean isConst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFunctionPointer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFunctionPointer(boolean functionPointer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPointerCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPointerCount(int pointerCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void increasePointerCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setType(String typeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void appendTypeName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String map(Map<String, TypeDefine> map, Set<String> structs) {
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

    static DataType parse(ParseTree tree) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<DataType> parseDataTypes(List<CParser.DeclarationSpecifierContext> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void parseTypeSpec(DataType dataType, ParseTree tree) {
        if (tree == null) {
            return;
        }
        if (tree instanceof CParser.StructOrUnionContext) {
            return;
        }
        if (tree instanceof CParser.TypedefNameContext) {
            if (dataType.getType().isEmpty()) {
                dataType.appendTypeName(tree.getText());
            }
            return;
        }
        if (tree instanceof TerminalNode) {
            String value = tree.getText();
            if ("const".equals(value)) {
                dataType.setConst();
            } else if ("*".equals(value)) {
                dataType.increasePointerCount();
            } else {
                dataType.appendTypeName(value);
            }
            return;
        }
        for (int i = 0; i < tree.getChildCount(); i++) {
            parseTypeSpec(dataType, tree.getChild(i));
        }
    }

    private static String baseTypeMapping(String type) {
        switch(type) {
            case "uint64_t":
            case "int64_t":
            case "long":
                return "long";
            case "uint32_t":
            case "unsigned int":
            case "unsigned":
            case "int":
                return "int";
            case "bool":
                return "byte";
            case "size_t":
                return "NativeSize";
            case "char":
            case "void":
            case "float":
            default:
                return type;
        }
    }
}
