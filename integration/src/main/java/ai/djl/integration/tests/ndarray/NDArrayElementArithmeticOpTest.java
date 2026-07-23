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
package ai.djl.integration.tests.ndarray;

import ai.djl.Model;
import ai.djl.integration.util.TestUtils;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Blocks;
import ai.djl.nn.Parameter;
import ai.djl.testing.Assertions;
import ai.djl.training.DefaultTrainingConfig;
import ai.djl.training.GradientCollector;
import ai.djl.training.Trainer;
import ai.djl.training.initializer.Initializer;
import ai.djl.training.loss.Loss;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.function.BiFunction;
import java.util.function.Function;

public class NDArrayElementArithmeticOpTest {

    private void testCornerCase(NDManager manager, BiFunction<NDArray, NDArray, NDArray> arrayArithmeticOp, BiFunction<Float, Float, Float> arithmeticOp, boolean inplace) {
        // test scalar with scalar
        float x1 = 10f;
        float x2 = 2f;
        NDArray array1 = manager.create(x1);
        NDArray array2 = manager.create(x2);
        NDArray result = arrayArithmeticOp.apply(array1, array2);
        Assertions.assertAlmostEquals(result.getFloat(), arithmeticOp.apply(x1, x2));
        if (inplace) {
            Assertions.assertSame(array1, result);
        } else {
            // other cases only apply to non inplace test
            // test NDArray with scalar
            x2 = 5f;
            float y = arithmeticOp.apply(x1, x2);
            array1 = manager.create(new float[] { x1, x1 });
            array2 = manager.create(x2);
            NDArray expected = manager.create(new float[] { y, y });
            Assertions.assertAlmostEquals(arrayArithmeticOp.apply(array1, array2), expected);
            // test zero-dim with zero-dim
            array1 = manager.create(new Shape(4, 0, 1));
            array2 = manager.create(new Shape(1, 0));
            expected = manager.create(new Shape(4, 0, 0));
            Assert.assertEquals(arrayArithmeticOp.apply(array1, array2), expected);
            // test NDArray with zero-dim
            array1 = manager.create(new float[] { 10f });
            array2 = manager.create(new Shape(2, 0, 3));
            expected = manager.create(new Shape(2, 0, 3));
            Assert.assertEquals(arrayArithmeticOp.apply(array1, array2), expected);
        }
    }

    private void testReverseCornerCase(NDManager manager, NDArray scalarNDArray, Function<NDArray, NDArray> arrayArithmeticOp, BiFunction<Float, Float, Float> arithmeticOp, boolean inplace) {
        // scalar with number
        float x1 = scalarNDArray.getFloat();
        float x2 = 2f;
        NDArray ndArray2 = manager.create(x2);
        NDArray result = arrayArithmeticOp.apply(ndArray2);
        Assert.assertEquals(result.getFloat(), arithmeticOp.apply(x1, x2));
        if (inplace) {
            Assertions.assertSame(scalarNDArray, result);
        }
    }

    private void testScalarCornerCase(NDManager manager, BiFunction<NDArray, Number, NDArray> arrayArithmeticOp, BiFunction<Float, Float, Float> arithmeticOp, boolean inplace) {
        // scalar with number
        float x1 = 20f;
        float x2 = 4f;
        NDArray ndArray = manager.create(x1);
        NDArray result = arrayArithmeticOp.apply(ndArray, x2);
        Assertions.assertAlmostEquals(result.getFloat(), arithmeticOp.apply(x1, x2));
        if (inplace) {
            Assertions.assertSame(ndArray, result);
        } else {
            // zero-dim with number
            ndArray = manager.create(new Shape(2, 0));
            NDArray expected = manager.create(new Shape(2, 0));
            Assert.assertEquals(arrayArithmeticOp.apply(ndArray, x2), expected);
        }
    }

    private void testReverseScalarCornerCase(NDManager manager, BiFunction<Number, NDArray, NDArray> arrayArithmeticOp, BiFunction<Float, Float, Float> arithmeticOp, boolean inplace) {
        // number with scalar
        float x1 = 9f;
        float x2 = 3f;
        NDArray ndArray = manager.create(x1);
        NDArray result = arrayArithmeticOp.apply(x2, ndArray);
        Assertions.assertAlmostEquals(result.getFloat(), arithmeticOp.apply(x2, x1));
        if (inplace) {
            Assertions.assertSame(ndArray, result);
        } else {
            // number with zero-dim
            ndArray = manager.create(new Shape(0, 2, 3));
            NDArray expected = manager.create(new Shape(0, 2, 3));
            Assert.assertEquals(arrayArithmeticOp.apply(x2, ndArray), expected);
        }
    }

    @Test
    public void testAddScalar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testAddNDArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testSubScalar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testSubNDArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testReverseSubScalar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testReverseSubNDArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testMulScalar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testMulNDArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testDot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testMatMul() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testBatchMatMul() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testDivScalar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testDivNDArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testReverseDivScalar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testReverseDivNDArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testModScalar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testModNDArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testReverseModScalar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testReverseModNDArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testPowScalar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testPowNDArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testReversePowScalar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testXLogYNDArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testBatchDot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
