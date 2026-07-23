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
package ai.djl.repository;

import ai.djl.Application;
import ai.djl.util.Progress;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * The {@code MRL} (Machine learning Resource Locator) is a pointer to a {@link Metadata} "resource"
 * on a machine learning {@link Repository}.
 *
 * <p>Each mrl references a single metadata file (parsed to {@link Metadata} and the collection of
 * artifacts located within it. Those artifacts all share the same groupId and artifactId, but can
 * differ based on the name and properties.
 *
 * <p>The mrl consists of three different properties:
 *
 * <ul>
 *   <li>type - The resource type, e.g. model or dataset.
 *   <li>application - The resource application (See {@link Application}).
 *   <li>groupId - The group id identifies the group publishing the artifacts using a reverse domain
 *       name system.
 *   <li>artifactId - The artifact id identifies the different artifacts published by a single
 *       group.
 * </ul>
 */
public final class MRL {

    private static final Logger logger = LoggerFactory.getLogger(MRL.class);

    private String type;

    private Application application;

    private String groupId;

    private String artifactId;

    private String version;

    private String artifactName;

    private Repository repository;

    private Metadata metadata;

    /**
     * Constructs an MRL.
     *
     * @param repository the {@link Repository}
     * @param type the resource type
     * @param application the resource application
     * @param groupId the desired groupId
     * @param artifactId the desired artifactId
     * @param version the resource version
     * @param artifactName the desired artifact name
     */
    private MRL(Repository repository, String type, Application application, String groupId, String artifactId, String version, String artifactName) {
        this.repository = repository;
        this.type = type;
        this.application = application;
        this.groupId = groupId;
        this.artifactId = artifactId;
        this.version = version;
        this.artifactName = artifactName;
    }

    public static MRL model(Repository repository, Application application, String groupId, String artifactId, String version, String artifactName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MRL dataset(Repository repository, Application application, String groupId, String artifactId, String version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MRL undefined(Repository repository, String groupId, String artifactId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public URI toURI() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Repository getRepository() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Application getApplication() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getGroupId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getArtifactId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Artifact getDefaultArtifact() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Artifact match(Map<String, String> criteria) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Artifact> listArtifacts() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPrepared(Artifact artifact) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void prepare(Artifact artifact) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void prepare(Artifact artifact, Progress progress) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns all the artifacts that match a given criteria.
     *
     * @param criteria the criteria to match against
     * @return all the artifacts that match a given criteria
     * @throws IOException for errors while loading the model
     */
    private List<Artifact> search(Map<String, String> criteria) throws IOException {
        return getMetadata().search(VersionRange.parse(version), criteria);
    }

    private Metadata getMetadata() throws IOException {
        if (metadata == null) {
            metadata = repository.locate(this);
            if (metadata == null) {
                throw new IOException(this + " resource not found.");
            }
        }
        return metadata;
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
