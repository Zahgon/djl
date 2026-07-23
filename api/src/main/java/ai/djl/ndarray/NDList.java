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
package ai.djl.ndarray;

import ai.djl.Device;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.util.JsonUtils;
import ai.djl.util.Pair;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PushbackInputStream;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/**
 * An {@code NDList} represents a sequence of {@link NDArray}s with names.
 *
 * <p>Each {@link NDArray} in this list can optionally have a name. You can use the name to look up
 * an NDArray in the NDList.
 *
 * @see NDArray
 */
public class NDList extends ArrayList<NDArray> implements NDResource, BytesSupplier {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs an empty NDList.
     */
    public NDList() {
    }

    /**
     * Constructs an empty NDList with the specified initial capacity.
     *
     * @param initialCapacity the initial capacity of the list
     * @throws IllegalArgumentException if the specified initial capacity is negative
     */
    public NDList(int initialCapacity) {
        super(initialCapacity);
    }

    /**
     * Constructs and initiates an NDList with the specified {@link NDArray}s.
     *
     * @param arrays the {@link NDArray}s
     */
    public NDList(NDArray... arrays) {
        super(Arrays.asList(arrays));
    }

    /**
     * Constructs and initiates an NDList with the specified {@link NDArray}s.
     *
     * @param other the {@link NDArray}s
     */
    public NDList(Collection<NDArray> other) {
        super(other);
    }

    public static NDList decode(NDManager manager, byte[] byteArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NDList decode(NDManager manager, InputStream is) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static NDList decodeSafetensors(NDManager manager, InputStream is) throws IOException {
        DataInputStream dis;
        if (is instanceof DataInputStream) {
            dis = (DataInputStream) is;
        } else {
            dis = new DataInputStream(is);
        }
        byte[] buf = new byte[8];
        dis.readFully(buf);
        int len = Math.toIntExact(ByteBuffer.wrap(buf).order(ByteOrder.LITTLE_ENDIAN).getLong());
        buf = new byte[len];
        dis.readFully(buf);
        String json = new String(buf, StandardCharsets.UTF_8);
        // rust implementation sort by name, our implementation preserve the order.
        JsonObject jsonObject = JsonUtils.GSON.fromJson(json, JsonObject.class);
        List<Pair<String, SafeTensor>> list = new ArrayList<>();
        int max = 0;
        for (String key : jsonObject.keySet()) {
            if ("__metadata__".equals(key)) {
                continue;
            }
            SafeTensor value = JsonUtils.GSON.fromJson(jsonObject.get(key), SafeTensor.class);
            if (value.offsets.length != 2) {
                throw new IOException("Malformed safetensors metadata: " + json);
            }
            max = Math.max(max, value.offsets[1]);
            list.add(new Pair<>(key, value));
        }
        buf = new byte[max];
        dis.readFully(buf);
        NDList ret = new NDList(list.size());
        for (Pair<String, SafeTensor> pair : list) {
            if ("__metadata__".equals(pair.getKey())) {
                continue;
            }
            SafeTensor st = pair.getValue();
            Shape shape = new Shape(st.shape);
            ByteBuffer bb = ByteBuffer.wrap(buf, st.offsets[0], st.size());
            bb.order(ByteOrder.LITTLE_ENDIAN);
            DataType dataType = DataType.fromSafetensors(st.dtype);
            NDArray array = manager.create(bb, shape, dataType);
            array.setName(pair.getKey());
            ret.add(array);
        }
        return ret;
    }

    private static NDList decodeNumpy(NDManager manager, InputStream is) throws IOException {
        NDList list = new NDList();
        ZipInputStream zis = new ZipInputStream(is);
        ZipEntry entry;
        while ((entry = zis.getNextEntry()) != null) {
            String name = entry.getName();
            NDArray array = NDSerializer.decodeNumpy(manager, zis);
            if (!name.startsWith("arr_") && name.endsWith(".npy")) {
                array.setName(name.substring(0, name.length() - 4));
            }
            list.add(array);
        }
        return list;
    }

    public NDArray get(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray remove(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray head() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray singletonOrThrow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDList addAll(NDList other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDList subNDList(int fromIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDList subNDList(int fromIndex, int toIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDList toDevice(Device device, boolean copy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDManager getManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<NDArray> getResourceNDArrays() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void attach(NDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void tempAttach(NDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void detach() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] encode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] encode(Encoding encoding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void encode(OutputStream os) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void encode(OutputStream os, Encoding encoding) throws IOException {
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

    public Shape[] getShapes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * An enum represents NDList serialization format.
     */
    public enum Encoding {

        ND_LIST, NPZ, SAFETENSORS
    }

    private static final class SafeTensor {

        String dtype;

        long[] shape;

        @SerializedName("data_offsets")
        int[] offsets;

        int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
