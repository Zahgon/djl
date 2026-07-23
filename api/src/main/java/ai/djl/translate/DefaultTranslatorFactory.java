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
package ai.djl.translate;

import ai.djl.Model;
import ai.djl.modality.cv.translator.ImageClassificationTranslatorFactory;
import ai.djl.ndarray.NDList;
import ai.djl.util.Pair;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * A default implementation of {@link TranslatorFactory}.
 */
public class DefaultTranslatorFactory implements TranslatorFactory {

    protected Map<Pair<Type, Type>, Translator<?, ?>> translators;

    private ServingTranslatorFactory servingTranslatorFactory = new ServingTranslatorFactory();

    private ImageClassificationTranslatorFactory imageClassificationTranslatorFactory = new ImageClassificationTranslatorFactory();

    public <I, O> void registerTranslator(Class<I> input, Class<O> output, Translator<I, O> translator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<Pair<Type, Type>> getSupportedTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isSupported(Class<?> input, Class<?> output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <I, O> Translator<I, O> newInstance(Class<I> input, Class<O> output, Model model, Map<String, ?> arguments) throws TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
