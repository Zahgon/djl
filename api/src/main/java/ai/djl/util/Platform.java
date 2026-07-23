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
package ai.djl.util;

import ai.djl.util.cuda.CudaUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Properties;

/**
 * The platform contains information regarding the version, os, and build flavor of the native code.
 */
public final class Platform {

    private static final Logger logger = LoggerFactory.getLogger(Platform.class);

    private String version;

    private String apiVersion;

    private String osPrefix;

    private String osArch;

    private String flavor;

    private String cudaArch;

    private String[] libraries;

    private boolean placeholder;

    /**
     * Constructor used only for {@link Platform#fromSystem()}.
     */
    private Platform() {
    }

    public static Platform detectPlatform(String engine, String overrideVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("PMD.UseStringBufferForStringAppends")
    public static Platform detectPlatform(String engine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Platform fromUrl(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Platform fromSystem(String engine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Platform fromSystem() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getApiVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOsPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOsArch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFlavor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getClassifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCudaArch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String[] getLibraries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPlaceholder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean matches(Platform system) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
