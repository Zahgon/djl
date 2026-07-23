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
package ai.djl.audio.dataset;

import ai.djl.audio.processor.AudioNormalizer;
import ai.djl.audio.processor.AudioProcessor;
import ai.djl.audio.processor.LinearSpecgram;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDManager;
import org.bytedeco.javacv.FFmpegFrameGrabber;
import org.bytedeco.javacv.Frame;
import org.bytedeco.javacv.FrameGrabber;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.nio.Buffer;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * {@link AudioData} is a utility for managing audio data within a {@link
 * ai.djl.training.dataset.Dataset}. It contains some basic information of an audio file and provide
 * some method to preprocess the original audio file. Since storing all the data into the memory is
 * impossible, this class will only store the path of the original audio data.
 *
 * <p>This class provides a list of {@link AudioProcessor} for user to featurize the data.
 *
 * <p>See {@link SpeechRecognitionDataset} for an example.
 */
public class AudioData {

    private static final Logger logger = LoggerFactory.getLogger(AudioData.class);

    private int sampleRate;

    private int audioChannels;

    private List<AudioProcessor> processorList;

    private List<String> audioPaths;

    /**
     * Constructs a new {@link AudioData}.
     *
     * @param configuration the configuration for the {@link AudioData}.
     */
    public AudioData(Configuration configuration) {
        this.sampleRate = configuration.sampleRate;
        this.processorList = configuration.processorList;
    }

    public static Configuration getDefaultConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method is used for decoding the original audio data and converting it to a float array.
     *
     * @param path The path of the original audio data.
     * @return A float array.
     */
    private float[] toFloat(String path) {
        List<Float> list = new ArrayList<>();
        float scale = (float) 1.0 / (1 << (8 * 2) - 1);
        try (FFmpegFrameGrabber audioGrabber = new FFmpegFrameGrabber(path)) {
            audioGrabber.start();
            audioChannels = audioGrabber.getAudioChannels();
            audioGrabber.setSampleRate(sampleRate);
            Frame frame;
            while ((frame = audioGrabber.grabFrame()) != null) {
                Buffer[] buffers = frame.samples;
                ShortBuffer sb = (ShortBuffer) buffers[0];
                for (int i = 0; i < sb.limit(); i++) {
                    list.add(sb.get() * scale);
                }
            }
        } catch (FrameGrabber.Exception e) {
            logger.error(e.getMessage());
        }
        float[] floatArray = new float[list.size()];
        int i = 0;
        for (Float f : list) {
            floatArray[i++] = (f != null ? f : Float.NaN);
        }
        return floatArray;
    }

    public NDArray getPreprocessedData(NDManager manager, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAudioChannels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSampleRate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAudioPaths(List<String> audioPaths) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getAudioPaths() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTotalSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The configuration for creating a {@code AudioData} value in a {@code AudioData}.
     */
    public static final class Configuration {

        private int sampleRate;

        private List<AudioProcessor> processorList;

        public Configuration setProcessorList(List<AudioProcessor> processorList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Configuration setSampleRate(int sampleRate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Configuration update(AudioData.Configuration other) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
