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

import ai.djl.util.JsonUtils;
import com.google.gson.annotations.SerializedName;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

/**
 * Configuration class for HuggingFace tokenizer. Loads and holds configuration from
 * tokenizer_config.json.
 */
public class TokenizerConfig {

    private static final Logger logger = LoggerFactory.getLogger(TokenizerConfig.class);

    /**
     * The constant DEFAULT_MAX_LENGTH.
     */
    public static final int DEFAULT_MAX_LENGTH = 512;

    @SerializedName("tokenizer_class")
    private String tokenizerClass;

    @SerializedName("model_max_length")
    private Integer modelMaxLength;

    @SerializedName("strip_accents")
    private Boolean stripAccents;

    @SerializedName("clean_up_tokenization_spaces")
    private Boolean cleanUpTokenizationSpaces;

    @SerializedName("add_prefix_space")
    private Boolean addPrefixSpace;

    // Special tokens
    @SerializedName("bos_token")
    private String bosToken;

    @SerializedName("eos_token")
    private String eosToken;

    @SerializedName("unk_token")
    private String unkToken;

    @SerializedName("sep_token")
    private String sepToken;

    @SerializedName("pad_token")
    private String padToken;

    @SerializedName("cls_token")
    private String clsToken;

    public static TokenizerConfig load(Path configPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getModelMaxLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isStripAccents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCleanUpTokenizationSpaces() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAddPrefixSpace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBosToken() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEosToken() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUnkToken() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSepToken() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPadToken() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getClsToken() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTokenizerClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasExplicitStripAccents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasExplicitAddPrefixSpace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
