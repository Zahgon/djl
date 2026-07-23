/*
 * Copyright 2021 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.tools.JavaCompiler;
import javax.tools.ToolProvider;

/**
 * A utility class that load classes from specific URLs.
 */
public final class ClassLoaderUtils {

    private static final Logger logger = LoggerFactory.getLogger(ClassLoaderUtils.class);

    private ClassLoaderUtils() {
    }

    public static <T> T findImplementation(Path path, Class<T> type, String className) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <T> T scanDirectory(ClassLoader cl, Class<T> type, Path dir) throws IOException {
        if (!Files.isDirectory(dir)) {
            logger.trace("Directory not exists: {}", dir);
            return null;
        }
        try (Stream<Path> stream = Files.walk(dir)) {
            List<Path> files = stream.filter(p -> Files.isRegularFile(p) && p.toString().endsWith(".class")).collect(Collectors.toList());
            for (Path file : files) {
                Path p = dir.relativize(file);
                String className = p.toString();
                className = className.substring(0, className.lastIndexOf('.'));
                className = className.replace(File.separatorChar, '.');
                T implemented = initClass(cl, type, className);
                if (implemented != null) {
                    return implemented;
                }
            }
        }
        return null;
    }

    private static <T> T scanJarFile(ClassLoader cl, Class<T> type, Path path) throws IOException {
        try (JarFile jarFile = new JarFile(path.toFile())) {
            Enumeration<JarEntry> en = jarFile.entries();
            while (en.hasMoreElements()) {
                JarEntry entry = en.nextElement();
                String fileName = entry.getName();
                if (fileName.endsWith(".class")) {
                    fileName = fileName.substring(0, fileName.lastIndexOf('.'));
                    fileName = fileName.replace('/', '.');
                    T implemented = initClass(cl, type, fileName);
                    if (implemented != null) {
                        return implemented;
                    }
                }
            }
        }
        return null;
    }

    public static <T> T initClass(ClassLoader cl, Class<T> type, String className) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClassLoader getContextClassLoader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Enumeration<URL> getResources(String name) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static URL getResource(String name) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InputStream getResourceAsStream(String name) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void nativeLoad(String nativeHelper, String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void compileJavaClass(Path dir) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
