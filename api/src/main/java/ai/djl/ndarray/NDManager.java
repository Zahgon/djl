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
package ai.djl.ndarray;

import ai.djl.Device;
import ai.djl.engine.Engine;
import ai.djl.engine.EngineException;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.translate.Translator;
import ai.djl.translate.TranslatorContext;
import ai.djl.util.Float16Utils;
import ai.djl.util.PairList;
import ai.djl.util.passthrough.PassthroughNDManager;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/**
 * NDArray managers are used to create <I>NDArrays</I> (n-dimensional array on native engine).
 *
 * <p>NDManager is implemented in each deep learning {@link Engine}. {@link NDArray}s are resources
 * that are allocated in each deep learning engine's native memory space. NDManager is the key class
 * that manages these native resources.
 *
 * <p>NDArray can only be created through NDManager. By default, NDArray's lifecycle is attached to
 * the creator NDManager. NDManager itself implements {@link AutoCloseable}. When NDManager is
 * closed, all the resource associated with it will be closed as well.
 *
 * <p>A typical place to obtain NDManager is in {@link Translator#processInput(TranslatorContext,
 * Object)} or {@link Translator#processOutput(TranslatorContext, NDList)}.
 *
 * <p>The following is an example of how to use NDManager:
 *
 * <pre>
 * public class MyTranslator implements Translator&lt;FloatBuffer, String&gt; {
 *
 *     &#064;Override
 *     public NDList processInput(TranslatorContext ctx, FloatBuffer input) {
 *         <b>NDManager manager = ctx.getNDManager();</b>
 *         NDArray array = <b>manager</b>.create(shape);
 *         array.set(input);
 *         return new NDList(array);
 *     } // NDArrays created in this method will be closed after method return.
 * }
 * </pre>
 *
 * <p>NDManager has a hierarchical structure; it has a single parent NDManager and has child
 * NDManagers. When the parent NDManager is closed, all children will be closed as well.
 *
 * <p>The DJL engine manages NDManager's lifecycle by default. You only need to manage the user
 * created child NDManager. The child NDManager becomes useful when you create a large number of
 * temporary NDArrays and want to free the resources earlier than the parent NDManager's lifecycle.
 *
 * <p>The following is an example of such a use case:
 *
 * <pre>
 * public class MyTranslator implements Translator&lt;List&lt;FloatBuffer&gt;&gt;, String&gt; {
 *
 *     &#064;Override
 *     public NDList processInput(TranslatorContext ctx, List&lt;FloatBuffer&gt; input) {
 *         NDManager manager = ctx.getNDManager();
 *         NDArray array = manager.create(shape, dataType);
 *         for (int i = 0; i &lt; input.size(); ++i) {
 *             try (<b>NDManager childManager = manager.newSubManager()</b>) {
 *                  NDArray tmp = <b>childManager</b>.create(itemShape);
 *                  tmp.put(input.get(i);
 *                  array.put(i, tmp);
 *             } // NDArray <i>tmp</i> will be closed here
 *         }
 *         return new NDList(array);
 *     }
 * }
 * </pre>
 *
 * <p>You can also close an individual NDArray. NDManager won't close an NDArray that's already been
 * closed. In certain use cases, you might want to return an NDArray outside of NDManager's scope.
 *
 * @see NDArray
 * @see Translator
 * @see TranslatorContext#getNDManager()
 * @see <a
 *     href="https://github.com/deepjavalibrary/djl/blob/master/docs/development/memory_management.md">NDArray
 *     Memory Management Guide</a>
 */
public interface NDManager extends AutoCloseable {

    AtomicLong UID_GENERATOR = new AtomicLong();

