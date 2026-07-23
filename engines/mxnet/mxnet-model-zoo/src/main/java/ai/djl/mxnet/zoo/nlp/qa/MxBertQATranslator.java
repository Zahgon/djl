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
package ai.djl.mxnet.zoo.nlp.qa;

import ai.djl.Model;
import ai.djl.modality.nlp.DefaultVocabulary;
import ai.djl.modality.nlp.Vocabulary;
import ai.djl.modality.nlp.bert.BertToken;
import ai.djl.modality.nlp.bert.BertTokenizer;
import ai.djl.modality.nlp.qa.QAInput;
import ai.djl.modality.nlp.translator.QATranslator;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.Shape;
import ai.djl.translate.ArgumentsUtil;
import ai.djl.translate.Batchifier;
import ai.djl.translate.TranslatorContext;
import ai.djl.util.JsonUtils;
import ai.djl.util.Utils;
import com.google.gson.annotations.SerializedName;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * The translator for MXNet BERT QA model.
 */
public class MxBertQATranslator extends QATranslator {

    private List<String> tokens;

    private Vocabulary vocabulary;

    private BertTokenizer tokenizer;

    private int seqLength;

    MxBertQATranslator(Builder builder) {
        super(builder);
        seqLength = builder.seqLength;
    }

    @Override
    public void prepare(TranslatorContext ctx) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Batchifier getBatchifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList processInput(TranslatorContext ctx, QAInput input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String processOutput(TranslatorContext ctx, NDList list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder(Map<String, ?> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder for Bert QA translator.
     */
    public static class Builder extends BaseBuilder<Builder> {

        private int seqLength;

        public Builder setSeqLength(int seqLength) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Builder self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected MxBertQATranslator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class VocabParser {

        @SerializedName("idx_to_token")
        List<String> idx2token;

        public static List<String> parseToken(URL url) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
