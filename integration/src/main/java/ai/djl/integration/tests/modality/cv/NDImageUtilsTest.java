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
package ai.djl.integration.tests.modality.cv;

import ai.djl.integration.util.TestUtils;
import ai.djl.modality.cv.Image;
import ai.djl.modality.cv.util.NDImageUtils;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.index.NDIndex;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.testing.Assertions;
import ai.djl.util.cuda.CudaUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NDImageUtilsTest {

    @Test
    public void testNormalize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testToTensor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testResize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testCrop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testRandomCrop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testRandomFlip() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testRandomColor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
