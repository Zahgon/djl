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
package ai.djl.integration.util;

import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.Option;
import org.apache.commons.cli.Options;

public class Arguments {

    private String methodName;

    private String className;

    private String packageName;

    private int duration;

    private int iteration = 1;

    public Arguments(CommandLine cmd) {
        methodName = cmd.getOptionValue("method-name");
        className = cmd.getOptionValue("class-name");
        if (cmd.hasOption("package-name")) {
            packageName = cmd.getOptionValue("package-name");
        } else {
            packageName = "ai.djl.integration.tests.";
        }
        if (cmd.hasOption("duration")) {
            duration = Integer.parseInt(cmd.getOptionValue("duration"));
        }
        if (cmd.hasOption("iteration")) {
            iteration = Integer.parseInt(cmd.getOptionValue("iteration"));
        }
    }

    public static Options getOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIteration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPackageName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getClassName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMethodName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
