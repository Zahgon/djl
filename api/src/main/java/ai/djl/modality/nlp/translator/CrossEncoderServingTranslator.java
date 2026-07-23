/*
 * Copyright 2023 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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

import ai.djl.modality.Input;
import ai.djl.modality.Output;
import ai.djl.ndarray.BytesSupplier;
import ai.djl.ndarray.NDList;
import ai.djl.translate.Batchifier;
import ai.djl.translate.TranslateException;
import ai.djl.translate.Translator;
import ai.djl.translate.TranslatorContext;
import ai.djl.util.JsonUtils;
import ai.djl.util.PairList;
import ai.djl.util.StringPair;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.util.ArrayList;
import java.util.List;

/**
 * A {@link Translator} that can handle generic cross encoder {@link Input} and {@link Output}.
 */
public class CrossEncoderServingTranslator implements Translator<Input, Output> {

    private Translator<StringPair, float[]> translator;

    /**
     * Constructs a {@code CrossEncoderServingTranslator} instance.
     *
     * @param translator a {@code Translator} processes question answering input
     */
    public CrossEncoderServingTranslator(Translator<StringPair, float[]> translator) {
        this.translator = translator;
    }

    @Override
    public void prepare(TranslatorContext ctx) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList processInput(TranslatorContext ctx, Input input) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("PMD.SignatureDeclareThrowsException")
    public NDList batchProcessInput(TranslatorContext ctx, List<Input> inputs) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Output processOutput(TranslatorContext ctx, NDList list) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("PMD.SignatureDeclareThrowsException")
    public List<Output> batchProcessOutput(TranslatorContext ctx, NDList list) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class ReRankingInput {

        private StringPair pair;

        private List<StringPair> batch;

        ReRankingInput(StringPair pair) {
            this.pair = pair;
        }

        ReRankingInput(List<StringPair> batch) {
            this.batch = batch;
        }

        static ReRankingInput parseInput(Input input) throws TranslateException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static StringPair parseStringPair(JsonObject json) throws TranslateException {
            JsonElement text = json.get("text");
            JsonElement textPair = json.get("text_pair");
            if (text != null && textPair != null) {
                return new StringPair(text.getAsString(), textPair.getAsString());
            }
            JsonElement key = json.get("key");
            JsonElement value = json.get("value");
            if (key != null && value != null) {
                return new StringPair(key.getAsString(), value.getAsString());
            }
            throw new TranslateException("Missing text or text_pair in json.");
        }
    }
}
