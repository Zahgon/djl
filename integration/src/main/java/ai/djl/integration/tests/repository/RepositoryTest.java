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
package ai.djl.integration.tests.repository;

import ai.djl.Application;
import ai.djl.repository.Artifact;
import ai.djl.repository.MRL;
import ai.djl.repository.Metadata;
import ai.djl.repository.Repository;
import ai.djl.repository.zoo.DefaultModelZoo;
import ai.djl.util.Utils;
import ai.djl.util.ZipUtils;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.io.IOException;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

public class RepositoryTest {

    @BeforeClass
    public void setUp() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @AfterClass
    public void tearDown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testSimpleRepositoryArchive() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testSimpleRepositoryArchiveWithQueryString() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Test
    public void testSimpleRepositoryDir() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
