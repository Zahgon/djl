/*
 * Copyright 2022 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.modality.audio;

import ai.djl.ndarray.NDArray;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * {@code AudioFactory} contains audio creation mechanism on top of different platforms like PC and
 * Android. System will choose appropriate Factory based on the supported audio type.
 */
public abstract class AudioFactory {

    private static final Logger logger = LoggerFactory.getLogger(AudioFactory.class);

    private static final String[] FACTORIES = { "ai.djl.audio.FFmpegAudioFactory", "ai.djl.modality.audio.SampledAudioFactory" };

    protected int channels;

    protected int sampleRate;

    protected int sampleFormat;

    public static AudioFactory newInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns {@link Audio} from file.
     *
     * @param path the path to the audio
     * @return {@link Audio}
     * @throws IOException Audio not found or not readable
     */
    public abstract Audio fromFile(Path path) throws IOException;

    public Audio fromUrl(URL url) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Audio fromUrl(String url) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns {@link Audio} from {@link InputStream}.
     *
     * @param is {@link InputStream}
     * @return {@link Audio}
     * @throws IOException image cannot be read from input stream.
     */
    public abstract Audio fromInputStream(InputStream is) throws IOException;

    public Audio fromData(float[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Audio fromNDArray(NDArray array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AudioFactory setChannels(int channels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getChannels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AudioFactory setSampleRate(int sampleRate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSampleRate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AudioFactory setSampleFormat(int sampleFormat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSampleFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
