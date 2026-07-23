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
import ai.djl.modality.Input;
import ai.djl.modality.Output;
import ai.djl.ndarray.BytesSupplier;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.util.ClassLoaderUtils;
import ai.djl.util.JsonUtils;
import ai.djl.util.Pair;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * A {@link TranslatorFactory} that creates a {@code RawTranslator} instance.
 */
public class NoopServingTranslatorFactory implements TranslatorFactory {

    @Override
    public Set<Pair<Type, Type>> getSupportedTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <I, O> Translator<I, O> newInstance(Class<I> input, Class<O> output, Model model, Map<String, ?> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class NoopServingTranslator implements Translator<Input, Output> {

        private static final String CSV_TRANSLATOR = "ai.djl.basicdataset.tabular.CsvTranslator";

        private Batchifier batchifier;

        private Translator<String, String> csvTranslator;

        @SuppressWarnings("unchecked")
        NoopServingTranslator(Batchifier batchifier) {
            this.batchifier = batchifier;
            ClassLoader cl = ClassLoaderUtils.getContextClassLoader();
            csvTranslator = (Translator<String, String>) ClassLoaderUtils.initClass(cl, Translator.class, CSV_TRANSLATOR);
        }

        @Override
        public Batchifier getBatchifier() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public NDList processInput(TranslatorContext ctx, Input input) throws Exception {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings("unchecked")
        public Output processOutput(TranslatorContext ctx, NDList list) throws Exception {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private NDList toNDList(NDManager manager, JsonElement element) {
            JsonElement e = element.getAsJsonArray().get(0);
            if (e.isJsonArray()) {
                float[][] array = JsonUtils.GSON.fromJson(element, float[][].class);
                return new NDList(manager.create(array));
            } else {
                float[] array = JsonUtils.GSON.fromJson(element, float[].class);
                return new NDList(manager.create(array));
            }
        }

        private List<Object> toList(NDArray array) {
            Number[] data = array.toArray();
            long[] shape = array.getShape().getShape();
            return toList(Arrays.asList(data).iterator(), shape, 0);
        }

        private List<Object> toList(Iterator<Number> data, long[] shape, int pos) {
            List<Object> ret = new ArrayList<>();
            if (pos == shape.length - 1) {
                for (int i = 0; i < shape[pos]; ++i) {
                    ret.add(data.next());
                }
                return ret;
            }
            for (int i = 0; i < shape[pos]; ++i) {
                ret.add(toList(data, shape, pos + 1));
            }
            return ret;
        }
    }
}
