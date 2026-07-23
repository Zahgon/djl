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
package ai.djl.basicdataset.nlp;

import ai.djl.Application.NLP;
import ai.djl.basicdataset.utils.TextData;
import ai.djl.modality.nlp.embedding.EmbeddingException;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.repository.Artifact;
import ai.djl.repository.MRL;
import ai.djl.training.dataset.RawDataset;
import ai.djl.training.dataset.Record;
import ai.djl.util.JsonUtils;
import ai.djl.util.Progress;
import com.google.gson.reflect.TypeToken;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Stanford Question Answering Dataset (SQuAD) is a reading comprehension dataset, consisting of
 * questions posed by crowdworkers on a set of Wikipedia articles, where the answer to every
 * question is a segment of text, or span, from the corresponding reading passage, or the question
 * might be unanswerable.
 *
 * @see <a href="https://rajpurkar.github.io/SQuAD-explorer/">Dataset website</a>
 */
@SuppressWarnings("unchecked")
public class StanfordQuestionAnsweringDataset extends TextDataset implements RawDataset<Object> {

    private static final String VERSION = "2.0";

    private static final String ARTIFACT_ID = "stanford-question-answer";

    /**
     * Store the information of each question, so that when function {@code get()} is called, we can
     * find the question corresponding to the index.
     */
    private List<QuestionInfo> questionInfoList;

    /**
     * Creates a new instance of {@link StanfordQuestionAnsweringDataset}.
     *
     * @param builder the builder object to build from
     */
    protected StanfordQuestionAnsweringDataset(Builder builder) {
        super(builder);
        this.usage = builder.usage;
        mrl = builder.getMrl();
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Path prepareUsagePath(Progress progress) throws IOException {
        Artifact artifact = mrl.getDefaultArtifact();
        mrl.prepare(artifact, progress);
        Path root = mrl.getRepository().getResourceDirectory(artifact);
        Path usagePath;
        switch(usage) {
            case TRAIN:
                usagePath = Paths.get("train-v2.0.json");
                break;
            case TEST:
                usagePath = Paths.get("dev-v2.0.json");
                break;
            case VALIDATION:
            default:
                throw new UnsupportedOperationException("Validation data not available.");
        }
        return root.resolve(usagePath);
    }

    @Override
    public void prepare(Progress progress) throws IOException, EmbeddingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Record get(NDManager manager, long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected long availableSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getData() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Since a question might have no answer, we need extra logic to find the last index of the
     * answer in the {@code TargetTextData}. There are not many consecutive questions without
     * answer, so this logic will not cause a high cost.
     *
     * @param questionInfoIndex the last index of the record in {@code questionInfoList} that needs
     *     to be preprocessed
     * @return the last index of the answer in {@code TargetTextData} that needs to be preprocessed
     */
    private int getLastAnswerIndex(int questionInfoIndex) {
        // Go backwards through the questionInfoList until it finds one with an answer
        for (; questionInfoIndex >= 0; questionInfoIndex--) {
            QuestionInfo questionInfo = questionInfoList.get(questionInfoIndex);
            if (!questionInfo.answerIndexList.isEmpty()) {
                return questionInfo.answerIndexList.get(questionInfo.answerIndexList.size() - 1);
            }
        }
        // Could not find a QuestionInfo with an answer
        return 0;
    }

    @Override
    protected void preprocess(List<String> newTextData, boolean source) throws EmbeddingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A builder for a {@link StanfordQuestionAnsweringDataset}.
     */
    public static class Builder extends TextDataset.Builder<Builder> {

        /**
         * Constructs a new builder.
         */
        public Builder() {
            artifactId = ARTIFACT_ID;
        }

        @Override
        public Builder self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public StanfordQuestionAnsweringDataset build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        MRL getMrl() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * This class stores the information of one question. {@code sourceTextData} stores not only the
     * questions, but also the titles and the contexts, and {@code targetTextData} stores right
     * answers and plausible answers. Also, there are some mapping relationships between questions
     * and the other entries, so we need this class to help us assemble the right record.
     */
    private static class QuestionInfo {

        Integer questionIndex;

        Integer titleIndex;

        Integer contextIndex;

        List<Integer> answerIndexList;

        QuestionInfo(Integer questionIndex, Integer titleIndex, Integer contextIndex) {
            this.questionIndex = questionIndex;
            this.titleIndex = titleIndex;
            this.contextIndex = contextIndex;
            this.answerIndexList = new ArrayList<>();
        }

        void addAnswer(Integer answerIndex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
