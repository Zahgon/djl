/*
 * Copyright 2025 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.genai.gemini.types;

/**
 * A data class represents Gemini schema.
 */
@SuppressWarnings("MissingJavadocMethod")
public class SpeechConfig {

    private String languageCode;

    private MultiSpeakerVoiceConfig multiSpeakerVoiceConfig;

    private VoiceConfig voiceConfig;

    SpeechConfig(Builder builder) {
        languageCode = builder.languageCode;
        multiSpeakerVoiceConfig = builder.multiSpeakerVoiceConfig;
        voiceConfig = builder.voiceConfig;
    }

    public String getLanguageCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MultiSpeakerVoiceConfig getMultiSpeakerVoiceConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VoiceConfig getVoiceConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code SpeechConfig}.
     */
    public static final class Builder {

        String languageCode;

        MultiSpeakerVoiceConfig multiSpeakerVoiceConfig;

        VoiceConfig voiceConfig;

        public Builder languageCode(String languageCode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder multiSpeakerVoiceConfig(MultiSpeakerVoiceConfig multiSpeakerVoiceConfig) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder multiSpeakerVoiceConfig(MultiSpeakerVoiceConfig.Builder multiSpeakerVoiceConfig) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder voiceConfig(VoiceConfig voiceConfig) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder voiceConfig(VoiceConfig.Builder voiceConfig) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SpeechConfig build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
