/*
 * Copyright 2020 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.integration.tests.model_zoo;

import ai.djl.Application;
import ai.djl.MalformedModelException;
import ai.djl.ModelException;
import ai.djl.inference.Predictor;
import ai.djl.integration.util.TestUtils;
import ai.djl.modality.Classifications;
import ai.djl.modality.Classifications.Classification;
import ai.djl.modality.Input;
import ai.djl.modality.Output;
import ai.djl.modality.cv.Image;
import ai.djl.modality.cv.ImageFactory;
import ai.djl.modality.cv.output.DetectedObjects;
import ai.djl.modality.cv.util.NDImageUtils;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.repository.zoo.Criteria;
import ai.djl.repository.zoo.ModelNotFoundException;
import ai.djl.repository.zoo.ZooModel;
import ai.djl.translate.TranslateException;
import ai.djl.translate.Translator;
import ai.djl.util.JsonUtils;
import ai.djl.util.Utils;
import ai.djl.util.ZipUtils;
import com.google.gson.reflect.TypeToken;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

public class CustomTranslatorTest {

    private Path modelDir = Paths.get("build/models/mlp");

    private byte[] data;

    @BeforeClass
    public void setup() throws IOException, ModelNotFoundException, MalformedModelException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @AfterClass
    public void tearDown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testImageClassificationTranslator() throws IOException, ModelException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testSsdTranslator() throws IOException, ModelException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void runImageClassification(Application application, Map<String, Object> arguments, String translatorName) throws IOException, ModelException, TranslateException {
        Criteria<Input, Output> criteria = Criteria.builder().setTypes(Input.class, Output.class).optApplication(application).optArguments(arguments).optModelPath(modelDir).optEngine(TestUtils.getEngine()).build();
        try (ZooModel<Input, Output> model = criteria.loadModel();
            Predictor<Input, Output> predictor = model.newPredictor()) {
            Translator<Input, Output> translator = model.getTranslator();
            Assert.assertEquals(translator.getClass().getSimpleName(), translatorName);
            Input input = new Input();
            input.add("data", data);
            Output output = predictor.predict(input);
            Assert.assertEquals(output.getCode(), 200);
            String content = output.getAsString(0);
            Type type = new TypeToken<List<Classification>>() {
            }.getType();
            List<Classification> result = JsonUtils.GSON.fromJson(content, type);
            Assert.assertEquals(result.get(0).getClassName(), "0");
        }
    }

    private void runRawTranslator() throws IOException, ModelException, TranslateException {
        Criteria<Input, Output> criteria = Criteria.builder().setTypes(Input.class, Output.class).optModelPath(modelDir).optEngine(TestUtils.getEngine()).build();
        try (ZooModel<Input, Output> model = criteria.loadModel();
            Predictor<Input, Output> predictor = model.newPredictor()) {
            NDManager manager = model.getNDManager();
            // manually pre process
            ByteArrayInputStream is = new ByteArrayInputStream(data);
            Image image = ImageFactory.getInstance().fromInputStream(is);
            NDArray array = image.toNDArray(manager, Image.Flag.GRAYSCALE);
            array = NDImageUtils.toTensor(array).expandDims(0);
            NDList list = new NDList(array);
            Input input = new Input();
            input.add(list);
            Output output = predictor.predict(input);
            Assert.assertEquals(output.getCode(), 200);
            // manually post process
            list = output.getDataAsNDList(manager);
            NDArray probabilities = list.singletonOrThrow().get(0).softmax(0);
            List<String> classes = model.getArtifact("synset.txt", Utils::readLines);
            Classifications result = new Classifications(classes, probabilities);
            Assert.assertEquals(result.best().getClassName(), "0");
        }
    }
}
