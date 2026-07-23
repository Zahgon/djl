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

import ai.djl.mxnet.jnarator.parser.CBaseListener;
import ai.djl.mxnet.jnarator.parser.CLexer;
import ai.djl.mxnet.jnarator.parser.CParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeWalker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class JnaParser {

    static final Logger logger = LoggerFactory.getLogger(Main.class);

    Map<String, List<TypeDefine>> structMap;

    Map<String, List<String>> enumMap;

    List<FuncInfo> functions;

    Map<String, TypeDefine> typedefMap;

    private Set<String> functionNames;

    public JnaParser() {
        structMap = new LinkedHashMap<>();
        enumMap = new LinkedHashMap<>();
        functions = new ArrayList<>();
        typedefMap = new LinkedHashMap<>();
        functionNames = new HashSet<>();
    }

    public void parse(String headerFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void parseStructFields(List<TypeDefine> fields, ParseTree tree) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void parseEnum(List<String> fields, ParseTree ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, List<TypeDefine>> getStructMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, List<String>> getEnumMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<FuncInfo> getFunctions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, TypeDefine> getTypedefMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean checkDuplicate(FuncInfo function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
