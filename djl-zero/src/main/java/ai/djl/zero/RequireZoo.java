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
package ai.djl.zero;

import ai.djl.engine.Engine;
import ai.djl.repository.zoo.ModelZoo;

/**
 * A set of utilities for requiring a {@link ModelZoo}.
 *
 * <p>Throws an exception if the {@link ModelZoo} is not available.
 */
public final class RequireZoo {

    private RequireZoo() {
    }

    public static void basic() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void mxnet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void pytorch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void tensorflow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
