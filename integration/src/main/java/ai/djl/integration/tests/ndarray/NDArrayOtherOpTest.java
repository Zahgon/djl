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

import ai.djl.engine.Engine;
import ai.djl.engine.EngineException;
import ai.djl.integration.util.TestUtils;
import ai.djl.ndarray.LazyNDArray;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrays;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.index.NDIndex;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.testing.Assertions;
import ai.djl.training.GradientCollector;
import ai.djl.util.Hex;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.nio.FloatBuffer;

public class NDArrayOtherOpTest {

    @Test
    public void testCopyTo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testNonZero() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testAny() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testNone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testCountNonzero() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testIsNaN() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testIntern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testBooleanMask() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testSetBoolean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testSequenceMask() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testSequenceMaskWithScalarInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testSequenceMaskWithScalarSequenceLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testArgSort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test(expectedExceptions = EngineException.class)
    public void testSort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testSoftmax() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testLogSoftmax() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testCumsum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testDiagonal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testTile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testRepeat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testClip() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testSwapAxes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testFlip() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testTranspose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testRot90() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testBroadcast() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test(expectedExceptions = { IllegalArgumentException.class, EngineException.class })
    public void testArgMax() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test(expectedExceptions = { IllegalArgumentException.class, EngineException.class })
    public void testArgMin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testEncodeDecode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testErfinv() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testErf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testInverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testNorm() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testOneHot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testNormalize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testStopGradient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testFft() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testIfft() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testRfft() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testIrfft() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testStft() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testFft2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testIfft2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testConj() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
