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
package ai.djl.ndarray.types;

import java.util.stream.IntStream;

/**
 * An enum to represent the meaning of a particular axis in an {@link ai.djl.ndarray.NDArray}.
 *
 * <p>The options are:
 *
 * <ul>
 *   <li>{@link LayoutType#BATCH} - Different elements in a batch, usually from a {@link
 *       ai.djl.translate.StackBatchifier}.
 *   <li>{@link LayoutType#CHANNEL} - Each channel represents a different aspect of the data such as
 *       RGB showing different color channels.
 *   <li>{@link LayoutType#DEPTH} - The depth of a 3-D input
 *   <li>{@link LayoutType#HEIGHT} - The width of a multi-dimensional input, usually an image.
 *   <li>{@link LayoutType#WIDTH} - The height of a multi-dimensional input, usually an image.
 *   <li>{@link LayoutType#TIME} - The time within a sequence such as text or video.
 *   <li>{@link LayoutType#UNKNOWN} - A unknown or otherwise unrepresentable layout type.
 * </ul>
 */
public enum LayoutType {

    BATCH('N'),
    CHANNEL('C'),
    DEPTH('D'),
    HEIGHT('H'),
    WIDTH('W'),
    TIME('T'),
    UNKNOWN('?');

    private char value;

    LayoutType(char value) {
        this.value = value;
    }

    public char getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LayoutType fromValue(char value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LayoutType[] fromValue(String layout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toString(LayoutType[] layouts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
