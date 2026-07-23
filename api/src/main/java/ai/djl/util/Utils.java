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

import ai.djl.ndarray.NDArray;
import ai.djl.nn.Parameter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * A class containing utility methods.
 */
public final class Utils {

    private static final Logger logger = LoggerFactory.getLogger(Utils.class);

    public static final String[] EMPTY_ARRAY = new String[0];

    private Utils() {
    }

    public static <T> int indexOf(T[] array, T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> boolean contains(T[] array, T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void pad(StringBuilder sb, char c, int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void deleteQuietly(Path dir) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void moveQuietly(Path source, Path target) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toString(InputStream is) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] toByteArray(InputStream is) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<String> readLines(Path file) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<String> readLines(Path file, boolean trim) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<String> readLines(InputStream is) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<String> readLines(InputStream is, boolean trim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static float[] toFloatArray(List<? extends Number> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getCurrentEpoch(Path modelDir, String modelName) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void checkParameterValues(PairList<String, Parameter> parameters, boolean checkGradient, Logger logger) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void checkNDArrayValues(NDArray array, Logger logger, String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Path getEngineCacheDir(String engine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Path getEngineCacheDir() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Path getCacheDir() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isOfflineMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Path getNestedModelDir(Path modelDir) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getEnvOrSystemProperty(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getEnvOrSystemProperty(String name, String def) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getenv(String name, String def) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getenv(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, String> getenv() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InputStream openUrl(String url) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InputStream openUrl(URL url) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InputStream openUrl(URL url, Map<String, String> headers) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String hash(String input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
