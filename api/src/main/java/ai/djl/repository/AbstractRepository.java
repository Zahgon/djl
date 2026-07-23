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
package ai.djl.repository;

import ai.djl.util.Hex;
import ai.djl.util.Progress;
import ai.djl.util.TarUtils;
import ai.djl.util.Utils;
import ai.djl.util.ZipUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;

/**
 * The {@code AbstractRepository} is the shared base for implementers of the {@link Repository}
 * interface.
 *
 * @see Repository
 */
public abstract class AbstractRepository implements Repository {

    private static final Logger logger = LoggerFactory.getLogger(AbstractRepository.class);

    protected String name;

    protected URI uri;

    protected Map<String, String> arguments;

    protected AbstractRepository(String name, URI uri) {
        this.name = name;
        this.uri = uri;
        arguments = parseQueryString(uri);
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public URI getBaseUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InputStream openStream(Artifact.Item item, String path) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String[] listDirectory(Artifact.Item item, String path) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Path getFile(Artifact.Item item, String path) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected URI resolvePath(Artifact.Item item, String path) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void prepare(Artifact artifact, Progress progress) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Path getCacheDirectory() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addResource(MRL mrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void download(Path tmp, URI baseUri, Artifact.Item item, Progress progress) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void save(InputStream is, Path tmp, Artifact.Item item, Progress progress) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Map<String, String> parseQueryString(URI uri) {
        try {
            Map<String, String> map = new ConcurrentHashMap<>();
            String queryString = uri.getQuery();
            if (queryString != null && !queryString.isEmpty()) {
                String[] pairs = uri.getQuery().split("&");
                for (String pair : pairs) {
                    String[] tokens = pair.split("=", 2);
                    if (tokens.length > 1) {
                        String key = URLDecoder.decode(tokens[0], "UTF-8");
                        String value = URLDecoder.decode(tokens[1], "UTF-8");
                        map.put(key, value);
                    }
                }
            }
            return map;
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError("Should not happen.", e);
        }
    }

    /**
     * A {@code ProgressInputStream} is a wrapper around an {@link InputStream} that also uses
     * {@link Progress}.
     */
    private static final class ProgressInputStream extends InputStream {

        private DigestInputStream dis;

        private Progress progress;

        /**
         * Constructs a new ProgressInputStream with an input stream and progress.
         *
         * @param is the input stream
         * @param progress the (optionally null) progress tracker
         */
        public ProgressInputStream(InputStream is, Progress progress) {
            MessageDigest md;
            try {
                md = MessageDigest.getInstance("SHA1");
            } catch (NoSuchAlgorithmException e) {
                throw new AssertionError("SHA1 algorithm not found.", e);
            }
            dis = new DigestInputStream(is, md);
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

        private void validateChecksum(Artifact.Item item) throws IOException {
            String expectedHash = item.getSha1Hash();
            if (expectedHash == null) {
                return;
            }
            // drain InputSteam to get correct sha1 hash
            Utils.toByteArray(dis);
            String sha1 = Hex.toHexString(dis.getMessageDigest().digest());
            if (!sha1.equalsIgnoreCase(item.getSha1Hash())) {
                throw new IOException("Checksum error: " + item.getName() + ", expected sha1: " + item.getSha1Hash() + ", actual sha1: " + sha1);
            }
        }

        @Override
        public void close() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
