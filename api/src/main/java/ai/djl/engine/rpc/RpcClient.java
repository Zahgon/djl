/*
 * Copyright 2025 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.engine.rpc;

import ai.djl.inference.streaming.ChunkedBytesSupplier;
import ai.djl.modality.Input;
import ai.djl.modality.Output;
import ai.djl.ndarray.BytesSupplier;
import ai.djl.util.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

/**
 * A client used to connect to remote model server.
 */
public final class RpcClient {

    private static final Logger logger = LoggerFactory.getLogger(RpcClient.class);

    private static final Set<String> RESERVED_KEYS = new HashSet<>(Arrays.asList("engine", "translatorfactory", "translator", "model_name", "artifact_id", "application", "task", "djl_rpc_uri", "method", "api_key", "content-type"));

    private URL url;

    private String method;

    private Map<CaseInsensitiveKey, String> headers;

    private RpcClient(URL url, String method, Map<CaseInsensitiveKey, String> headers) {
        this.url = url;
        this.method = method;
        this.headers = headers;
    }

    public static RpcClient getClient(Map<String, ?> arguments) throws MalformedURLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Output send(Input input) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String getOrDefault(Map<String, ?> arguments, String key, String def) {
        for (Map.Entry<String, ?> entry : arguments.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(key)) {
                return entry.getValue().toString();
            }
        }
        return def;
    }

    private static Void handleStream(HttpURLConnection conn, ChunkedBytesSupplier cbs) {
        BytesSupplier pendingChunk = null;
        try (Reader r = new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8);
            BufferedReader reader = new BufferedReader(r)) {
            String line;
            StringBuilder sb = new StringBuilder();
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("data: ")) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(line.substring(6));
                } else if (line.startsWith("event: ")) {
                    // ignore
                    continue;
                } else if (!line.isEmpty()) {
                    // jsonlines
                    if (pendingChunk != null) {
                        cbs.appendContent(pendingChunk, false);
                    }
                    pendingChunk = BytesSupplier.wrap(line);
                } else if (sb.length() > 0) {
                    if (pendingChunk != null) {
                        cbs.appendContent(pendingChunk, false);
                    }
                    pendingChunk = BytesSupplier.wrap(sb.toString());
                    sb.setLength(0);
                }
            }
        } catch (IOException e) {
            logger.warn("Failed run inference.", e);
            cbs.appendContent(BytesSupplier.wrap("connection abort exceptionally"), false);
        } finally {
            if (pendingChunk == null) {
                pendingChunk = BytesSupplier.wrap(new byte[0]);
            }
            cbs.appendContent(pendingChunk, true);
            conn.disconnect();
        }
        return null;
    }

    static final class CaseInsensitiveKey {

        String key;

        public CaseInsensitiveKey(String key) {
            this.key = key;
        }

        @Override
        public boolean equals(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
