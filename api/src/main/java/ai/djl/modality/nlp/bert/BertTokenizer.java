/*
 * Copyright 2020 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.modality.nlp.bert;

import ai.djl.modality.nlp.preprocess.SimpleTokenizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * BertTokenizer is a class to help you encode question and paragraph sentence.
 */
public class BertTokenizer extends SimpleTokenizer {

    private static final Pattern PATTERN = Pattern.compile("(\\S+?)([.,?!])?(\\s+|$)");

    @Override
    public List<String> tokenize(String input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String tokenToString(List<String> tokens) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <E> List<E> pad(List<E> tokens, E padItem, int num) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BertToken encode(String question, String paragraph) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BertToken encode(String question, String paragraph, int maxLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