    static String nextUid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NDManager newBaseManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NDManager newBaseManager(Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NDManager newBaseManager(String engineName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NDManager newBaseManager(Device device, String engineName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NDManager subManagerOf(NDResource resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the default context used in Engine.
     *
     * <p>The default type is defined by whether the deep learning engine is recognizing GPUs
     * available on your machine. If there is no GPU available, CPU will be used.
     *
     * @return a {@link Device}
     */
    Device defaultDevice();

    /**
     * Allocates a new engine specific direct byte buffer.
     *
     * @param capacity the new buffer's capacity, in bytes
     * @return the new byte buffer
     */
    ByteBuffer allocateDirect(int capacity);

    /**
     * Creates a new {@code NDArray} if the input {@link NDArray} is from an external engine.
     *
     * @param array the input {@code NDArray}
     * @return a new {@code NDArray} if the input {@code NDArray} is from external engine
     */
    NDArray from(NDArray array);

    default NDArray create(Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(Number data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(float data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(int data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(double data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(long data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(byte data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(boolean data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(String data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(String[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(String[] data, Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(String[] data, Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a String {@link NDArray} based on the provided shape.
     *
     * @param data the flattened String array
     * @param charset the charset to decode the string
     * @param shape the shape of the String NDArray
     * @return a new instance of {@code NDArray}
     */
    NDArray create(String[] data, Charset charset, Shape shape);

    default NDArray create(float[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(int[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(double[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(long[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(byte[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(boolean[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(float[][] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(int[][] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(double[][] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(long[][] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(byte[][] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(boolean[][] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(Buffer data, Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an uninitialized instance of {@link NDArray} with specified {@link Shape}, and {@link
     * DataType}.
     *
     * @param shape the {@link Shape} of the {@link NDArray}
     * @param dataType the {@link DataType} of the {@link NDArray}
     * @return a new instance of {@link NDArray}
     */
    NDArray create(Shape shape, DataType dataType);

    default NDArray create(Buffer data, Shape shape, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(float[] data, Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(int[] data, Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(double[] data, Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(long[] data, Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(byte[] data, Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(boolean[] data, Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray create(Shape shape, DataType dataType, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray createCSR(float[] data, long[] indptr, long[] indices, Shape shape, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray createCSR(Buffer data, long[] indptr, long[] indices, Shape shape, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a Compressed Sparse Row Storage (CSR) Format Matrix.
     *
     * @param data the data to set for the CSR Matrix
     * @param indptr the indptr array is what will help identify the rows where the data appears
     * @param indices the indices array stores the column index for each non-zero element in data
     * @param shape the {@link Shape} of the {@link NDArray}
     * @return a new instance of {@link NDArray}
     */
    NDArray createCSR(Buffer data, long[] indptr, long[] indices, Shape shape);

    default NDArray createRowSparse(Buffer data, Shape dataShape, long[] indices, Shape shape, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Stores the matrix in row sparse format.
     *
     * @param data the data to set for the Row Sparse {@link NDArray}
     * @param dataShape the {@link Shape} of the data {@link NDArray}
     * @param indices the indices to store the data
     * @param shape the {@link Shape} of the {@link NDArray}
     * @return a new instance of {@link NDArray}
     */
    NDArray createRowSparse(Buffer data, Shape dataShape, long[] indices, Shape shape);

    /**
     * Creates a Coordinate Format (COO) Matrix.
     *
     * @param data the data to set for the Coordinate format {@link NDArray}
     * @param indices the matrix represent indices
     * @param shape the {@link Shape} of the {@link NDArray}
     * @return a new instance of {@link NDArray}
     */
    NDArray createCoo(Buffer data, long[][] indices, Shape shape);

    default NDArray decode(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray decode(InputStream is) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Loads the NDArrays saved to a file.
     *
     * @param path the path to the file
     * @return the loaded arrays
     */
    NDList load(Path path);

    default NDList load(Path path, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the name for the NDManager.
     *
     * @param name the name assigned to the manager
     */
    void setName(String name);

    /**
     * Gets the name of the NDManager.
     *
     * @return name
     */
    String getName();

    default NDArray zeros(Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray zeros(Shape shape, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray zeros(Shape shape, DataType dataType, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray ones(Shape shape, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray ones(Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray ones(Shape shape, DataType dataType, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray full(Shape shape, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray full(Shape shape, float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return a new {@code NDArray} of given shape, filled with value.
     *
     * @param shape shape of a new {@code NDArray}
     * @param value fill value
     * @param dataType the desired data-type for the {@link NDArray}
     * @return {@code NDArray} of fill value with the given shape
     */
    NDArray full(Shape shape, float value, DataType dataType);

    default NDArray full(Shape shape, float value, DataType dataType, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray arange(int stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray arange(float stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray arange(int start, int stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray arange(float start, float stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray arange(int start, int stop, int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray arange(float start, float stop, float step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray arange(int start, int stop, int step, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns evenly spaced values within a given interval.
     *
     * <p>Values are generated within the half-open interval [start, stop) (in other words, the
     * interval including start but excluding stop). For integer arguments, the function is
     * equivalent to the Python built-in range function, but returns an instance of {@link NDArray}
     * rather than a list.
     *
     * @param start the start of interval. The interval includes this value
     * @param stop the end of interval. The interval does not include this value
     * @param step the spacing between values
     * @param dataType the {@link DataType} of the {@link NDArray}
     * @return a new instance of {@link NDArray}
     */
    NDArray arange(float start, float stop, float step, DataType dataType);

    default NDArray arange(float start, float stop, float step, DataType dataType, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray eye(int rows) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray eye(int rows, int k) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray eye(int rows, int cols, int k) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a 2-D array with ones on the diagonal and zeros elsewhere.
     *
     * @param rows the number of rows int the output
     * @param cols the number of columns in the output
     * @param k the index of the diagonal: a positive value refers to an upper diagonal, and a
     *     negative value to a lower diagonal
     * @param dataType the {@link DataType} of the {@link NDArray}
     * @return a {@link NDArray} where all elements are equal to zero, except for the k-th diagonal,
     *     whose values are equal to one
     */
    NDArray eye(int rows, int cols, int k, DataType dataType);

    default NDArray eye(int rows, int cols, int k, DataType dataType, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray linspace(int start, int stop, int num) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray linspace(float start, float stop, int num) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray linspace(int start, int stop, int num, boolean endpoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns evenly spaced numbers over a specified interval.
     *
     * <p>Returns num evenly spaced samples, calculated over the interval [start, stop].The endpoint
     * of the interval can optionally be excluded.
     *
     * @param start the starting value of the sequence
     * @param stop the end value of the sequence
     * @param num the number of samples to generate
     * @param endpoint if {@code true}, stop is the last sample, otherwise, it is not included
     * @return a new instance of {@link NDArray}
     */
    NDArray linspace(float start, float stop, int num, boolean endpoint);

    default NDArray linspace(float start, float stop, int num, boolean endpoint, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns random integer values from low (inclusive) to high (exclusive).
     *
     * @param low Lowest (signed) longs to be drawn from the distribution
     * @param high one above the largest (signed) long to be drawn from the distribution
     * @param shape the {@link Shape} of the {@link NDArray}
     * @param dataType the {@link DataType} of the {@link NDArray}
     * @return the drawn samples {@link NDArray}
     */
    NDArray randomInteger(long low, long high, Shape shape, DataType dataType);

    /**
     * Returns a random permutation of integers from 0 to n - 1.
     *
     * @param n (int) – the upper bound (exclusive)
     * @return a random permutation of integers from 0 to n - 1.
     */
    NDArray randomPermutation(long n);

    default NDArray randomUniform(float low, float high, Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draws samples from a uniform distribution.
     *
     * <p>Samples are uniformly distributed over the half-open interval [low, high) (includes low,
     * but excludes high). In other words, any value within the given interval is equally likely to
     * be drawn by uniform.
     *
     * @param low the lower boundary of the output interval. All values generated will be greater
     *     than or equal to low.
     * @param high the upper boundary of the output interval. All values generated will be less than
     *     high.
     * @param shape the {@link Shape} of the {@link NDArray}
     * @param dataType the {@link DataType} of the {@link NDArray}
     * @return the drawn samples {@link NDArray}
     */
    NDArray randomUniform(float low, float high, Shape shape, DataType dataType);

    default NDArray randomUniform(float low, float high, Shape shape, DataType dataType, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray randomNormal(Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray randomNormal(Shape shape, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draws random samples from a normal (Gaussian) distribution.
     *
     * @param loc the mean (centre) of the distribution
     * @param scale the standard deviation (spread or "width") of the distribution
     * @param shape the output {@link Shape}
     * @param dataType the {@link DataType} of the {@link NDArray}
     * @return the drawn samples {@link NDArray}
     */
    NDArray randomNormal(float loc, float scale, Shape shape, DataType dataType);

    default NDArray randomNormal(float loc, float scale, Shape shape, DataType dataType, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray truncatedNormal(Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NDArray truncatedNormal(Shape shape, DataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draws random samples from a normal (Gaussian) distribution, discarding and re-drawing any
     * samples that are more than two standard deviations from the mean.
     *
     * @param loc the mean (centre) of the distribution
     * @param scale the standard deviation (spread or "width") of the distribution
     * @param shape the output {@link Shape}
     * @param dataType the {@link DataType} of the {@link NDArray}
     * @return the drawn samples {@link NDArray}
     */
    NDArray truncatedNormal(float loc, float scale, Shape shape, DataType dataType);

    default NDArray truncatedNormal(float loc, float scale, Shape shape, DataType dataType, Device device) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draw samples from a multinomial distribution.
     *
     * <p>The multinomial distribution is a multivariate generalization of the binomial
     * distribution. Take an experiment with one of p possible outcomes. An example of such an
     * experiment is throwing a dice, where the outcome can be 1 through 6. Each sample drawn from
     * the distribution represents n such experiments. Its values, X_i = [X_0, X_1, ..., X_p],
     * represent the number of times the outcome was i.
     *
     * @param n the number of experiments
     * @param pValues the probabilities of each of the p different outcomes. These should sum to 1
     *     The last element is always assumed to account for the remaining probability, as long as
     *     pValues.sum().getFloat() &lt;= 1)
     * @return the drawn samples {@link NDArray}
     */
    NDArray randomMultinomial(int n, NDArray pValues);

    /**
     * Draw samples from a multinomial distribution.
     *
     * <p>The multinomial distribution is a multivariate generalization of the binomial
     * distribution. Take an experiment with one of p possible outcomes. An example of such an
     * experiment is throwing a dice, where the outcome can be 1 through 6. Each sample drawn from
     * the distribution represents n such experiments. Its values, X_i = [X_0, X_1, ..., X_p],
     * represent the number of times the outcome was i.
     *
     * @param n the number of experiments
     * @param pValues the probabilities of each of the p different outcomes. These should sum to 1
     *     The last element is always assumed to account for the remaining probability, as long as
     *     pValues.sum().getFloat() &lt;= 1)
     * @param shape the output {@link Shape}
     * @return the drawn samples {@link NDArray}
     */
    NDArray randomMultinomial(int n, NDArray pValues, Shape shape);

    /**
     * Concurrent sampling from multiple normal distributions with parameters *mu* (mean) and
     * *sigma* (standard deviation).
     *
     * @param mu Means of the distributions
     * @param sigma Standard deviations of the distributions
     * @return the drawn samples {@link NDArray}
     */
    NDArray sampleNormal(NDArray mu, NDArray sigma);

    /**
     * Concurrent sampling from multiple normal distributions with parameters *mu* (mean) and
     * *sigma* (standard deviation).
     *
     * @param mu Means of the distributions
     * @param sigma Standard deviations of the distributions
     * @param shape Shape to be sampled from each random distribution
     * @return the drawn samples {@link NDArray}
     */
    NDArray sampleNormal(NDArray mu, NDArray sigma, Shape shape);

    /**
     * Draw random samples from a Poisson distribution.
     *
     * <p>Samples are distributed according to a Poisson distribution parametrized by *lambda*
     * (rate). Samples will always be returned as a floating point data type.
     *
     * @param lam Lambda (rate) parameters of the distributions
     * @return the drawn samples {@link NDArray}
     */
    NDArray samplePoisson(NDArray lam);

    /**
     * Draw random samples from a Poisson distribution.
     *
     * <p>Samples are distributed according to a Poisson distribution parametrized by *lambda*
     * (rate). Samples will always be returned as a floating point data type.
     *
     * @param lam Lambda (rate) parameters of the distributions
     * @param shape Shape to be sampled from each random distribution
     * @return the drawn samples {@link NDArray}
     */
    NDArray samplePoisson(NDArray lam, Shape shape);

    /**
     * Draw random samples from a gamma distribution.
     *
     * <p>Samples are distributed according to a gamma distribution parametrized by *alpha* (shape)
     * and *beta* (scale).
     *
     * @param alpha The shape of the gamma distribution
     * @param beta The scale of the gamma distribution
     * @return the drawn samples {@link NDArray}
     */
    NDArray sampleGamma(NDArray alpha, NDArray beta);

    /**
     * Draw random samples from a gamma distribution.
     *
     * <p>Samples are distributed according to a gamma distribution parametrized by *alpha* (shape)
     * and *beta* (scale).
     *
     * @param alpha The shape of the gamma distribution
     * @param beta The scale of the gamma distribution
     * @param shape Shape to be sampled from each random distribution
     * @return the drawn samples {@link NDArray}
     */
    NDArray sampleGamma(NDArray alpha, NDArray beta, Shape shape);

    default NDArray hanningWindow(long numPoints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if the manager is still valid.
     *
     * @return the current status
     */
    boolean isOpen();

    /**
     * Caps this manager to prevent unintentional attachment of resources. This is useful to detect
     * memory leaks at an early point in time. The attachment of sub managers is still allowed after
     * this method has been called.
     */
    void cap();

    /**
     * Returns the parent {@code NDManager}.
     *
     * @return the parent {@code NDManager}
     */
    NDManager getParentManager();

    /**
     * Creates a child {@code NDManager}.
     *
     * <p>Child {@code NDManager} will inherit default {@link Device} from this {@code NDManager}.
     *
     * @return a child {@code NDManager}
     */
    NDManager newSubManager();

    /**
     * Creates a child {@code NDManager} with specified default {@link Device}.
     *
     * @param device the default {@link Device}
     * @return a child {@code NDManager}
     */
    NDManager newSubManager(Device device);

    /**
     * Returns the default {@link Device} of this {@code NDManager}.
     *
     * @return the default {@link Device} of this {@code NDManager}
     */
    Device getDevice();

    /**
     * Returns all {@link NDArray}s managed by this manager (including recursively).
     *
     * @return all {@link NDArray}s managed by this manager (including recursively)
     */
    List<NDArray> getManagedArrays();

    /**
     * Attaches a resource to this {@code NDManager}.
     *
     * <p>The attached resource will be closed when this {@code NDManager} is closed.
     *
     * <p>This attachment is internal. Many resources will internally track which manager they are
     * attached to. In that case, you should call {@link NDResource#attach(NDManager)} instead and
     * that should then call attachInternal.
     *
     * @param resourceId the unique resourceId
     * @param resource the {@link AutoCloseable} resource to be attached
     */
    void attachInternal(String resourceId, AutoCloseable... resource);

    /**
     * Attaches a resource to this {@code NDManager} circumventing any cap protection.
     *
     * <p>The attached resource will be closed when this {@code NDManager} is closed.
     *
     * <p>This attachment is internal. Many resources will internally track which manager they are
     * attached to. In that case, you should call {@link NDResource#attach(NDManager)} instead and
     * that should then call attachInternal.
     *
     * @param resourceId the unique resourceId
     * @param resource the {@link AutoCloseable} resource to be attached
     */
    void attachUncappedInternal(String resourceId, AutoCloseable resource);

    /**
     * Temporarily attaches a resource to this {@code NDManager} to be returned when this is closed.
     *
     * <p>The attached resource will be returned to it's original manager when this {@code
     * NDManager} is closed.
     *
     * <p>This attachment is internal. Many resources will internally track which manager they are
     * attached to. In that case, you should call {@link NDResource#attach(NDManager)} instead and
     * that should then call tempAttachInternal.
     *
     * @param originalManager the original manager to return the resource to
     * @param resourceId the unique resourceId
     * @param resource the {@link AutoCloseable} resource to be attached
     */
    void tempAttachInternal(NDManager originalManager, String resourceId, NDResource resource);

    /**
     * Detaches a {@link NDArray} from this {@code NDManager}'s lifecycle.
     *
     * <p>The detached {@link NDArray} become un-managed, it's user's responsibility to close the
     * resource. Failed to close the resource has to wait on GC to be freed, and might cause out of
     * native memory.
     *
     * <p>This detach is internal. Many resources will internally track which manager they are
     * attached to. In that case, you should call {@link NDResource#detach()} instead and that
     * should then call detachInternal.
     *
     * @param resourceId the resourceId to be removed from this {@code NDManager}'s lifecycle
     */
    void detachInternal(String resourceId);

    default <T extends NDResource> T ret(T resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void attachAll(NDResource... resources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void tempAttachAll(NDResource... resources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * An engine specific generic invocation to native operation.
     *
     * <p>You should avoid using this function if possible. Since this function is engine specific,
     * using this API may cause a portability issue. Native operation may not be compatible between
     * each version.
     *
     * @param operation the native operation to perform
     * @param src the {@link NDList} of source {@link NDArray}
     * @param dest the {@link NDList} to save output to
     * @param params the parameters to be passed to the native operation
     * @throws IllegalArgumentException if operation is not supported by Engine
     * @throws EngineException if operation failed in native engine
     */
    void invoke(String operation, NDArray[] src, NDArray[] dest, PairList<String, ?> params);

    /**
     * An engine specific generic invocation to native operation.
     *
     * <p>You should avoid using this function if possible. Since this function is engine specific,
     * using this API may cause a portability issue. Native operation may not compatible between
     * each version.
     *
     * @param operation the native operation to perform
     * @param src the {@link NDList} of source {@link NDArray}
     * @param params the parameters to be passed to the native operation
     * @return the output array of {@link NDArray}
     * @throws IllegalArgumentException if operation is not supported by Engine
     * @throws EngineException if operation failed in native engine
     */
    NDList invoke(String operation, NDList src, PairList<String, ?> params);

    /**
     * Returns the {@link Engine} associated with this manager.
     *
     * @return the {@link Engine} associated with this manager
     */
    Engine getEngine();

    /**
     * {@inheritDoc}
     */
    @Override
    void close();

    /**
     * A {@link SystemNDManager} is a marker class for a base NDManager.
     *
     * <p>Unlike a typical {@link NDManager}, they can not be closed and don't track memory.
     */
    interface SystemNDManager {
    }
}
