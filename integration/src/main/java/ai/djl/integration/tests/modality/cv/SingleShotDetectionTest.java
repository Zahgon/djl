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

import ai.djl.basicmodelzoo.cv.object_detection.ssd.SingleShotDetection;
import ai.djl.integration.util.TestUtils;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.nn.Block;
import ai.djl.nn.SequentialBlock;
import ai.djl.training.ParameterStore;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SingleShotDetectionTest {

    @Test
    public void testClassPredictorBlocks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testAnchorPredictorBlocks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testDownSamplingBlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testSingleShotDetectionShape() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
