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
package ai.djl.audio.processor;

import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Apply Log Mel spectrogram to the given data.
 */
public class LogMelSpectrogram implements AudioProcessor {

    private static final int N_FFT = 400;

    private static final int HOP_LENGTH = 160;

    private NDArray melFilters;

    /**
     * Constructs a new instance of {@code LogMelSpectrogram}.
     *
     * @param melFilter the mel filter
     */
    public LogMelSpectrogram(NDArray melFilter) {
        this.melFilters = melFilter;
    }

    public static LogMelSpectrogram newInstance(Path melFile, int numMel, NDManager manager) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogMelSpectrogram newInstance(InputStream is, int numMel, NDManager manager) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray extractFeatures(NDManager manager, NDArray samples) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
