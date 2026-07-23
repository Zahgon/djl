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
package ai.djl.modality;

import ai.djl.ndarray.BytesSupplier;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.util.Pair;
import ai.djl.util.PairList;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

/**
 * A class stores the generic input data for inference.
 */
public class Input {

    private static final long serialVersionUID = 1L;

    protected Map<String, String> properties;

    protected PairList<String, BytesSupplier> content;

    private boolean cancelled;

    /**
     * Constructs a new {@code Input} instance.
     */
    public Input() {
        properties = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        content = new PairList<>();
    }

    public boolean isCancelled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCancelled(boolean cancelled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProperties(Map<String, String> properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addProperty(String key, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProperty(String key, String defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PairList<String, BytesSupplier> getContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PairList<String, ByteBuffer> getContentAsBuffers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setContent(PairList<String, BytesSupplier> content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(byte[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(String data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(BytesSupplier data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(String key, byte[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(String key, String data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(String key, BytesSupplier data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(int index, String key, BytesSupplier data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BytesSupplier getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDList getDataAsNDList(NDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BytesSupplier get(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BytesSupplier get(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getAsBytes(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getAsBytes(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAsString(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAsString(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray getAsNDArray(NDManager manager, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray getAsNDArray(NDManager manager, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDList getAsNDList(NDManager manager, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDList getAsNDList(NDManager manager, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] encode() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void encodeInputBase(DataOutputStream os) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Input decode(InputStream is) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void decodeInputBase(DataInputStream dis, Input input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean deepEquals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
