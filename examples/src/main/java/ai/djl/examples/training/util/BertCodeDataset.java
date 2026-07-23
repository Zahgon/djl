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
package ai.djl.examples.training.util;

import ai.djl.modality.nlp.DefaultVocabulary;
import ai.djl.modality.nlp.Vocabulary;
import ai.djl.modality.nlp.preprocess.UnicodeNormalizer;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDList;
import ai.djl.ndarray.NDManager;
import ai.djl.training.dataset.Batch;
import ai.djl.training.dataset.Dataset;
import ai.djl.translate.Batchifier;
import ai.djl.translate.TranslateException;
import ai.djl.util.Progress;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * An example code dataset using the code within the DJL path.
 */
public class BertCodeDataset implements Dataset {

    private static final String UNK = "<unk>";

    private static final String CLS = "<cls>";

    private static final String SEP = "<sep>";

    private static final String MSK = "<msk>";

    private static final List<String> RESERVED_TOKENS = Collections.unmodifiableList(Arrays.asList(UNK, CLS, SEP, MSK));

    private static final int MAX_VOCABULARY_SIZE = 35000;

    private static final int MAX_SEQUENCE_LENGTH = 128;

    private static final int MAX_MASKING_PER_INSTANCE = 20;

    private List<ParsedFile> parsedFiles;

    private Vocabulary vocabulary;

    private Random rand;

    private int batchSize;

    private long epochLimit;

    private NDManager manager;

    public BertCodeDataset(int batchSize, long epochLimit, String engine) {
        this.batchSize = batchSize;
        this.epochLimit = epochLimit;
        this.manager = NDManager.newBaseManager(engine);
    }

