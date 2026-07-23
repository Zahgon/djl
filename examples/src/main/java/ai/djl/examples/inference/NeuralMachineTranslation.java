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
package ai.djl.examples.inference;

import ai.djl.ModelException;
import ai.djl.engine.Engine;
import ai.djl.modality.nlp.preprocess.PunctuationSeparator;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Block;
import ai.djl.repository.zoo.Criteria;
import ai.djl.repository.zoo.ZooModel;
import ai.djl.training.ParameterStore;
import ai.djl.translate.TranslateException;
import ai.djl.util.JsonUtils;
import ai.djl.util.Utils;
import com.google.gson.reflect.TypeToken;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.nio.FloatBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class NeuralMachineTranslation {

    private static final Logger logger = LoggerFactory.getLogger(NeuralMachineTranslation.class);

    private static final int HIDDEN_SIZE = 256;

    private static final int EOS_TOKEN = 1;

    private static final int MAX_LENGTH = 50;

    private NeuralMachineTranslation() {
    }

    public static void main(String[] args) throws ModelException, IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void predict() throws ModelException, TranslateException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ZooModel<NDList, NDList> getEncoderModel() throws ModelException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ZooModel<NDList, NDList> getDecoderModel() throws ModelException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList predictEncoder(String text, ZooModel<NDList, NDList> model, Map<String, Long> wrd2idx, NDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String predictDecoder(NDList toDecode, ZooModel<NDList, NDList> model, Map<String, String> idx2wrd, NDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
