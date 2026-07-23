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

import ai.djl.util.JsonUtils;
import ai.djl.util.Utils;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.Writer;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * A {@code RemoteRepository} is a {@link Repository} located on a remote web server.
 *
 * @see Repository
 */
public class RemoteRepository extends AbstractRepository {

    private static final long ONE_DAY = Duration.ofDays(1).toMillis();

    private List<MRL> resources;

    /**
     * Constructs a remote repository.
     *
     * @param name the repository name
     * @param uri the repository location
     */
    public RemoteRepository(String name, URI uri) {
        super(name, uri);
    }

    @Override
    public boolean isRemote() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Metadata locate(MRL mrl) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Artifact resolve(MRL mrl, Map<String, String> filter) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<MRL> getResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addResource(MRL mrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
