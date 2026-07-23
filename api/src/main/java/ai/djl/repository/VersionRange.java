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

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * A {@code VersionRange} is a set of {@link Restriction}s that match some {@link Version}s.
 *
 * <p>A {@code VersionRange} should be constructed using {@link VersionRange#parse(String)}. The
 * format used by the version ranges matches the <a
 * href="https://cwiki.apache.org/confluence/display/MAVENOLD/Dependency+Mediation+and+Conflict+Resolution#DependencyMediationandConflictResolution-DependencyVersionRanges">maven
 * version range syntax</a>.
 */
public final class VersionRange {

    private static final VersionRange ANY = new VersionRange(null, Collections.emptyList());

    private Version recommendedVersion;

    private List<Restriction> restrictions;

    private VersionRange(Version recommendedVersion, List<Restriction> restrictions) {
        this.recommendedVersion = recommendedVersion;
        this.restrictions = restrictions;
    }

    public Version getRecommendedVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Restriction> getRestrictions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static VersionRange parse(String spec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Restriction parseRestriction(String spec) {
        boolean lowerBoundInclusive = spec.startsWith("[");
        boolean upperBoundInclusive = spec.endsWith("]");
        String process = spec.substring(1, spec.length() - 1).trim();
        Restriction restriction;
        int index = process.indexOf(',');
        if (index < 0) {
            if (!lowerBoundInclusive || !upperBoundInclusive) {
                throw new IllegalArgumentException("Single version must be surrounded by []: " + spec);
            }
            Version version = new Version(process);
            restriction = new Restriction(version, true, version, true);
        } else {
            String lowerBound = process.substring(0, index).trim();
            String upperBound = process.substring(index + 1).trim();
            if (lowerBound.equals(upperBound)) {
                throw new IllegalArgumentException("Range cannot have identical boundaries: " + spec);
            }
            Version lowerVersion = null;
            if (lowerBound.length() > 0) {
                lowerVersion = new Version(lowerBound);
            }
            Version upperVersion = null;
            if (upperBound.length() > 0) {
                upperVersion = new Version(upperBound);
            }
            if (upperVersion != null && lowerVersion != null && upperVersion.compareTo(lowerVersion) < 0) {
                throw new IllegalArgumentException("Range defies version ordering: " + spec);
            }
            restriction = new Restriction(lowerVersion, lowerBoundInclusive, upperVersion, upperBoundInclusive);
        }
        return restriction;
    }

    public List<Artifact> matches(List<Artifact> artifacts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(Version version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(Artifact artifact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
