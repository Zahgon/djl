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
package ai.djl.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializer;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;

/**
 * An interface containing Gson constants.
 */
public interface JsonUtils {

    boolean PRETTY_PRINT = Boolean.parseBoolean(Utils.getEnvOrSystemProperty("DJL_PRETTY_PRINT"));

    Gson GSON = builder().create();

    Gson GSON_COMPACT = builder(false).create();

    Gson GSON_PRETTY = builder(true).create();

    Type LIST_TYPE = new TypeToken<List<String>>() {
    }.getType();

    static GsonBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static GsonBuilder builder(boolean prettyPrint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String toJson(Object src) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
