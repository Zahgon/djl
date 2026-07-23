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
package ai.djl.fasttext.jni;

import ai.djl.modality.Classifications;
import ai.djl.util.NativeResource;
import java.util.ArrayList;
import java.util.List;

/**
 * A class containing utilities to interact with the fastText JNI layer.
 */
@SuppressWarnings("MissingJavadocMethod")
public final class FtWrapper extends NativeResource<Long> {

    private static RuntimeException libraryStatus;

    static {
        try {
            LibUtils.loadLibrary();
        } catch (RuntimeException e) {
            libraryStatus = e;
        }
    }

    private FtWrapper() {
        super(FastTextLibrary.LIB.createFastText());
    }

    public static FtWrapper newInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void loadModel(String modelFilePath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean checkModel(String modelFilePath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void unloadModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getModelType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Classifications predictProba(String text, int topK, String labelPrefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public float[] getWordVector(String word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void runCmd(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
