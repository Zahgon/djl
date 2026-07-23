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

import java.util.Base64;

/**
 * A data class represents Gemini schema.
 */
@SuppressWarnings("MissingJavadocMethod")
public class Part {

    private CodeExecutionResult codeExecutionResult;

    private ExecutableCode executableCode;

    private FileData fileData;

    private FunctionCall functionCall;

    private FunctionResponse functionResponse;

    private Blob inlineData;

    private String text;

    private Boolean thought;

    private String thoughtSignature;

    private VideoMetadata videoMetadata;

    Part(Builder builder) {
        codeExecutionResult = builder.codeExecutionResult;
        executableCode = builder.executableCode;
        fileData = builder.fileData;
        functionCall = builder.functionCall;
        functionResponse = builder.functionResponse;
        inlineData = builder.inlineData;
        text = builder.text;
        thought = builder.thought;
        thoughtSignature = builder.thoughtSignature;
        videoMetadata = builder.videoMetadata;
    }

    public CodeExecutionResult getCodeExecutionResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutableCode getExecutableCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FileData getFileData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FunctionCall getFunctionCall() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FunctionResponse getFunctionResponse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Blob getInlineData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getThought() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getThoughtSignature() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VideoMetadata getVideoMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder text(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder fileData(String fileUri, String mimeType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder inlineData(byte[] bytes, String mimeType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder class for {@code Part}.
     */
    public static final class Builder {

        CodeExecutionResult codeExecutionResult;

        ExecutableCode executableCode;

        FileData fileData;

        FunctionCall functionCall;

        FunctionResponse functionResponse;

        Blob inlineData;

        String text;

        Boolean thought;

        String thoughtSignature;

        VideoMetadata videoMetadata;

        public Builder codeExecutionResult(CodeExecutionResult codeExecutionResult) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder codeExecutionResult(CodeExecutionResult.Builder codeExecutionResult) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder executableCode(ExecutableCode executableCode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder executableCode(ExecutableCode.Builder executableCode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder fileData(FileData fileData) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder fileData(FileData.Builder fileData) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder functionCall(FunctionCall functionCall) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder functionCall(FunctionCall.Builder functionCall) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder functionResponse(FunctionResponse functionResponse) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder functionResponse(FunctionResponse.Builder functionResponse) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder inlineData(Blob inlineData) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder inlineData(Blob.Builder inlineData) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder text(String text) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder thought(Boolean thought) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder thoughtSignature(byte[] thoughtSignature) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder videoMetadata(VideoMetadata videoMetadata) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder videoMetadata(VideoMetadata.Builder videoMetadata) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Part build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
