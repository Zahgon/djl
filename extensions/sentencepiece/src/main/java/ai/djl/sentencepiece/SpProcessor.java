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
package ai.djl.sentencepiece;

import ai.djl.sentencepiece.jni.LibUtils;
import ai.djl.sentencepiece.jni.SentencePieceLibrary;
import ai.djl.util.Ec2Utils;
import ai.djl.util.NativeResource;
import ai.djl.util.Platform;

/**
 * The processor holder for SentencePiece.
 */
public final class SpProcessor extends NativeResource<Long> {

    private static RuntimeException libraryStatus;

    static {
        try {
            LibUtils.loadLibrary();
        } catch (RuntimeException e) {
            libraryStatus = e;
        }
    }

    private SpProcessor() {
        super(SentencePieceLibrary.LIB.createSentencePieceProcessor());
    }

    static SpProcessor newInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void loadModel(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void loadModelFromBytes(byte[] serializedProto) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String[] tokenize(String input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String buildSentence(String[] tokens) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getToken(int id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getId(String token) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[] encode(String sentence) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String decode(int[] ids) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
