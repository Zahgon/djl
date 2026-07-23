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
package ai.djl.examples.inference.nlp;

import ai.djl.MalformedModelException;
import ai.djl.ModelException;
import ai.djl.huggingface.tokenizers.Encoding;
import ai.djl.huggingface.tokenizers.HuggingFaceTokenizer;
import ai.djl.inference.Predictor;
import ai.djl.modality.nlp.generate.CausalLMOutput;
import ai.djl.modality.nlp.generate.SearchConfig;
import ai.djl.modality.nlp.generate.TextGenerator;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.repository.zoo.Criteria;
import ai.djl.repository.zoo.ModelNotFoundException;
import ai.djl.repository.zoo.ZooModel;
import ai.djl.translate.DeferredTranslatorFactory;
import ai.djl.translate.TranslateException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;

public final class TextGeneration {

    private static final Logger logger = LoggerFactory.getLogger(TextGeneration.class);

    private TextGeneration() {
    }

    public static void main(String[] args) throws ModelNotFoundException, MalformedModelException, IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String generateTextWithPyTorchGreedy() throws ModelNotFoundException, MalformedModelException, IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String[] generateTextWithPyTorchContrastive() throws ModelNotFoundException, MalformedModelException, IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String[] generateTextWithPyTorchBeam() throws ModelNotFoundException, MalformedModelException, IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String[] generateTextWithOnnxRuntimeBeam() throws ModelException, IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDArray encodeWithPadding(NDManager manager, HuggingFaceTokenizer tokenizer, String[] inputs, long padTokenId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String[] decodeWithOffset(HuggingFaceTokenizer tokenizer, NDArray outputIds, NDArray offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
