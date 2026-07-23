/*
 * Copyright 2020 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.modality.nlp.embedding;

import ai.djl.modality.nlp.DefaultVocabulary;
import ai.djl.modality.nlp.Vocabulary;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.types.SparseFormat;
import ai.djl.nn.Block;
import ai.djl.nn.core.Embedding;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;

/**
 * {@code TrainableWordEmbedding} is an implementation of {@link WordEmbedding} and {@link
 * Embedding} based on a {@link DefaultVocabulary}. This {@link WordEmbedding} is ideal when there
 * are no pre-trained embeddings available.
 */
public class TrainableWordEmbedding extends Embedding<String> implements WordEmbedding {

    private static final String DEFAULT_UNKNOWN_TOKEN = "<unk>";

    private Vocabulary vocabulary;

    /**
     * Constructs a new instance of {@code TrainableWordEmbedding} from the {@link Builder}.
     *
     * @param builder the {@link Builder}
     */
    public TrainableWordEmbedding(Builder builder) {
        super(builder);
        this.vocabulary = builder.vocabulary;
    }

    /**
     * Constructs a new instance of {@code TrainableWordEmbedding} from a {@link DefaultVocabulary}
     * and a given embedding size.
     *
     * @param vocabulary a {@link Vocabulary} to get tokens from
     * @param embeddingSize the required embedding size
     */
    public TrainableWordEmbedding(Vocabulary vocabulary, int embeddingSize) {
        this(builder().setVocabulary(vocabulary).setEmbeddingSize(embeddingSize).optDefaultItem(DEFAULT_UNKNOWN_TOKEN).optUseDefault(false));
    }

    private TrainableWordEmbedding(NDArray embedding, List<String> items) {
        super(embedding);
        this.fallthroughEmbedding = new DefaultItem(DEFAULT_UNKNOWN_TOKEN);
        this.vocabulary = new DefaultVocabulary(items);
    }

    private TrainableWordEmbedding(NDArray embedding, List<String> items, SparseFormat sparseFormat) {
        super(embedding, sparseFormat);
        this.fallthroughEmbedding = new DefaultItem(DEFAULT_UNKNOWN_TOKEN);
        this.vocabulary = new DefaultVocabulary(items);
    }

    public static TrainableWordEmbedding fromPretrained(NDArray embedding, List<String> items) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TrainableWordEmbedding fromPretrained(NDArray embedding, List<String> items, SparseFormat sparseFormat) {
        throw new UnsupportedOperationException("STUB: not implemented");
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
    public NDArray embedWord(NDArray index) throws EmbeddingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String unembedWord(NDArray word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] encode(String input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String decode(byte[] byteArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long embed(String item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> unembed(long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasItem(String item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A builder for a {@link TrainableWordEmbedding}.
     */
    public static class Builder extends Embedding.BaseBuilder<String, Builder> {

        private Vocabulary vocabulary;

        Builder() {
            super();
            this.embeddingType = String.class;
            this.defaultItem = DEFAULT_UNKNOWN_TOKEN;
        }

        public Builder setVocabulary(Vocabulary vocabulary) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Builder setType(Class<String> embeddingType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Builder self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optUnknownToken(String unknownToken) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TrainableWordEmbedding build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
