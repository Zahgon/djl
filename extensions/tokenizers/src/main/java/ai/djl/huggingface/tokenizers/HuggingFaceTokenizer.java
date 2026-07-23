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

import ai.djl.huggingface.tokenizers.jni.CharSpan;
import ai.djl.huggingface.tokenizers.jni.LibUtils;
import ai.djl.huggingface.tokenizers.jni.TokenizersLibrary;
import ai.djl.modality.nlp.preprocess.Tokenizer;
import ai.djl.ndarray.NDManager;
import ai.djl.translate.ArgumentsUtil;
import ai.djl.util.Ec2Utils;
import ai.djl.util.NativeResource;
import ai.djl.util.PairList;
import ai.djl.util.Platform;
import ai.djl.util.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.Normalizer;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;

/**
 * {@code HuggingFaceTokenizer} is a Huggingface tokenizer implementation of the {@link Tokenizer}
 * interface that converts sentences into token.
 */
public final class HuggingFaceTokenizer extends NativeResource<Long> implements Tokenizer {

    private static final Logger logger = LoggerFactory.getLogger(HuggingFaceTokenizer.class);

    private boolean addSpecialTokens;

    private boolean withOverflowingTokens;

    private Locale doLowerCase;

    private TruncationStrategy truncation;

    private PaddingStrategy padding;

    private int maxLength;

    private int stride;

    private int padToMultipleOf;

    private int modelMaxLength;

    private boolean cleanupTokenizationSpaces;

    private boolean stripAccents;

    private boolean addPrefixSpace;

    private HuggingFaceTokenizer(long handle, Map<String, String> options, TokenizerConfig config, PadTokenResolver.PadInfo padInfo) {
        super(handle);
        truncation = TruncationStrategy.LONGEST_FIRST;
        padding = PaddingStrategy.LONGEST;
        maxLength = TokenizersLibrary.LIB.getMaxLength(handle);
        stride = TokenizersLibrary.LIB.getStride(handle);
        padToMultipleOf = TokenizersLibrary.LIB.getPadToMultipleOf(handle);
        if (options != null) {
            String val = options.getOrDefault("addSpecialTokens", "true");
            addSpecialTokens = Boolean.parseBoolean(val);
            val = options.getOrDefault("withOverflowingTokens", "false");
            withOverflowingTokens = Boolean.parseBoolean(val);
            modelMaxLength = ArgumentsUtil.intValue(options, "modelMaxLength", 512);
            if (options.containsKey("truncation")) {
                truncation = TruncationStrategy.fromValue(options.get("truncation"));
            }
            if (options.containsKey("padding")) {
                padding = PaddingStrategy.fromValue(options.get("padding"));
            }
            maxLength = ArgumentsUtil.intValue(options, "maxLength", maxLength);
            stride = ArgumentsUtil.intValue(options, "stride", stride);
            padToMultipleOf = ArgumentsUtil.intValue(options, "padToMultipleOf", padToMultipleOf);
            String lowerCase = options.getOrDefault("doLowerCase", "false");
            if ("true".equals(lowerCase)) {
                this.doLowerCase = Locale.getDefault();
            } else if (!"false".equals(lowerCase)) {
                this.doLowerCase = Locale.forLanguageTag(lowerCase);
            }
        } else {
            addSpecialTokens = true;
            modelMaxLength = 512;
        }
        if (config != null) {
            applyConfig(config, options);
        }
        updateTruncationAndPadding(padInfo);
    }

    private void applyConfig(TokenizerConfig config, Map<String, String> options) {
        if (options != null && !options.containsKey("modelMaxLength")) {
            this.modelMaxLength = config.getModelMaxLength();
        }
        this.cleanupTokenizationSpaces = config.isCleanUpTokenizationSpaces();
        if (options != null && !options.containsKey("addSpecialTokens")) {
            this.addSpecialTokens = Stream.of(config.getBosToken(), config.getClsToken(), config.getEosToken(), config.getSepToken(), config.getUnkToken(), config.getPadToken()).anyMatch(token -> token != null && !token.isEmpty());
        }
        if (options != null && !options.containsKey("stripAccents") && config.hasExplicitStripAccents()) {
            this.stripAccents = config.isStripAccents();
        }
        if (options != null && !options.containsKey("addPrefixSpace") && config.hasExplicitAddPrefixSpace()) {
            this.addPrefixSpace = config.isAddPrefixSpace();
        }
    }

