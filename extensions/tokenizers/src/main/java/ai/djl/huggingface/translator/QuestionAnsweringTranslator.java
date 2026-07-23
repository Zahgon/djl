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
package ai.djl.huggingface.translator;

import ai.djl.huggingface.tokenizers.Encoding;
import ai.djl.huggingface.tokenizers.HuggingFaceTokenizer;
import ai.djl.modality.nlp.qa.QAInput;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.index.NDIndex;
import ai.djl.translate.ArgumentsUtil;
import ai.djl.translate.Batchifier;
import ai.djl.translate.Translator;
import ai.djl.translate.TranslatorContext;
import ai.djl.util.JsonUtils;
import ai.djl.util.PairList;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * The translator for Huggingface question answering model.
 */
public class QuestionAnsweringTranslator implements Translator<QAInput, String> {

    private HuggingFaceTokenizer tokenizer;

    private boolean includeTokenTypes;

    private boolean int32;

    private Batchifier batchifier;

    private boolean detail;

    QuestionAnsweringTranslator(HuggingFaceTokenizer tokenizer, boolean includeTokenTypes, boolean int32, Batchifier batchifier, boolean detail) {
        this.tokenizer = tokenizer;
        this.includeTokenTypes = includeTokenTypes;
        this.int32 = int32;
        this.batchifier = batchifier;
        this.detail = detail;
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
    public NDList batchProcessInput(TranslatorContext ctx, List<QAInput> inputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String processOutput(TranslatorContext ctx, NDList list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> batchProcessOutput(TranslatorContext ctx, NDList list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String decode(NDList list, Encoding encoding) {
        NDArray startLogits = list.get(0);
        NDArray endLogits = list.get(1);
        if ("PyTorch".equals(startLogits.getManager().getEngine().getEngineName())) {
            // PyTorch InferenceMode tensor is read only, must clone it
            startLogits = startLogits.duplicate();
            endLogits = endLogits.duplicate();
        }
        // Exclude non-context tokens (question tokens and special tokens)
        // sequenceId: -1 = special tokens, 0 = question, 1 = context
        long[] sequenceIds = encoding.getSequenceIds();
        List<Integer> undesired = new ArrayList<>();
        for (int i = 0; i < sequenceIds.length; ++i) {
            if (sequenceIds[i] != 1) {
                undesired.add(i);
            }
        }
        int[] idx = undesired.stream().mapToInt(Integer::intValue).toArray();
        NDIndex ndIndex = new NDIndex("{}", list.getManager().create(idx));
        startLogits.set(ndIndex, -100000f);
        endLogits.set(ndIndex, -100000f);
        if (detail) {
            // normalize with safety check for division by zero
            startLogits = startLogits.sub(startLogits.max()).exp();
            float startSum = startLogits.sum().getFloat();
            if (startSum <= 0) {
                throw new IllegalArgumentException("No valid answer span found in context. " + "Ensure the paragraph/context contains relevant information.");
            }
            startLogits = startLogits.div(startSum);
            endLogits = endLogits.sub(endLogits.max()).exp();
            float endSum = endLogits.sum().getFloat();
            if (endSum <= 0) {
                throw new IllegalArgumentException("No valid answer span found in context. " + "Ensure the paragraph/context contains relevant information.");
            }
            endLogits = endLogits.div(endSum);
        }
        int startIdx = (int) startLogits.argMax().getLong();
        int endIdx = (int) endLogits.argMax().getLong();
        // Check if valid answer span exists
        if (startLogits.getFloat(startIdx) <= -100000f || endLogits.getFloat(endIdx) <= -100000f) {
            throw new IllegalArgumentException("No valid answer span found in context. " + "Ensure the paragraph/context contains relevant information.");
        }
        if (startIdx > endIdx) {
            int tmp = startIdx;
            startIdx = endIdx;
            endIdx = tmp;
            NDArray tmpArray = startLogits;
            startLogits = endLogits;
            endLogits = tmpArray;
        }
        long[] indices = encoding.getIds();
        int len = endIdx - startIdx + 1;
        long[] ids = new long[len];
        System.arraycopy(indices, startIdx, ids, 0, len);
        String answer = tokenizer.decode(ids).trim();
        if (detail) {
            float score = startLogits.getFloat(startIdx) * endLogits.getFloat(endIdx);
            Map<String, Object> dict = new ConcurrentHashMap<>();
            dict.put("score", score);
            dict.put("start", startIdx);
            dict.put("end", endIdx);
            dict.put("answer", answer);
            return JsonUtils.toJson(dict);
        }
        return answer;
    }

    public static Builder builder(HuggingFaceTokenizer tokenizer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder(HuggingFaceTokenizer tokenizer, Map<String, ?> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The builder for question answering translator.
     */
    public static final class Builder {

        private HuggingFaceTokenizer tokenizer;

        private boolean includeTokenTypes;

        private boolean int32;

        private Batchifier batchifier = Batchifier.STACK;

        private boolean detail;

        Builder(HuggingFaceTokenizer tokenizer) {
            this.tokenizer = tokenizer;
        }

        public Builder optIncludeTokenTypes(boolean includeTokenTypes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optInt32(boolean int32) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optBatchifier(Batchifier batchifier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optDetail(boolean detail) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void configure(Map<String, ?> arguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public QuestionAnsweringTranslator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
