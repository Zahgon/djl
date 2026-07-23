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
package ai.djl.integration.tests.nn;

import ai.djl.Application;
import ai.djl.MalformedModelException;
import ai.djl.Model;
import ai.djl.ModelException;
import ai.djl.inference.Predictor;
import ai.djl.integration.util.TestUtils;
import ai.djl.modality.Classifications;
import ai.djl.modality.cv.Image;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Block;
import ai.djl.nn.BlockFactory;
import ai.djl.nn.SequentialBlock;
import ai.djl.nn.SymbolBlock;
import ai.djl.nn.core.Linear;
import ai.djl.repository.zoo.Criteria;
import ai.djl.repository.zoo.ModelNotFoundException;
import ai.djl.repository.zoo.ZooModel;
import ai.djl.training.ParameterStore;
import ai.djl.training.util.ProgressBar;
import ai.djl.translate.TranslateException;
import ai.djl.util.Utils;
import ai.djl.util.ZipUtils;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;

public class BlockFactoryTest {

    @Test
    public void testBlockFactoryLoadingFromZip() throws ModelException, IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Path prepareModel(Path savedDir) throws IOException, ModelException {
        TestBlockFactory factory = new TestBlockFactory();
        try (Model model = factory.getRemoveLastBlockModel();
            NDManager manager = NDManager.newBaseManager(TestUtils.getEngine())) {
            Block block = model.getBlock();
            block.forward(new ParameterStore(manager, true), new NDList(manager.ones(new Shape(1, 3, 32, 32))), true);
            model.save(savedDir, "exported");
        }
        Path classDir = savedDir.resolve("classes/ai/djl/integration/tests/nn");
        Files.createDirectories(classDir);
        Files.copy(Paths.get("build/classes/java/main/ai/djl/integration/tests/nn/BlockFactoryTest$TestBlockFactory.class"), classDir.resolve("BlockFactoryTest$TestBlockFactory.class"));
        Path zipPath = Paths.get("build/testBlockFactory" + TestUtils.getEngine() + ".zip");
        Files.deleteIfExists(zipPath);
        ZipUtils.zip(savedDir, zipPath, false);
        return zipPath;
    }

    @SuppressWarnings("PMD.TestClassWithoutTestCases")
    public static class TestBlockFactory implements BlockFactory {

        private static final long serialVersionUID = 1234567L;

        @Override
        public Block newBlock(Model model, Path modelPath, Map<String, ?> arguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Model getRemoveLastBlockModel() throws MalformedModelException, ModelNotFoundException, IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
