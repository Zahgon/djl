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
package ai.djl.huggingface.tokenizers;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.StringReader;

/**
 * The type Pad token resolver.
 */
public final class PadTokenResolver {

    private static final Logger logger = LoggerFactory.getLogger(PadTokenResolver.class);

    private PadTokenResolver() {
        throw new IllegalStateException("Utility class");
    }

    public static PadInfo extractPadInfo(String tokenizerJson, TokenizerConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The type Pad info.
     */
    public static class PadInfo {

        /**
         * The Pad token.
         */
        private final String padToken;

        /**
         * The Pad id.
         */
        private final int padId;

        /**
         * Instantiates a new Pad info.
         *
         * @param padToken the pad token
         * @param padId the pad id
         */
        public PadInfo(String padToken, int padId) {
            this.padToken = padToken;
            this.padId = padId;
        }

        public String getPadToken() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getPadId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
