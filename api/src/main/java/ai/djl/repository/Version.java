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

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/**
 * A {@link Version} is used for the versioning of an {@link Artifact}.
 *
 * <p>The version should be a series of "." separated numbers and strings. For a development
 * version, the version should end with "-SNAPSHOT". The most common case is semantic versioning
 * which follows the format "major.minor.incremental".
 */
public class Version implements Comparable<Version> {

    private String version;

    private boolean snapshot;

    private List<Object> comparable;

    /**
     * Constructs a version with the version string.
     *
     * @param version the version string
     */
    public Version(String version) {
        this.version = version;
        comparable = new ArrayList<>();
        String[] parts = version.split("\\.", 5);
        int length = parts.length;
        snapshot = parts[length - 1].endsWith("-SNAPSHOT");
        if (snapshot) {
            parts[length - 1] = parts[length - 1].replaceAll("-SNAPSHOT", "");
        }
        for (String part : parts) {
            Integer value = tryParseInt(part);
            if (value != null) {
                comparable.add(value);
            } else {
                comparable.add(part);
            }
        }
    }

    @Override
    public int compareTo(Version otherVersion) {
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

    public int getMajorVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMinorVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIncrementalVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSnapshot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the dot separated part at a given index if it is an integer.
     *
     * @param index the index for dot separated parts (not characters in the string)
     * @return the integer parsed to an int if it exists, or zero otherwise
     */
    private int get(int index) {
        if (comparable.size() > index) {
            Object c = comparable.get(index);
            if (c instanceof Integer) {
                return (Integer) c;
            }
        }
        return 0;
    }

    private static Integer tryParseInt(String s) {
        try {
            long longValue = Long.parseLong(s);
            if (longValue > Integer.MAX_VALUE) {
                return null;
            }
            return (int) longValue;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A version component that can be either an integer or string.
     */
    private static final class Comp implements Comparator<Object>, Serializable {

        private static final long serialVersionUID = 1L;

        @Override
        public int compare(Object o1, Object o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
