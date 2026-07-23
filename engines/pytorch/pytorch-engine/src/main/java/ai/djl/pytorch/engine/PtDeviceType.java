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
package ai.djl.pytorch.engine;

import ai.djl.Device;

/**
 * DeviceType is the PyTorch equivalent of the types in {@link Device}.
 */
public final class PtDeviceType {

    private PtDeviceType() {
    }

    public static int toDeviceType(Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String fromDeviceType(int deviceType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
