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
package ai.djl.genai.gemini;

import ai.djl.genai.gemini.types.Candidate;
import ai.djl.genai.gemini.types.FunctionCall;
import ai.djl.genai.gemini.types.LogprobsResult;
import ai.djl.genai.gemini.types.LogprobsResultCandidate;
import ai.djl.genai.gemini.types.LogprobsResultTopCandidates;
import ai.djl.genai.gemini.types.Part;
import ai.djl.genai.gemini.types.UsageMetadata;
import ai.djl.util.PairList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A class presents the Gemini input.
 */
public class GeminiOutput {

    private List<Candidate> candidates;

    private UsageMetadata usageMetadata;

    private String modelVersion;

    private String createTime;

    private String responseId;

    GeminiOutput(List<Candidate> candidates, UsageMetadata usageMetadata, String modelVersion, String createTime, String responseId) {
        this.candidates = candidates;
        this.usageMetadata = usageMetadata;
        this.modelVersion = modelVersion;
        this.createTime = createTime;
        this.responseId = responseId;
    }

    public List<Candidate> getCandidates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Candidate getCandidate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PairList<LogprobsResultCandidate, List<LogprobsResultCandidate>> getLogprobsResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Part> getParts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UsageMetadata getUsageMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getModelVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCreateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getResponseId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTextOutput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<FunctionCall> getFunctionCalls() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FunctionCall getFunctionCall() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
