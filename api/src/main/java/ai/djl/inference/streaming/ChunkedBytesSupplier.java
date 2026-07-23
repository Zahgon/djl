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
package ai.djl.inference.streaming;

import ai.djl.ndarray.BytesSupplier;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * A {link BytesSupplier} that supports chunked reading.
 */
public class ChunkedBytesSupplier implements BytesSupplier {

    private LinkedBlockingQueue<BytesSupplier> queue;

    private AtomicBoolean completed;

    /**
     * Constructs a new {code ChunkedBytesSupplier} instance.
     */
    public ChunkedBytesSupplier() {
        queue = new LinkedBlockingQueue<>();
        completed = new AtomicBoolean();
    }

    public void appendContent(byte[] data, boolean lastChunk) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void appendContent(BytesSupplier bytesSupplier, boolean lastChunk) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BytesSupplier next(long timeout, TimeUnit unit) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] nextChunk(long timeout, TimeUnit unit) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BytesSupplier poll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] pollChunk() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] getAsBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ByteBuffer toByteBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
