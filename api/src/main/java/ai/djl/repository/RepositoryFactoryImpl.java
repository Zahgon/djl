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
package ai.djl.repository;

import ai.djl.repository.zoo.ModelLoader;
import ai.djl.repository.zoo.ModelZoo;
import ai.djl.util.ClassLoaderUtils;
import ai.djl.util.JsonUtils;
import ai.djl.util.Utils;
import com.google.gson.JsonParseException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class RepositoryFactoryImpl implements RepositoryFactory {

    private static final Logger logger = LoggerFactory.getLogger(RepositoryFactoryImpl.class);

    private static final RepositoryFactory FACTORY = new RepositoryFactoryImpl();

    private static final Map<String, RepositoryFactory> REGISTRY = init();

    private static final Pattern PATTERN = Pattern.compile("(.+)/([\\d.]+)(/(.*))?");

    static RepositoryFactory getFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Repository newInstance(String name, URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<String> getSupportedScheme() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void registerRepositoryFactory(RepositoryFactory factory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Map<String, RepositoryFactory> init() {
        Map<String, RepositoryFactory> registry = new ConcurrentHashMap<>();
        registry.put("file", new LocalRepositoryFactory());
        registry.put("jar", new JarRepositoryFactory());
        registry.put("djl", new DjlRepositoryFactory());
        if (S3RepositoryFactory.findS3Fuse() != null) {
            registry.put("s3", new S3RepositoryFactory());
        }
        if (GcsRepositoryFactory.findGcsFuse() != null) {
            registry.put("gs", new GcsRepositoryFactory());
        }
        ServiceLoader<RepositoryFactory> factories = ServiceLoader.load(RepositoryFactory.class);
        for (RepositoryFactory factory : factories) {
            for (String scheme : factory.getSupportedScheme()) {
                registry.put(scheme, factory);
            }
        }
        return registry;
    }

    static String parseFilePath(URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String exec(String... cmd) throws IOException, InterruptedException {
        Process exec = new ProcessBuilder(cmd).redirectErrorStream(true).start();
        String logOutput;
        try (InputStream is = exec.getInputStream()) {
            logOutput = Utils.toString(is);
        }
        int exitCode = exec.waitFor();
        if (0 != exitCode) {
            logger.error("exit: {}, {}", exitCode, logOutput);
            throw new IOException("Failed to execute: [" + String.join(" ", cmd) + "]");
        } else {
            logger.debug("{}", logOutput);
        }
        return logOutput;
    }

    private static boolean isMounted(String path) throws IOException, InterruptedException {
        String out = exec("df");
        String[] lines = out.split("\\s");
        for (String line : lines) {
            if (line.trim().equals(path)) {
                logger.debug("Mount point already mounted");
                return true;
            }
        }
        return false;
    }

    private static final class JarRepositoryFactory implements RepositoryFactory {

        @Override
        public Repository newInstance(String name, URI uri) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Set<String> getSupportedScheme() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class LocalRepositoryFactory implements RepositoryFactory {

        @Override
        public Repository newInstance(String name, URI uri) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private boolean isLocalRepository(Path root, Path file) {
            if (!Files.isRegularFile(file) || root.equals(file.getParent())) {
                return false;
            }
            if (!"metadata.json".equals(file.toFile().getName())) {
                return false;
            }
            try (Reader reader = Files.newBufferedReader(file)) {
                Metadata metadata = JsonUtils.GSON.fromJson(reader, Metadata.class);
                return metadata.getMetadataVersion() != null && metadata.getArtifacts() != null;
            } catch (IOException | JsonParseException e) {
                logger.warn("Invalid metadata.json file", e);
            }
            return false;
        }

        @Override
        public Set<String> getSupportedScheme() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class DjlRepositoryFactory implements RepositoryFactory {

        @Override
        public Repository newInstance(String name, URI uri) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Set<String> getSupportedScheme() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class S3RepositoryFactory implements RepositoryFactory {

        @Override
        public Repository newInstance(String name, URI uri) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Set<String> getSupportedScheme() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static String findS3Fuse() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static Path mount(URI uri) throws IOException, InterruptedException {
            String bucket = uri.getHost();
            String prefix = uri.getPath();
            if (!prefix.isEmpty()) {
                prefix = prefix.substring(1);
            }
            Path dir = Utils.getCacheDir().toAbsolutePath().normalize();
            dir = dir.resolve("s3").resolve(Utils.hash(uri.toString()));
            String path = dir.toString();
            if (Files.isDirectory(dir)) {
                if (isMounted(path)) {
                    return dir.resolve(prefix);
                }
            } else {
                Files.createDirectories(dir);
            }
            exec(findS3Fuse(), bucket, path);
            return dir.resolve(prefix);
        }
    }

    static final class GcsRepositoryFactory implements RepositoryFactory {

        @Override
        public Repository newInstance(String name, URI uri) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Set<String> getSupportedScheme() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static String findGcsFuse() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static Path mount(URI uri) throws IOException, InterruptedException {
            String bucket = uri.getHost();
            String prefix = uri.getPath();
            if (!prefix.isEmpty()) {
                prefix = prefix.substring(1);
            }
            Path dir = Utils.getCacheDir().toAbsolutePath().normalize();
            dir = dir.resolve("gs").resolve(Utils.hash(uri.toString()));
            String path = dir.toString();
            if (Files.isDirectory(dir)) {
                if (isMounted(path)) {
                    return dir.resolve(prefix);
                }
            } else {
                Files.createDirectories(dir);
            }
            exec(findGcsFuse(), "--implicit-dirs", bucket, path);
            return dir.resolve(prefix);
        }
    }
}
