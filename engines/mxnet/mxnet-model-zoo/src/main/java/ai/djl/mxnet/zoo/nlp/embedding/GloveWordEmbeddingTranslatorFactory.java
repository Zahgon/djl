/*
 * Copyright 2021 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.mxnet.zoo.nlp.embedding;

import ai.djl.Model;
import ai.djl.ndarray.NDList;
import ai.djl.nn.core.Embedding;
import ai.djl.translate.ArgumentsUtil;
import ai.djl.translate.Translator;
import ai.djl.translate.TranslatorContext;
import ai.djl.translate.TranslatorFactory;
import ai.djl.util.Pair;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/**
 * A {@link TranslatorFactory} that creates a {@link GloveWordEmbeddingTranslator} instance.
 */
public class GloveWordEmbeddingTranslatorFactory implements TranslatorFactory {

    @Override
    public Set<Pair<Type, Type>> getSupportedTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <I, O> Translator<I, O> newInstance(Class<I> input, Class<O> output, Model model, Map<String, ?> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class GloveWordEmbeddingTranslator implements Translator<String, NDList> {

        private String unknownToken;

        private Embedding<String> embedding;

        public GloveWordEmbeddingTranslator(String unknownToken) {
            this.unknownToken = unknownToken;
        }

        @Override
        @SuppressWarnings("unchecked")
        public void prepare(TranslatorContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NDList processOutput(TranslatorContext ctx, NDList list) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NDList processInput(TranslatorContext ctx, String input) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
