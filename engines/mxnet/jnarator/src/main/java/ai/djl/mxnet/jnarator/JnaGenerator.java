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

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class JnaGenerator {

    private Path dir;

    private String packageName;

    private String libName;

    private String className;

    private Map<String, TypeDefine> typedefMap;

    private Set<String> structs;

    private Properties mapping;

    public JnaGenerator(String libName, String packageName, Map<String, TypeDefine> typedefMap, Set<String> structs, Properties mapping) {
        this.libName = libName;
        this.packageName = packageName;
        this.typedefMap = typedefMap;
        this.structs = structs;
        this.mapping = mapping;
    }

    public void init(String output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("PMD.UseConcurrentHashMap")
    public void writeStructure(Map<String, List<TypeDefine>> structMap) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeLibrary(Collection<FuncInfo> functions, Map<String, List<String>> enumMap) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeNativeSize() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void writeFunction(BufferedWriter writer, FuncInfo info) throws IOException {
        String funcName = info.getName();
        String returnType = mapping.getProperty(funcName);
        if (returnType == null) {
            returnType = info.getReturnType().map(typedefMap, structs);
        }
        writer.append("\n    ").append(returnType).append(' ');
        writer.append(funcName).append('(');
        writeParameters(writer, funcName, info.getParameters());
        writer.append(");\n");
    }

    private void writeParameters(BufferedWriter writer, String funcName, List<Parameter> parameters) throws IOException {
        if (parameters != null) {
            boolean first = true;
            for (Parameter param : parameters) {
                if (first) {
                    first = false;
                } else {
                    writer.append(", ");
                }
                String paramName = param.getName();
                String type = mapping.getProperty(funcName + '.' + paramName);
                if (type == null) {
                    type = param.getType().map(typedefMap, structs);
                }
                if (!"void".equals(type)) {
                    writer.append(type).append(' ');
                    writer.append(paramName);
                }
            }
        }
    }

    private static void addImports(Set<String> importSet, String typeName) {
        switch(typeName) {
            case "ByReference":
            case "ByteByReference":
            case "DoubleByReference":
            case "FloatByReference":
            case "IntByReference":
            case "LongByReference":
            case "NativeLongByReference":
            case "PointerByReference":
            case "ShortByReference":
                importSet.add("com.sun.jna.ptr." + typeName);
                break;
            case "ByteBuffer":
            case "DoubleBuffer":
            case "FloatBuffer":
            case "IntBuffer":
            case "LongBuffer":
            case "ShortBuffer":
                importSet.add("java.nio." + typeName);
                break;
            default:
                break;
        }
    }
}
