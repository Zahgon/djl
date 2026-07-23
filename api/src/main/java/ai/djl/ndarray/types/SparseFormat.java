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
package ai.djl.ndarray.types;

/**
 * An enum representing Sparse matrix storage formats.
 *
 * <ul>
 *   <li>DENSE: Stride format
 *   <li>ROW_SPARSE: Row Sparse
 *   <li>CSR: Compressed Sparse Row
 * </ul>
 *
 * @see <a href="https://software.intel.com/en-us/node/471374">Sparse Matrix Storage Formats</a>
 */
public enum SparseFormat {

    // the dense format is accelerated by MKLDNN by default
    DENSE("default", 0),
    ROW_SPARSE("row_sparse", 1),
    CSR("csr", 2),
    COO("coo", 3);

    private String type;

    private int value;

    SparseFormat(String type, int value) {
        this.type = type;
        this.value = value;
    }

    public static SparseFormat fromValue(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
