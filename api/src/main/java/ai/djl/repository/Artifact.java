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
import ai.djl.util.JsonUtils;
import java.io.Serializable;
import java.net.URI;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * An {@code Artifact} is a set of data files such as a model or dataset.
 *
 * @see Repository
 */
@SuppressWarnings("PMD.LooseCoupling")
public class Artifact {

    private transient String metadataVersion;

    private String version;

    private boolean snapshot;

    private String name;

    private Map<String, String> properties;

    private Map<String, Object> arguments;

    private Map<String, String> options;

    private Map<String, Item> files;

    private transient Metadata metadata;

    private transient Version cache;

    public String getMetadataVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMetadataVersion(String metadataVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersion(String version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSnapshot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSnapshot(boolean snapshot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProperties(Map<String, String> properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getArguments(Map<String, Object> override) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getArguments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setArguments(Map<String, Object> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getOptions(Map<String, String> override) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOptions(Map<String, String> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Metadata getMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMetadata(Metadata metadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public URI getResourceUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Item> getFiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFiles(Map<String, Item> files) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasProperties(Map<String, String> filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Version getParsedVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A file (possibly compressed) within an {@link Artifact}.
     */
    public static final class Item {

        private String uri;

        private String sha1Hash;

        private String name;

        private String type;

        private long size;

        private transient String extension;

        private transient Artifact artifact;

        public String getUri() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setUri(String uri) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getSha1Hash() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setSha1Hash(String sha1Hash) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setType(String type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setSize(long size) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setName(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getExtension() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setExtension(String extension) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Artifact getArtifact() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setArtifact(Artifact artifact) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A {@link Comparator} to compare artifacts based on their version numbers.
     */
    public static final class VersionComparator implements Comparator<Artifact>, Serializable {

        private static final long serialVersionUID = 1L;

        @Override
        public int compare(Artifact o1, Artifact o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
