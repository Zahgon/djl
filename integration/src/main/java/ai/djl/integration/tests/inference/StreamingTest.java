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
package ai.djl.integration.tests.inference;

import ai.djl.Model;
import ai.djl.inference.Predictor;
import ai.djl.inference.streaming.StreamingTranslator;
import ai.djl.inference.streaming.StreamingTranslator.StreamOutput;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Parameter.Type;
import ai.djl.nn.SequentialBlock;
import ai.djl.nn.core.Linear;
import ai.djl.training.initializer.Initializer;
import ai.djl.translate.TranslateException;
import ai.djl.translate.TranslatorContext;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;

@SuppressWarnings("PMD.TestClassWithoutTestCases")
public class StreamingTest {

    @Test
    public void testSequential() throws TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class TestTranslator implements StreamingTranslator<Double, Iterator<Double>> {

        @Override
        public NDList processInput(TranslatorContext ctx, Double input) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Iterator<Double> processOutput(TranslatorContext ctx, NDList list) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public StreamOutput<Iterator<Double>> processStreamOutput(TranslatorContext ctx, Stream<NDList> list) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Support getSupport() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A testing {@link Iterator} for a list with concurrent modification.
     *
     * @param <E> the list and iterator element type
     */
    private static class TestListIterator<E> implements Iterator<E> {

        List<E> lst;

        int index;

        public TestListIterator(List<E> lst) {
            this.lst = lst;
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public E next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
