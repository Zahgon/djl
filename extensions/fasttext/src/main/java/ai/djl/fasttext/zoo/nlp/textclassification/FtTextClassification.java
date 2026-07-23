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
package ai.djl.fasttext.zoo.nlp.textclassification;

import ai.djl.fasttext.FtAbstractBlock;
import ai.djl.fasttext.FtTrainingConfig;
import ai.djl.fasttext.jni.FtWrapper;
import ai.djl.fasttext.zoo.nlp.word_embedding.FtWordEmbeddingBlock;
import ai.djl.modality.Classifications;
import ai.djl.ndarray.NDList;
import ai.djl.training.ParameterStore;
import ai.djl.training.TrainingResult;
import ai.djl.training.dataset.RawDataset;
import ai.djl.util.PairList;
import ai.djl.util.passthrough.PassthroughNDArray;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * A {@link FtAbstractBlock} for {@link ai.djl.Application.NLP#TEXT_CLASSIFICATION}.
 */
public class FtTextClassification extends FtAbstractBlock {

    public static final String DEFAULT_LABEL_PREFIX = "__label__";

    private String labelPrefix;

    private TrainingResult trainingResult;

    /**
     * Constructs a {@link FtTextClassification}.
     *
     * @param fta the {@link FtWrapper} containing the "fasttext model"
     * @param labelPrefix the prefix to use for labels
     */
    public FtTextClassification(FtWrapper fta, String labelPrefix) {
        super(fta);
        this.labelPrefix = labelPrefix;
    }

    public static FtTextClassification fit(FtTrainingConfig config, RawDataset<Path> dataset) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLabelPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TrainingResult getTrainingResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected NDList forwardInternal(ParameterStore parameterStore, NDList inputs, boolean training, PairList<String, Object> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FtWordEmbeddingBlock toWordEmbedding() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Classifications classify(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Classifications classify(String text, int topK) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
