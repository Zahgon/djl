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
package ai.djl.training.util;

import ai.djl.util.Progress;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.zip.GZIPInputStream;

/**
 * A utility class downloads the file from specified url.
 */
public final class DownloadUtils {

    private DownloadUtils() {
    }

    public static void download(String url, String output) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void download(String url, String output, Progress progress) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void download(URL url, Path output, Progress progress) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class ProgressInputStream extends InputStream {

        private InputStream is;

        private Progress progress;

        public ProgressInputStream(InputStream is, Progress progress) {
            this.is = is;
            this.progress = progress;
        }

        @Override
        public int read() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int read(byte[] b, int off, int len) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
