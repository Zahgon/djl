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
import ai.djl.repository.zoo.DefaultModelZoo;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * A {@code Metadata} is a collection of {@link Artifact}s with unified metadata (including {@link
 * MRL}) that are stored in the same "metadata.json" file.
 *
 * <p>All of the artifacts located within the metadata share the data defined at the metadata level
 * such as name, description, and website. The key difference between the artifacts within the same
 * metadata are the properties.
 *
 * @see Repository
 */
public class Metadata {

    private String metadataVersion;

    private String resourceType;

    private String application;

    protected String groupId;

    protected String artifactId;

    private String name;

    private String description;

    private String website;

    protected Map<String, License> licenses;

    protected List<Artifact> artifacts;

    private Date lastUpdated;

    private transient Application applicationClass;

    private transient URI repositoryUri;

    public List<Artifact> search(VersionRange versionRange, Map<String, String> filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMetadataVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMetadataVersion(String metadataVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getResourceType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResourceType(String resourceType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getGroupId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGroupId(String groupId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getArtifactId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setArtifactId(String artifactId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getWebsite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setWebsite(String website) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Application getApplication() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void setApplication(Application application) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, License> getLicenses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLicense(Map<String, License> licenses) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addLicense(License license) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Artifact> getArtifacts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setArtifacts(List<Artifact> artifacts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addArtifact(Artifact artifact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getLastUpdated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLastUpdated(Date lastUpdated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public URI getRepositoryUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRepositoryUri(URI repositoryUri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void init(Map<String, String> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A {@code Metadata} class that matches all any search criteria.
     */
    public static final class MatchAllMetadata extends Metadata {

        /**
         * Creates a {@code MatchAllMetadata} instance.
         */
        public MatchAllMetadata() {
            groupId = DefaultModelZoo.GROUP_ID;
            artifacts = Collections.emptyList();
            setApplication(Application.UNDEFINED);
        }

        @Override
        public List<Artifact> search(VersionRange versionRange, Map<String, String> filter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
