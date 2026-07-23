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
package ai.djl.metric;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;

/**
 * A collection of {@link Metric} objects organized by metric name.
 *
 * <p>{@code Metric} is a utility class that is used in the {@link ai.djl.training.Trainer} and
 * {@link ai.djl.inference.Predictor} to capture performance and other metrics during runtime.
 *
 * <p>It is built as a collection of individual {@link Metric} classes. As a container for
 * individual metrics classes, {@code Metrics} stores them as time series data so that
 * metric-vs-timeline analysis can be performed. It also provides convenient statistical methods for
 * getting aggregated information, such as mean and percentile. The metrics is used to store key
 * performance indicators (KPIs) during inference and training runs. These KPIs include various
 * latencies, CPU and GPU memory consumption, losses, etc.
 *
 * <p>For more details about using the metrics, see the <a
 * href="https://github.com/deepjavalibrary/djl/blob/master/docs/how_to_collect_metrics.md">metrics
 * tutorial</a>.
 */
public class Metrics {

    private Map<String, List<Metric>> metrics;

    private int limit;

    private BiConsumer<Metrics, String> onLimit;

    /**
     * Constructs an empty {@code Metrics} instance.
     */
    public Metrics() {
        metrics = new ConcurrentHashMap<>();
    }

    public void setLimit(int limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOnLimit(BiConsumer<Metrics, String> onLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addMetric(Metric metric) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addMetric(String name, Number value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addMetric(String name, Number value, Unit unit, Dimension... dimensions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasMetric(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Metric> getMetric(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getMetricNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Metric latestMetric(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Metric percentile(String metricName, int percentile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double mean(String metricName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
