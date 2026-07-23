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
package ai.djl.training;

import ai.djl.Device;
import ai.djl.Device.MultiDevice;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDManager;
import ai.djl.nn.Parameter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * The {@code ParameterStore} contains a map from a parameter to the mirrors of it on other devices.
 */
public class ParameterStore {

    private NDManager manager;

    private Map<String, ParameterData> parameterMap;

    private Map<Device, Integer> deviceMap;

    private boolean copy;

    private ParameterServer parameterServer;

    /**
     * Constructs a new {@code ParameterStore} instance.
     */
    public ParameterStore() {
        this(NDManager.newBaseManager(), false);
    }

    /**
     * Constructs an empty {@code ParameterStore}.
     *
     * @param manager the manager to attach mirrored parameters to
     * @param copy whether to always copy even for the same device as the original parameter
     */
    public ParameterStore(NDManager manager, boolean copy) {
        this.manager = manager;
        this.copy = copy;
        parameterMap = new ConcurrentHashMap<>();
        deviceMap = new ConcurrentHashMap<>();
        deviceMap.put(manager.getDevice(), 0);
    }

    public void setParameterServer(ParameterServer parameterServer, Device[] devices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateAllParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDArray getValue(Parameter parameter, Device device, boolean training) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NDManager getManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void sync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A helper for {@link ParameterStore} that stores data for a single parameter.
     */
    private final class ParameterData {

        private Parameter parameter;

        private List<NDArray> list;

        private ParameterData(Parameter parameter) {
            this.parameter = parameter;
            list = Collections.synchronizedList(new ArrayList<>());
        }

        private boolean isEmpty() {
            return list.isEmpty();
        }

        private void add(NDArray array) {
            list.add(array);
        }

        private NDArray get(int index) {
            return list.get(index);
        }

        private NDArray[] toArray() {
            return list.toArray(new NDArray[0]);
        }

        private boolean requireGradient() {
            return parameter.requiresGradient();
        }

        private void sync() {
            NDArray array = parameter.getArray();
            Device device = array.getDevice();
            if (!deviceMap.containsKey(device)) {
                // model's parameters maybe loaded on different device than any of training devices.
                list.get(0).copyTo(array);
            }
        }
    }
}
