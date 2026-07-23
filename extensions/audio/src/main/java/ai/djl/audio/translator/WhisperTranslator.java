/*
 * Copyright 2023 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.audio.translator;

import ai.djl.audio.processor.AudioProcessor;
import ai.djl.audio.processor.LogMelSpectrogram;
import ai.djl.audio.processor.PadOrTrim;
import ai.djl.modality.audio.Audio;
import ai.djl.modality.nlp.DefaultVocabulary;
import ai.djl.modality.nlp.Vocabulary;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.translate.NoBatchifyTranslator;
import ai.djl.translate.Translator;
import ai.djl.translate.TranslatorContext;
import ai.djl.util.JsonUtils;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * A {@link Translator} that process the {@link Audio} into {@link String} to get a text translation
 * of the audio.
 */
public class WhisperTranslator implements NoBatchifyTranslator<Audio, String> {

    private static final Map<Character, Byte> BYTES_DECODER = bpeDecoder();

    private List<AudioProcessor> processors;

    private Vocabulary vocabulary;

    /**
     * Constructs a new instance of {@code WhisperTranslator}.
     */
    public WhisperTranslator() {
        processors = new ArrayList<>();
    }

    @Override
    public void prepare(TranslatorContext ctx) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDList processInput(TranslatorContext ctx, Audio input) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String processOutput(TranslatorContext ctx, NDList list) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns list of utf-8 byte and a mapping to unicode strings.
     *
     * <p>We specifically avoids mapping to whitespace/control characters the bpe code barfs on. The
     * reversible bpe codes work on unicode strings. This means you need a large # of unicode
     * characters in your vocab if you want to avoid UNKs. When you're at something like a 10B token
     * dataset you end up needing around 5K for decent coverage. This is a significant percentage of
     * your normal, say, 32K bpe vocab. To avoid that, we want lookup tables between utf-8 bytes and
     * unicode strings.
     */
    private static Map<Character, Byte> bpeDecoder() {
        Map<Character, Byte> map = new ConcurrentHashMap<>();
        for (char i = '!'; i <= '~'; ++i) {
            map.put(i, (byte) i);
        }
        for (char i = '¡'; i <= '¬'; ++i) {
            map.put(i, (byte) i);
        }
        for (char i = '®'; i <= 'ÿ'; ++i) {
            map.put(i, (byte) i);
        }
        int n = 0;
        for (char i = 0; i < 256; ++i) {
            if (!map.containsKey(i)) {
                map.put((char) (256 + n), (byte) i);
                ++n;
            }
        }
        return map;
    }
}
