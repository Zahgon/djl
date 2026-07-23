/*
 * Copyright 2023 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.inference.streaming;

import ai.djl.ndarray.NDList;
import ai.djl.translate.Translator;
import ai.djl.translate.TranslatorContext;
import java.util.stream.Stream;

/**
 * An expansion of the {@link Translator} with postProcessing for the {@link StreamingBlock} (used
 * by {@link ai.djl.inference.Predictor#streamingPredict(Object)}.
 *
 * @param <I> the input type
 * @param <O> the output type
 */
public interface StreamingTranslator<I, O> extends Translator<I, O> {

    /**
     * Processes the output NDList to the corresponding output object.
     *
     * @param ctx the toolkit used for post-processing
     * @param list the output NDList after inference, usually immutable in engines like
     *     PyTorch. @see <a href="https://github.com/deepjavalibrary/djl/issues/1774">Issue 1774</a>
     * @return the output object of expected type
     * @throws Exception if an error occurs during processing output
     */
    @SuppressWarnings("PMD.SignatureDeclareThrowsException")
    StreamOutput<O> processStreamOutput(TranslatorContext ctx, Stream<NDList> list) throws Exception;

    /**
     * Returns what kind of {@link StreamOutput} this {@link StreamingTranslator} supports.
     *
     * @return what kind of {@link StreamOutput} this {@link StreamingTranslator} supports
     */
    Support getSupport();

    default boolean supportsIterative() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean supportsAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A {@link StreamOutput} represents a streamable output type (either iterative or
     * asynchronous).
     *
     * <p>There are two modes for the {@link StreamOutput}. When using it, you must choose one of
     * the modes and can only access it once. Any other usage including trying both modes or trying
     * one mode twice will result in an {@link IllegalStateException}.
     *
     * <p>The first mode is the iterative mode which can be used by calling {@link
     * #getIterativeOutput()}, it returns a result that has an internal iterate method. When calling
     * the iterating method, it will compute an additional part of the output.
     *
     * <p>The second mode is asynchronous mode. Here, you can produce a mutable output object by
     * calling {@link #getAsyncOutput()}. Then, calling {@link #computeAsyncOutput()} will
     * synchronously compute the results and deposit them into the prepared output. This method
     * works best with manual threading where the worker can return the template result to another
     * thread and then continue to compute it.
     *
     * @param <O> the output type
     */
    abstract class StreamOutput<O> {

        private O output;

        private boolean computed;

        public final O getAsyncOutput() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Performs the internal implementation of {@link #getAsyncOutput()}.
         *
         * @return the output for {@link #getAsyncOutput()}.
         */
        protected abstract O buildAsyncOutput();

        public final void computeAsyncOutput() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Performs the internal implementation of {@link #computeAsyncOutput()}.
         *
         * @param output the output object returned by the earlier call to {@link
         *     #getAsyncOutput()}.
         */
        protected abstract void computeAsyncOutputInternal(O output);

        public final O getIterativeOutput() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Performs the internal implementation of {@link #getIterativeOutput()}.
         *
         * @return the output for {@link #getIterativeOutput()}
         */
        public abstract O getIterativeOutputInternal();
    }

    /**
     * What types of {@link StreamOutput}s are supported by a {@link StreamingTranslator}.
     */
    enum Support {

        /**
         * Supports {@link #iterative()} but not {@link #async()}.
         */
        ITERATIVE(true, false),
        /**
         * Supports {@link #async()} but not {@link #iterative()}.
         */
        ASYNC(false, true),
        /**
         * Supports both {@link #iterative()} and {@link #async()}.
         */
        BOTH(true, true);

        private boolean iterative;

        private boolean async;

        Support(boolean iterative, boolean async) {
            this.iterative = iterative;
            this.async = async;
        }

        public boolean iterative() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean async() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
