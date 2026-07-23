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
package ai.djl.modality.nlp.translator;

import ai.djl.modality.nlp.qa.QAInput;
import ai.djl.translate.ArgumentsUtil;
import ai.djl.translate.Batchifier;
import ai.djl.translate.Translator;
import java.util.Locale;
import java.util.Map;

/**
 * An abstract class to define the question answering translator.
 */
public abstract class QATranslator implements Translator<QAInput, String> {

    protected Batchifier batchifier;

    protected String tokenizerName;

    protected String vocab;

    protected Locale locale;

    protected boolean toLowerCase;

    protected boolean includeTokenTypes;

    protected boolean padding;

    protected boolean truncation;

    protected int maxLength;

    protected int maxLabels;

    protected QATranslator(BaseBuilder<?> builder) {
        this.batchifier = builder.batchifier;
        this.tokenizerName = builder.tokenizerName;
        this.vocab = builder.vocab;
        this.locale = builder.locale;
        this.toLowerCase = builder.toLowerCase;
        this.includeTokenTypes = builder.includeTokenTypes;
        this.padding = builder.padding;
        this.truncation = builder.truncation;
        this.maxLength = builder.maxLength;
        this.maxLabels = builder.maxLabels;
    }

    @Override
    public Batchifier getBatchifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder for question answering translator.
     */
    @SuppressWarnings("rawtypes")
    public abstract static class BaseBuilder<T extends BaseBuilder> {

        Batchifier batchifier = Batchifier.STACK;

        String tokenizerName;

        String vocab = "vocab.txt";

        Locale locale = Locale.ROOT;

        boolean toLowerCase;

        boolean includeTokenTypes;

        boolean padding;

        boolean truncation;

        int maxLength = 128;

        int maxLabels;

        public T optBatchifier(Batchifier batchifier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optTokenizer(String tokenizer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optVocab(String vocab) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optLocale(String locale) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optToLowerCase(boolean toLowerCase) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optIncludeTokenTypes(boolean includeTokenTypes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optPadding(boolean padding) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optTruncation(boolean truncation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optMaxLength(int maxLength) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T optMaxLabels(int maxLabels) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void configure(Map<String, ?> arguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected abstract T self();
    }
}
