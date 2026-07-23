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
package ai.djl.basicdataset.tabular;

import ai.djl.Application;
import ai.djl.basicdataset.BasicDatasets;
import ai.djl.repository.Artifact;
import ai.djl.repository.MRL;
import ai.djl.repository.Repository;
import ai.djl.util.Progress;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Movielens 100k movie reviews dataset from https://grouplens.org/datasets/movielens/100k/.
 */
public final class MovieLens100k extends CsvDataset {

    private static final String ARTIFACT_ID = "movielens-100k";

    private static final String VERSION = "1.0";

    private static final String[] USER_FEATURES = { "user_id", "user_age", "user_gender", "user_occupation", "user_zipcode" };

    private static final String[] MOVIE_FEATURES = { "movie_id", "movie_title", "movie_release_date", "movie_video_release_date", "imdb_url", "unknown", "action", "adventure", "animation", "childrens", "comedy", "crime", "documentary", "drama", "fantasy", "film-noir", "horror", "musical", "mystery", "romance", "sci-fi", "thriller", "war", "western" };

    enum HeaderEnum {

        user_id, movie_id, rating, timestamp
    }

    private Usage usage;

    private MRL mrl;

    private boolean prepared;

    private Map<String, Map<String, String>> userFeaturesMap;

    private Map<String, Map<String, String>> movieFeaturesMap;

    MovieLens100k(Builder builder) {
        super(builder);
        usage = builder.usage;
        mrl = builder.getMrl();
    }

    @Override
    public String getCell(long rowIndex, String featureName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void prepare(Progress progress) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Map<String, Map<String, String>> prepareFeaturesMap(Path featureFile, String[] featureNames) throws IOException {
        URL featureFileUrl = featureFile.toUri().toURL();
        CSVFormat format = CSVFormat.Builder.create(CSVFormat.newFormat('|')).get();
        Reader reader = new InputStreamReader(new BufferedInputStream(featureFileUrl.openStream()), StandardCharsets.UTF_8);
        CSVParser csvParser = CSVParser.parse(reader, format);
        List<CSVRecord> featureRecords = csvParser.getRecords();
        Map<String, Map<String, String>> featuresMap = new ConcurrentHashMap<>();
        for (CSVRecord record : featureRecords) {
            Map<String, String> featureValues = new ConcurrentHashMap<>();
            for (int i = 0; i < featureNames.length; i++) {
                featureValues.put(featureNames[i], record.get(i));
            }
            featuresMap.put(record.get(0), featureValues);
        }
        return featuresMap;
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A builder to construct a {@link MovieLens100k}.
     */
    public static final class Builder extends CsvBuilder<Builder> {

        Repository repository;

        String groupId;

        String artifactId;

        Usage usage;

        List<String> featureArray = new ArrayList<>(Arrays.asList("user_age", "user_gender", "user_occupation", "user_zipcode", "movie_title", "movie_genres"));

        List<String> movieGenres = new ArrayList<>(Arrays.asList("unknown", "action", "adventure", "animation", "childrens", "comedy", "crime", "documentary", "drama", "fantasy", "film-noir", "horror", "musical", "mystery", "romance", "sci-fi", "thriller", "war", "western"));

        /**
         * Constructs a new builder.
         */
        Builder() {
            repository = BasicDatasets.REPOSITORY;
            groupId = BasicDatasets.GROUP_ID;
            artifactId = ARTIFACT_ID;
            usage = Usage.TRAIN;
            csvFormat = CSVFormat.TDF.builder().setHeader(HeaderEnum.class).setQuote(null).get();
        }

        @Override
        public Builder self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optUsage(Usage usage) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optRepository(Repository repository) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optGroupId(String groupId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder optArtifactId(String artifactId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<String> getAvailableFeatures() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addFeature(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public MovieLens100k build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        MRL getMrl() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