    @Override
    public Iterable<Batch> getData(NDManager manager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void prepare(Progress progress) throws IOException, TranslateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getVocabularySize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxSequenceLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static List<Path> listSourceFiles(Path root) {
        try (Stream<Path> stream = Files.walk(root)) {
            return stream.filter(Files::isRegularFile).filter(path -> path.toString().toLowerCase().endsWith(".java")).collect(Collectors.toList());
        } catch (IOException ioe) {
            throw new IllegalStateException("Could not list files for " + root, ioe);
        }
    }

    private Vocabulary buildVocabulary() {
        if (MAX_VOCABULARY_SIZE < RESERVED_TOKENS.size()) {
            throw new IllegalArgumentException("maxSize must be at least size " + RESERVED_TOKENS.size() + " to account for reserved tokens.");
        }
        DefaultVocabulary.Builder vocabBuilder = DefaultVocabulary.builder().optMaxTokens(MAX_VOCABULARY_SIZE).optReservedTokens(RESERVED_TOKENS);
        for (ParsedFile file : parsedFiles) {
            vocabBuilder.addAll(file.tokenizedLines);
        }
        return vocabBuilder.build();
    }

    private final class EpochIterable implements Iterable<Batch>, Iterator<Batch> {

        List<MaskedInstance> maskedInstances;

        int idx;

        public EpochIterable() {
            // turn data into sentence pairs containing consecutive lines
            List<SentencePair> sentencePairs = new ArrayList<>();
            parsedFiles.forEach(parsedFile -> parsedFile.addToSentencePairs(sentencePairs));
            Collections.shuffle(sentencePairs, rand);
            // swap sentences with 50% probability for next sentence task
            for (int i = 1; i < sentencePairs.size(); i += 2) {
                sentencePairs.get(i - 1).maybeSwap(rand, sentencePairs.get(i));
            }
            // Create masked instances for training
            maskedInstances = sentencePairs.stream().limit(epochLimit).map(sentencePair -> new MaskedInstance(rand, vocabulary, sentencePair, MAX_SEQUENCE_LENGTH, MAX_MASKING_PER_INSTANCE)).collect(Collectors.toList());
            idx = batchSize;
        }

        @Override
        public Iterator<Batch> iterator() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Batch next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private NDArray batchFromList(NDManager ndManager, List<int[]> batchData) {
            return ndManager.create(batchData.toArray(new int[0][]));
        }

        private NDArray batchFromList(NDManager ndManager, List<MaskedInstance> instances, Function<MaskedInstance, int[]> f) {
            return batchFromList(ndManager, instances.stream().map(f).collect(Collectors.toList()));
        }

        private NDArray nextSentenceLabelsFromList(NDManager ndManager, List<MaskedInstance> instances) {
            return ndManager.create(instances.stream().mapToInt(MaskedInstance::getNextSentenceLabel).toArray());
        }
    }

    private static final class ParsedFile {

        final Path sourceFile;

        final List<String> normalizedLines;

        final List<List<String>> tokenizedLines;

        private ParsedFile(Path sourceFile, List<String> normalizedLines, List<List<String>> tokenizedLines) {
            this.sourceFile = sourceFile;
            this.normalizedLines = normalizedLines;
            this.tokenizedLines = tokenizedLines;
        }

        private static ParsedFile parse(Path file) {
            List<String> normalizedLines = fileToLines(file).stream().map(ParsedFile::normalizeLine).filter(line -> !line.isEmpty()).collect(Collectors.toList());
            List<List<String>> tokens = normalizedLines.stream().map(ParsedFile::tokenizeLine).collect(Collectors.toList());
            return new ParsedFile(file, normalizedLines, tokens);
        }

        private static String normalizeLine(String line) {
            if (line.isEmpty()) {
                return line;
            }
            // in source code, preceding whitespace is relevant, trailing ws is not
            // so we get the index of the last non ws char
            String unicodeNormalized = UnicodeNormalizer.normalizeDefault(line);
            int endIdx = line.length() - 1;
            while (endIdx >= 0 && Character.isWhitespace(unicodeNormalized.charAt(endIdx))) {
                endIdx--;
            }
            return line.substring(0, endIdx + 1);
        }

        private static List<String> fileToLines(Path file) {
            try {
                return Files.lines(file, StandardCharsets.UTF_8).map(ParsedFile::normalizeLine).filter(// NOPMD
                line -> !line.trim().isEmpty()).collect(Collectors.toList());
            } catch (IOException ioe) {
                throw new IllegalArgumentException("Could not read file " + file, ioe);
            }
        }

        private static List<String> tokenizeLine(String normalizedLine) {
            // note: we work on chars, as this is a quick'n'dirty example - in the real world,
            // we should work on codepoints.
            if (normalizedLine.isEmpty()) {
                return Collections.emptyList();
            }
            if (normalizedLine.length() == 1) {
                return Collections.singletonList(normalizedLine);
            }
            List<String> result = new ArrayList<>();
            final int length = normalizedLine.length();
            final StringBuilder currentToken = new StringBuilder();
            for (int idx = 0; idx <= length; ++idx) {
                char c = idx < length ? normalizedLine.charAt(idx) : 0;
                boolean isAlphabetic = Character.isAlphabetic(c);
                boolean isUpperCase = Character.isUpperCase(c);
                if (c == 0 || !isAlphabetic || isUpperCase) {
                    // we have reached the end of the string, encountered something other than a
                    // letter
                    // or reached a new part of a camel-cased word - emit a new token
                    if (currentToken.length() > 0) {
                        result.add(currentToken.toString().toLowerCase());
                        currentToken.setLength(0);
                    }
                    // if we haven't reached the end, we need to use the char
                    if (c != 0) {
                        if (!isAlphabetic) {
                            // the char is not alphabetic, turn it into a separate token
                            result.add(Character.toString(c));
                        } else {
                            currentToken.append(c);
                        }
                    }
                } else {
                    // we have a new char to append to the current token
                    currentToken.append(c);
                }
            }
            return result;
        }

        public String toDebugString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void addToSentencePairs(List<SentencePair> sentencePairs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Helper class to preprocess data for the next sentence prediction task.
     */
    private static final class SentencePair {

        List<String> sentenceA;

        List<String> sentenceB;

        boolean consecutive = true;

        private SentencePair(List<String> sentenceA, List<String> sentenceB) {
            this.sentenceA = sentenceA;
            this.sentenceB = sentenceB;
        }

        public void maybeSwap(Random rand, SentencePair other) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getTotalLength() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void truncateToTotalLength(int totalLength) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A single bert pretraining instance. Applies masking to a given sentence pair.
     */
    private static final class MaskedInstance {

        final Vocabulary vocabulary;

        final SentencePair originalSentencePair;

        final List<String> label;

        final List<String> masked;

        final int seperatorIdx;

        final List<Integer> typeIds;

        final List<Integer> maskedIndices;

        final int maxSequenceLength;

        final int maxMasking;

        public MaskedInstance(Random rand, Vocabulary vocabulary, SentencePair originalSentencePair, int maxSequenceLength, int maxMasking) {
            this.vocabulary = vocabulary;
            this.originalSentencePair = originalSentencePair;
            this.maxSequenceLength = maxSequenceLength;
            this.maxMasking = maxMasking;
            // Create input sequence of right length with control tokens added;
            // account cls & sep tokens
            int maxTokenCount = maxSequenceLength - 3;
            originalSentencePair.truncateToTotalLength(maxTokenCount);
            label = new ArrayList<>(originalSentencePair.getTotalLength() + 3);
            label.add(CLS);
            label.addAll(originalSentencePair.sentenceA);
            seperatorIdx = label.size();
            label.add(SEP);
            label.addAll(originalSentencePair.sentenceB);
            label.add(SEP);
            masked = new ArrayList<>(label);
            // create type tokens (0 = sentence a, 1, sentence b)
            typeIds = new ArrayList<>(label.size());
            int typeId = 0;
            for (String s : label) {
                typeIds.add(typeId);
                if (SEP.equals(s)) {
                    typeId++;
                }
            }
            // Randomly pick 20% of indices to mask
            int maskedCount = Math.min((int) (0.2f * label.size()), maxMasking);
            List<Integer> temp = IntStream.range(0, label.size()).boxed().collect(Collectors.toList());
            Collections.shuffle(temp, rand);
            maskedIndices = new ArrayList<>(temp.subList(0, maskedCount));
            Collections.sort(maskedIndices);
            // Perform masking of these indices
            for (int maskedIdx : maskedIndices) {
                // decide what to mask
                float r = rand.nextFloat();
                if (r < 0.8f) {
                    // 80% probability -> mask
                    masked.set(maskedIdx, MSK);
                } else if (r < 0.9f) {
                    // 10% probability -> random token
                    masked.set(maskedIdx, getRandomToken(rand));
                }
                // 10% probability: leave token as-is
            }
        }

        private String getRandomToken(Random rand) {
            return vocabulary.getToken(rand.nextInt(Math.toIntExact(vocabulary.size())));
        }

        public int[] getTokenIds() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int[] getTypeIds() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int[] getInputMask() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int[] getMaskedPositions() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getNextSentenceLabel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int[] getMaskedIds() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int[] getLabelMask() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String toDebugString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
