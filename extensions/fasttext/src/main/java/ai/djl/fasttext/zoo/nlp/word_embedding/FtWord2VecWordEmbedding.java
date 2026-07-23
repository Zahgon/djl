/*
 * Copyright 2019 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.fasttext.zoo.nlp.word_embedding;

import ai.djl.Model;
import ai.djl.fasttext.FtAbstractBlock;
import ai.djl.fasttext.FtModel;
import ai.djl.modality.nlp.Vocabulary;
import ai.djl.modality.nlp.embedding.WordEmbedding;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDManager;
import ai.djl.repository.zoo.ZooModel;

/**
 * An implementation of {@link WordEmbedding} for FastText word embeddings.
 */
public class FtWord2VecWordEmbedding implements WordEmbedding {

    private FtAbstractBlock embedding;

    private Vocabulary vocabulary;

    /**
     * Constructs a {@link FtWord2VecWordEmbedding}.
     *
     * @param model a loaded FastText wordEmbedding model or a ZooModel containing one
     * @param vocabulary the {@link Vocabulary} to get indices from
     */
    public FtWord2VecWordEmbedding(Model model, Vocabulary vocabulary) {
        if (model instanceof ZooModel) {
            model = ((ZooModel<?, ?>) model).getWrappedModel();
        }
        if (!(model instanceof FtModel)) {
            throw new IllegalArgumentException("The FtWord2VecWordEmbedding requires an FtModel");
        }
        this.embedding = ((FtModel) model).getBlock();
        this.vocabulary = vocabulary;
    }

    /**
     * Constructs a {@link FtWord2VecWordEmbedding}.
     *
     * @param embedding the word embedding
     * @param vocabulary the {@link Vocabulary} to get indices from
     */
    public FtWord2VecWordEmbedding(FtAbstractBlock embedding, Vocabulary vocabulary) {
        this.embedding = embedding;
        this.vocabulary = vocabulary;
    }

    @Override
    public boolean vocabularyContains(String word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long preprocessWordToEmbed(String word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray embedWord(NDArray index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray embedWord(NDManager manager, long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String unembedWord(NDArray word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
