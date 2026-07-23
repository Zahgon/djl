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
package ai.djl.mxnet.jnarator;

import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.DefaultParser;
import org.apache.commons.cli.HelpFormatter;
import org.apache.commons.cli.Option;
import org.apache.commons.cli.Options;
import org.apache.commons.cli.ParseException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.Properties;

public final class Main {

    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    private Main() {
    }

    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final class Config {

        private String library;

        private String packageName;

        private String output;

        private String[] headerFiles;

        private String mappingFile;

        public Config(CommandLine cmd) {
            library = cmd.getOptionValue("library");
            packageName = cmd.getOptionValue("package");
            output = cmd.getOptionValue("output");
            headerFiles = cmd.getOptionValues("header");
            mappingFile = cmd.getOptionValue("mappingFile");
        }

        public static Options getOptions() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getLibrary() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getPackageName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getOutput() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String[] getHeaderFiles() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getMappingFile() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
