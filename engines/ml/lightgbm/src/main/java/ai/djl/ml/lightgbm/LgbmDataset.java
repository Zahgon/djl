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
package ai.djl.ml.lightgbm;

import ai.djl.ml.lightgbm.jni.JniUtils;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDArrayAdapter;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import com.microsoft.ml.lightgbm.SWIGTYPE_p_p_void;
import java.nio.ByteBuffer;
import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicReference;

/**
 * A special {@link NDArray} used by LightGBM for training models.
 */
public class LgbmDataset extends NDArrayAdapter {

    private AtomicReference<SWIGTYPE_p_p_void> handle;

    // Track Dataset source for inference calls
    private SrcType srcType;

    private Path srcFile;

    private NDArray srcArray;

    LgbmDataset(NDManager manager, NDManager alternativeManager, LgbmNDArray array) {
        super(manager, alternativeManager, array.getShape(), array.getDataType(), NDManager.nextUid());
        srcType = SrcType.ARRAY;
        srcArray = array;
        handle = new AtomicReference<>();
    }

    LgbmDataset(NDManager manager, NDManager alternativeManager, Path file) {
        super(manager, alternativeManager, null, DataType.FLOAT32, NDManager.nextUid());
        srcType = SrcType.FILE;
        srcFile = file;
        handle = new AtomicReference<>();
    }

    public SWIGTYPE_p_p_void getHandle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Shape getShape() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SrcType getSrcType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Path getSrcFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray getSrcArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LgbmNDArray getSrcArrayConverted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void intern(NDArray replaced) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void detach() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ByteBuffer toByteBuffer(boolean tryDirect) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The type of data used to create the {@link LgbmDataset}.
     */
    public enum SrcType {

        FILE, ARRAY
    }
}
