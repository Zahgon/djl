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
package ai.djl.util;

import com.sun.jna.Pointer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.concurrent.atomic.AtomicReference;

/**
 * {@code NativeResource} is an internal class for {@link AutoCloseable} blocks of memory created in
 * the different engines.
 *
 * @param <T> the resource that could map to a native pointer or java object
 */
public abstract class NativeResource<T> implements AutoCloseable {

    private static final Logger logger = LoggerFactory.getLogger(NativeResource.class);

    private static final boolean TRACK_RESOURCE = Boolean.getBoolean("ai.djl.track_resource");

    protected final AtomicReference<T> handle;

    private String uid;

    private Exception exception;

    protected NativeResource(T handle) {
        this.handle = new AtomicReference<>(handle);
        uid = handle.toString() + System.nanoTime();
    }

    public boolean isReleased() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T getHandle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final String getUid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void onClose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