    public static HuggingFaceTokenizer newInstance(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HuggingFaceTokenizer newInstance(String identifier, Map<String, String> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HuggingFaceTokenizer newInstance(Path modelPath) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HuggingFaceTokenizer newInstance(Path modelPath, Map<String, String> options) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HuggingFaceTokenizer newInstance(Path modelPath, String configPath, Map<String, String> options) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HuggingFaceTokenizer newInstance(Path vocab, Path merges, Map<String, String> options) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HuggingFaceTokenizer newInstance(InputStream is, Map<String, String> options) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HuggingFaceTokenizer newInstance(InputStream is, Map<String, String> options, TokenizerConfig config) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> tokenize(String sentence) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String buildSentence(List<String> tokens) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Encoding encode(String text, boolean addSpecialTokens, boolean withOverflowingTokens) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Encoding encode(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Encoding encode(String text, String textPair, boolean addSpecialTokens, boolean withOverflowingTokens) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Encoding encode(String text, String textPair) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Encoding encode(List<String> inputs, boolean addSpecialTokens, boolean withOverflowingTokens) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Encoding encode(List<String> inputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Encoding encode(String[] inputs, boolean addSpecialTokens, boolean withOverflowingTokens) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Encoding encode(String[] inputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Encoding[] batchEncode(List<String> inputs, boolean addSpecialTokens, boolean withOverflowingTokens) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Encoding[] batchEncode(List<String> inputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Encoding[] batchEncode(String[] inputs, boolean addSpecialTokens, boolean withOverflowingTokens) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Encoding[] batchEncode(String[] inputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Encoding[] batchEncode(PairList<String, String> inputs, boolean addSpecialTokens, boolean withOverflowingTokens) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Encoding[] batchEncode(PairList<String, String> inputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String decode(long[] ids, boolean skipSpecialTokens) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String decode(long[] ids) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String[] batchDecode(long[][] batchIds, boolean skipSpecialTokens) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String[] batchDecode(long[][] batchIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTruncation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPadding() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getStride() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPadToMultipleOf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder(Map<String, ?> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String prepareForTokenization(String text) {
        if (addPrefixSpace && !text.startsWith(" ")) {
            text = " " + text;
        }
        if (doLowerCase != null) {
            text = text.toLowerCase(doLowerCase);
        }
        if (stripAccents) {
            text = Normalizer.normalize(text, Normalizer.Form.NFKD);
            text = text.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
        }
        return text;
    }

    /*
     * See: https://huggingface.co/docs/transformers/pad_truncation
     */
    private void updateTruncationAndPadding(PadTokenResolver.PadInfo padInfo) {
        boolean isTruncate = truncation != TruncationStrategy.DO_NOT_TRUNCATE;
        if (padding == PaddingStrategy.MAX_LENGTH || isTruncate) {
            if (maxLength == -1) {
                logger.warn("maxLength is not explicitly specified, use modelMaxLength: {}", modelMaxLength);
                maxLength = modelMaxLength;
            } else if (maxLength > modelMaxLength) {
                logger.warn("maxLength is greater then modelMaxLength, change to: {}", modelMaxLength);
                maxLength = modelMaxLength;
            }
            if (padding == PaddingStrategy.MAX_LENGTH && isTruncate && padToMultipleOf != 0) {
                int remainder = maxLength % padToMultipleOf;
                if (remainder != 0) {
                    int newMaxLength = maxLength + padToMultipleOf - maxLength % padToMultipleOf;
                    if (newMaxLength > modelMaxLength) {
                        newMaxLength -= padToMultipleOf;
                    }
                    logger.warn("maxLength ({}) is not a multiple of padToMultipleOf ({}), change to:" + " {}", maxLength, padToMultipleOf, newMaxLength);
                    maxLength = newMaxLength;
                }
            }
        }
        if (isTruncate) {
            TokenizersLibrary.LIB.setTruncation(getHandle(), maxLength, truncation.name(), stride);
        } else {
            TokenizersLibrary.LIB.disableTruncation(getHandle());
        }
        updatePadding(padInfo);
    }

    private void updatePadding(PadTokenResolver.PadInfo padInfo) {
        if (padding == PaddingStrategy.DO_NOT_PAD) {
            TokenizersLibrary.LIB.disablePadding(getHandle());
            return;
        }
        if (padInfo != null) {
            TokenizersLibrary.LIB.setPaddingWithTokenAndId(getHandle(), maxLength, padding.name(), padInfo.getPadToken(), padInfo.getPadId(), padToMultipleOf);
        } else {
            TokenizersLibrary.LIB.setPadding(getHandle(), maxLength, padding.name(), padToMultipleOf);
        }
    }

    private Encoding toEncoding(long encoding, boolean withOverflowingTokens) {
        long[] ids = TokenizersLibrary.LIB.getTokenIds(encoding);
        long[] typeIds = TokenizersLibrary.LIB.getTypeIds(encoding);
        String[] tokens = TokenizersLibrary.LIB.getTokens(encoding);
        long[] wordIds = TokenizersLibrary.LIB.getWordIds(encoding);
        long[] sequenceIds = TokenizersLibrary.LIB.getSequenceIds(encoding);
        long[] attentionMask = TokenizersLibrary.LIB.getAttentionMask(encoding);
        long[] specialTokenMask = TokenizersLibrary.LIB.getSpecialTokenMask(encoding);
        CharSpan[] charSpans = TokenizersLibrary.LIB.getTokenCharSpans(encoding);
        int overFlowCount = TokenizersLibrary.LIB.getOverflowCount(encoding);
        boolean exceedMaxLength = overFlowCount > 0;
        Encoding[] overflowing;
        if (withOverflowingTokens) {
            long[] overflowingHandles = TokenizersLibrary.LIB.getOverflowing(encoding);
            overflowing = new Encoding[overflowingHandles.length];
            for (int i = 0; i < overflowingHandles.length; ++i) {
                overflowing[i] = toEncoding(overflowingHandles[i], true);
            }
        } else {
            overflowing = new Encoding[0];
        }
        TokenizersLibrary.LIB.deleteEncoding(encoding);
        return new Encoding(ids, typeIds, tokens, wordIds, sequenceIds, attentionMask, specialTokenMask, charSpans, exceedMaxLength, overflowing);
    }

    private String cleanUpTokenization(String text) {
        return text.replace(" .", ".").replace(" ?", "?").replace(" !", "!").replace(" ,", ",").replace(" ' ", "'").replace(" n't", "n't").replace(" 'm", "'m").replace(" 's", "'s").replace(" 've", "'ve").replace(" 're", "'re");
    }

    @SuppressWarnings("deprecation")
    @Override
    protected void finalize() throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * An enum to represent the different available truncation strategies.
     */
    private enum TruncationStrategy {

        LONGEST_FIRST, ONLY_FIRST, ONLY_SECOND, DO_NOT_TRUNCATE;

        static TruncationStrategy fromValue(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An enum to represent the different available padding strategies.
     */
    private enum PaddingStrategy {

        LONGEST, MAX_LENGTH, DO_NOT_PAD;

        static PaddingStrategy fromValue(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * The builder for creating huggingface tokenizer.
     */
    public static final class Builder {

        private NDManager manager;

        private Map<String, String> options;

        Builder() {
            options = new ConcurrentHashMap<>();
            options.put("addSpecialTokens", "true");
        }

        public Builder optManager(NDManager manager) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optTokenizerName(String tokenizerName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optTokenizerPath(Path tokenizerPath) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optAddSpecialTokens(boolean addSpecialTokens) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optWithOverflowingTokens(boolean withOverflowingTokens) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optTruncation(boolean enabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optTruncateFirstOnly() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optTruncateSecondOnly() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optPadding(boolean enabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optPadToMaxLength() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optMaxLength(int maxLength) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optPadToMultipleOf(int padToMultipleOf) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optStride(int stride) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optDoLowerCase(boolean doLowerCase) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optDoLowerCase(String locale) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optTokenizerConfigPath(String configPath) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void configure(Map<String, ?> arguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Utility to make a tokenizer managed by the builder manager (if one is specified).
         *
         * @param tokenizer the tokenizer to manage
         * @return the updated tokenizer
         */
        private HuggingFaceTokenizer managed(HuggingFaceTokenizer tokenizer) {
            if (manager != null) {
                manager.attachInternal(tokenizer.getUid(), tokenizer);
            }
            return tokenizer;
        }

        public HuggingFaceTokenizer build() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void validateConfigPath(String configPath) throws IOException {
            if (configPath != null && !Files.exists(Paths.get(configPath))) {
                throw new IOException("Tokenizer config file not exists: " + configPath);
            }
        }

        private HuggingFaceTokenizer buildTokenizer(Path tokenizerPath, String configPath, Map<String, String> options) throws IOException {
            if (!Files.isDirectory(tokenizerPath)) {
                return configPath != null ? HuggingFaceTokenizer.newInstance(tokenizerPath, configPath, options) : HuggingFaceTokenizer.newInstance(tokenizerPath, options);
            }
            Path tokenizerFile = tokenizerPath.resolve("tokenizer.json");
            if (Files.exists(tokenizerFile)) {
                return configPath != null ? HuggingFaceTokenizer.newInstance(tokenizerPath, configPath, options) : HuggingFaceTokenizer.newInstance(tokenizerPath, options);
            }
            Path vocab = tokenizerPath.resolve("vocab.json");
            Path merges = tokenizerPath.resolve("merges.txt");
            if (Files.exists(vocab) && Files.exists(merges)) {
                if (configPath != null) {
                    logger.warn("Config file is not supported for BPE tokenizers, ignoring config path:" + " {}", configPath);
                }
                return HuggingFaceTokenizer.newInstance(vocab, merges, options);
            }
            throw new IOException("tokenizer.json file not found.");
        }
    }
}
