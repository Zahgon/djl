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
package ai.djl;

import ai.djl.engine.Engine;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * The {@code Device} class provides the specified assignment for CPU/GPU processing on the {@code
 * NDArray}.
 *
 * <p>Users can use this to specify whether to load/compute the {@code NDArray} on CPU/GPU with
 * deviceType and deviceId provided.
 *
 * @see <a href="https://d2l.djl.ai/chapter_deep-learning-computation/use-gpu.html">The D2L chapter
 *     on GPU devices</a>
 */
public class Device {

    private static final Map<String, Device> CACHE = new ConcurrentHashMap<>();

    private static final Device CPU = new Device(Type.CPU, -1);

    private static final Device GPU = Device.of(Type.GPU, 0);

    private static final Pattern DEVICE_NAME = Pattern.compile("([a-z]+)([0-9]*)");

    protected String deviceType;

    protected int deviceId;

    /**
     * Creates a {@code Device} with basic information.
     *
     * @param deviceType the device type, typically CPU or GPU
     * @param deviceId the deviceId on the hardware. For example, if you have multiple GPUs, you can
     *     choose which GPU to process the NDArray
     */
    private Device(String deviceType, int deviceId) {
        this.deviceType = deviceType;
        this.deviceId = deviceId;
    }

    public static Device of(String deviceType, int deviceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Device fromName(String deviceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Device fromName(String deviceName, Engine engine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDeviceType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDeviceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isGpu() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Device> getDevices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Device cpu() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Device gpu() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Device gpu(int deviceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Contains device type string constants.
     */
    public interface Type {

        String CPU = "cpu";

        String GPU = "gpu";
    }

    /**
     * A combined {@link Device} representing the composition of multiple other devices.
     */
    public static class MultiDevice extends Device {

        List<Device> devices;

        /**
         * Constructs a {@link MultiDevice} with a range of new devices.
         *
         * @param deviceType the type of the sub-devices
         * @param startInclusive the start (inclusive) of the devices range
         * @param endExclusive the end (exclusive) of the devices range
         */
        public MultiDevice(String deviceType, int startInclusive, int endExclusive) {
            this(IntStream.range(startInclusive, endExclusive).mapToObj(i -> Device.of(deviceType, i)).collect(Collectors.toList()));
        }

        /**
         * Constructs a {@link MultiDevice} from sub devices.
         *
         * @param devices the sub devices
         */
        public MultiDevice(Device... devices) {
            this(Arrays.asList(devices));
        }

        /**
         * Constructs a {@link MultiDevice} from sub devices.
         *
         * @param devices the sub devices
         */
        public MultiDevice(List<Device> devices) {
            super(null, -1);
            devices.sort(Comparator.comparing(Device::getDeviceType, String.CASE_INSENSITIVE_ORDER).thenComparingInt(Device::getDeviceId));
            this.deviceType = String.join("+", (Iterable<String>) () -> devices.stream().map(d -> d.getDeviceType() + d.getDeviceId()).iterator());
            this.devices = devices;
        }

        @Override
        public List<Device> getDevices() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
