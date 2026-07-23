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
package ai.djl.integration.util;

import ai.djl.Device;
import ai.djl.engine.Engine;
import ai.djl.engine.StandardCapabilities;
import org.testng.SkipException;
import java.util.Arrays;

@SuppressWarnings("PMD.TestClassWithoutTestCases")
public final class TestUtils {

    private static String engineName = Engine.getDefaultEngineName();

    private TestUtils() {
    }

    public static void setEngine(String engineName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getEngine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isWindows() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void requiresEngine(String... engines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void requiresNotEngine(String... engines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Device[] getDevices(int maxGpus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
