/*
 * Copyright 2022 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
import ai.djl.util.Pair;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/**
 * A {@link TranslatorFactory} based on a {@link Translator} and it's {@link TranslatorOptions}.
 *
 * @param <IbaseT> the input type for the base translator
 * @param <ObaseT> the output type for the base translator
 */
@SuppressWarnings({ "PMD.GenericsNaming", "InterfaceTypeParameterName" })
public abstract class ExpansionTranslatorFactory<IbaseT, ObaseT> implements TranslatorFactory {

    @Override
    public Set<Pair<Type, Type>> getSupportedTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <I, O> Translator<I, O> newInstance(Class<I> input, Class<O> output, Model model, Map<String, ?> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    <I, O> Translator<I, O> newInstance(Class<I> input, Class<O> output, Translator<IbaseT, ObaseT> translator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExpandedTranslatorOptions withTranslator(Translator<IbaseT, ObaseT> translator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builds the base translator that can be expanded.
     *
     * @param model the {@link Model} that uses the {@link Translator}
     * @param arguments the configurations for a new {@code Translator} instance
     * @return a base translator that can be expanded to form the factory options
     */
    protected abstract Translator<IbaseT, ObaseT> buildBaseTranslator(Model model, Map<String, ?> arguments);

    /**
     * Returns the input type for the base translator.
     *
     * @return the input type for the base translator
     */
    public abstract Class<IbaseT> getBaseInputType();

    /**
     * Returns the output type for the base translator.
     *
     * @return the output type for the base translator
     */
    public abstract Class<ObaseT> getBaseOutputType();

    protected Map<Pair<Type, Type>, TranslatorExpansion<IbaseT, ObaseT>> getExpansions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Map<Type, Function<PreProcessor<IbaseT>, PreProcessor<?>>> getPreprocessorExpansions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Map<Type, Function<PostProcessor<ObaseT>, PostProcessor<?>>> getPostprocessorExpansions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Represents {@link TranslatorOptions} by applying expansions to a base {@link Translator}.
     */
    final class ExpandedTranslatorOptions implements TranslatorOptions {

        private Translator<IbaseT, ObaseT> translator;

        private ExpandedTranslatorOptions(Translator<IbaseT, ObaseT> translator) {
            this.translator = translator;
        }

        @Override
        public Set<Pair<Type, Type>> getOptions() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <I, O> Translator<I, O> option(Class<I> input, Class<O> output) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A function from a base translator to an expanded translator.
     *
     * @param <IbaseT> the base translator input type
     * @param <ObaseT> the base translator output type
     */
    @FunctionalInterface
    @SuppressWarnings({ "PMD.GenericsNaming", "InterfaceTypeParameterName" })
    public interface TranslatorExpansion<IbaseT, ObaseT> extends Function<Translator<IbaseT, ObaseT>, Translator<?, ?>> {
    }
}
