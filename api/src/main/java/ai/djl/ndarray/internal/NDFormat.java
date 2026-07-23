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
package ai.djl.ndarray.internal;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDScope;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.util.Utils;
import java.lang.management.ManagementFactory;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * A helper for printing an {@link NDArray}.
 */
public abstract class NDFormat {

    private static final int PRECISION = 8;

    private static final String LF = System.lineSeparator();

    private static final Pattern PATTERN = Pattern.compile("\\s*\\d\\.(\\d*?)0*e[+-](\\d+)");

    private static final boolean DEBUGGER = !Boolean.getBoolean("jshell") && ManagementFactory.getRuntimeMXBean().getInputArguments().stream().anyMatch(arg -> arg.startsWith("-agentlib:jdwp"));

    public static String format(NDArray array, int maxSize, int maxDepth, int maxRows, int maxColumns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String format(NDArray array, int maxSize, int maxDepth, int maxRows, int maxColumns, boolean withContent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract CharSequence format(Number value);

    protected void init(NDArray array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String dump(StringBuilder sb, NDArray array, int maxSize, int maxDepth, int maxRows, int maxColumns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void dump(StringBuilder sb, NDArray array, int depth, boolean first, int maxRows, int maxColumns) {
        if (!first) {
            Utils.pad(sb, ' ', depth);
        }
        sb.append('[');
        Shape shape = array.getShape();
        if (shape.dimension() == 1) {
            append(sb, array.toArray(), maxColumns);
        } else {
            long len = shape.head();
            long limit = Math.min(len, maxRows);
            for (int i = 0; i < limit; ++i) {
                try (NDArray nd = array.get(i)) {
                    dump(sb, nd, depth + 1, i == 0, maxRows, maxColumns);
                }
            }
            long remaining = len - limit;
            if (remaining > 0) {
                Utils.pad(sb, ' ', depth + 1);
                sb.append("... ").append(remaining).append(" more");
            }
            Utils.pad(sb, ' ', depth);
        }
        // last "]"
        if (depth == 0) {
            sb.append(']').append(LF);
        } else {
            sb.append("],").append(LF);
        }
    }

    @SuppressWarnings("try")
    private void dumpFlat(StringBuilder sb, NDArray array, int limit) {
        try (NDScope ignore = new NDScope()) {
            NDArray tmp = array.flatten().get(":" + limit);
            init(tmp);
            sb.append('{');
            append(sb, array.toArray(), limit);
            sb.append('}').append(LF);
        }
    }

    private void append(StringBuilder sb, Number[] values, int maxColumns) {
        if (values.length == 0) {
            return;
        }
        long limit = Math.min(values.length, maxColumns);
        sb.append(format(values[0]));
        for (int i = 1; i < limit; ++i) {
            sb.append(", ");
            sb.append(format(values[i]));
        }
        long remaining = values.length - limit;
        if (remaining > 0) {
            sb.append(", ... ").append(remaining).append(" more");
        }
    }

    private static final class FloatFormat extends NDFormat {

        private boolean exponential;

        private int precision;

        private int totalLength;

        @Override
        public void init(NDArray array) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public CharSequence format(Number value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class IntFormat extends NDFormat {

        private boolean exponential;

        private int precision;

        private int totalLength;

        @Override
        public void init(NDArray array) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public CharSequence format(Number value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class BooleanFormat extends NDFormat {

        @Override
        public CharSequence format(Number value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class StringFormat extends NDFormat {

        @Override
        public CharSequence format(Number value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected String dump(StringBuilder sb, NDArray array, int maxSize, int maxDepth, int maxRows, int maxColumns) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
