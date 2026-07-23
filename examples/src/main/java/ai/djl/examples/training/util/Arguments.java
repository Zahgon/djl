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

import ai.djl.Device;
import ai.djl.engine.Engine;
import ai.djl.util.JsonUtils;
import com.google.gson.reflect.TypeToken;
import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.DefaultParser;
import org.apache.commons.cli.HelpFormatter;
import org.apache.commons.cli.Option;
import org.apache.commons.cli.Options;
import org.apache.commons.cli.ParseException;
import java.lang.reflect.Type;
import java.util.Map;

public class Arguments {

    protected int epoch;

    protected int batchSize;

    protected int maxGpus;

    protected boolean preTrained;

    protected String outputDir;

    protected long limit;

    protected String modelDir;

    protected Map<String, String> criteria;

    protected String engine;

    protected void initialize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setCmd(CommandLine cmd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Arguments parseArgs(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Options getOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getBatchSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getEpoch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Device[] getMaxGpus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPreTrained() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getModelDir() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOutputDir() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getCriteria() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEngine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void printHelp(String msg, Options options) {
        HelpFormatter formatter = new HelpFormatter();
        formatter.setLeftPadding(1);
        formatter.setWidth(120);
        formatter.printHelp(msg, options);
    }
}
