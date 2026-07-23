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
package ai.djl.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/**
 * The {@code PairList} class provides an efficient way to access a list of key-value pairs.
 *
 * @param <K> the key type
 * @param <V> the value type
 */
public class PairList<K, V> implements Iterable<Pair<K, V>> {

    private List<K> keys;

    private List<V> values;

    /**
     * Constructs an empty {@code PairList}.
     */
    public PairList() {
        keys = new ArrayList<>();
        values = new ArrayList<>();
    }

    /**
     * Constructs an empty {@code PairList} with the specified initial capacity.
     *
     * @param initialCapacity the initial capacity of the list
     * @throws IllegalArgumentException if the specified initial capacity is negative
     */
    public PairList(int initialCapacity) {
        keys = new ArrayList<>(initialCapacity);
        values = new ArrayList<>(initialCapacity);
    }

    /**
     * Constructs a {@code PairList} containing the elements of the specified keys and values.
     *
     * @param keys the key list containing elements to be placed into this PairList
     * @param values the value list containing elements to be placed into this PairList
     * @throws IllegalArgumentException if the keys and values size are different
     */
    public PairList(List<K> keys, List<V> values) {
        if (keys.size() != values.size()) {
            throw new IllegalArgumentException("key value size mismatch.");
        }
        this.keys = keys;
        this.values = values;
    }

    /**
     * Constructs a {@code PairList} containing the elements of the specified list of Pairs.
     *
     * @param list the list containing elements to be placed into this PairList
     */
    public PairList(List<? extends Pair<K, V>> list) {
        this(list.size());
        for (Pair<K, V> pair : list) {
            keys.add(pair.getKey());
            values.add(pair.getValue());
        }
    }

    /**
     * Constructs a {@code PairList} containing the elements of the specified map.
     *
     * @param map the map contains keys and values
     */
    public PairList(Map<K, V> map) {
        keys = new ArrayList<>(map.size());
        values = new ArrayList<>(map.size());
        for (Map.Entry<K, V> entry : map.entrySet()) {
            keys.add(entry.getKey());
            values.add(entry.getValue());
        }
    }

    public void add(int index, K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(Pair<K, V> pair) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addAll(PairList<K, V> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Pair<K, V> get(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public V get(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int indexOf(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public K keyAt(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public V valueAt(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<K> keys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<V> values() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public K[] keyArray(K[] target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public V[] valueArray(V[] target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public V remove(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public V remove(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PairList<K, V> subList(int fromIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PairList<K, V> subList(int fromIndex, int toIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Stream<Pair<K, V>> stream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PairList<K, V> unique() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<Pair<K, V>> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<K, V> toMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<K, V> toMap(boolean checkDuplicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal Iterator implementation.
     */
    private class Itr implements Iterator<Pair<K, V>> {

        private int cursor;

        private int size = size();

        Itr() {
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Pair<K, V> next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
