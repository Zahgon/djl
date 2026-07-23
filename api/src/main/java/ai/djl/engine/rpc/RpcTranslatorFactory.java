/*
 * Copyright 2025 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.engine.rpc;

import ai.djl.Model;
import ai.djl.inference.streaming.ChunkedBytesSupplier;
import ai.djl.modality.Input;
import ai.djl.modality.Output;
import ai.djl.ndarray.BytesSupplier;
import ai.djl.translate.TranslateException;
import ai.djl.translate.Translator;
import ai.djl.translate.TranslatorFactory;
import ai.djl.util.JsonUtils;
import ai.djl.util.Pair;
import java.io.IOException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/**
 * A {@link TranslatorFactory} that creates an {@link RpcTranslator}.
 */
public class RpcTranslatorFactory implements TranslatorFactory {

    private TypeConverter<?, ?> converter;

    private Set<Pair<Type, Type>> supportedTypes;

    /**
     * Constructs a {@code RpcTranslatorFactory} instance.
     */
    public RpcTranslatorFactory() {
        supportedTypes = Collections.emptySet();
    }

    /**
     * Constructs a {@code RpcTranslatorFactory} instance.
     *
     * @param converter the {@code TypeConverter}
     */
    public RpcTranslatorFactory(TypeConverter<?, ?> converter) {
        this.converter = converter;
        supportedTypes = Collections.singleton(converter.getSupportedType());
    }

    @Override
    @SuppressWarnings("unchecked")
    public <I, O> Translator<I, O> newInstance(Class<I> input, Class<O> output, Model model, Map<String, ?> arguments) throws TranslateException {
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

    private static final class DefaultTypeConverter<I, O> implements TypeConverter<I, O> {

        private Class<I> input;

        private Class<O> output;

        private Method fromJson;

        private Method fromJsonStream;

        DefaultTypeConverter(Class<I> input, Class<O> output) {
            this.input = input;
            this.output = output;
            try {
                fromJsonStream = output.getDeclaredMethod("fromJson", Iterator.class);
            } catch (ReflectiveOperationException e) {
                // ignore
            }
            try {
                fromJson = output.getDeclaredMethod("fromJson", String.class);
            } catch (ReflectiveOperationException e) {
                // ignore
            }
        }

        @Override
        public Pair<Type, Type> getSupportedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Input toInput(I in) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings("unchecked")
        public O fromOutput(Output out) throws TranslateException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class ChunkIterator implements Iterator<String> {

        private ChunkedBytesSupplier cbs;

        private boolean error;

        ChunkIterator(ChunkedBytesSupplier cbs) {
            this.cbs = cbs;
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
