package ExampleCode;

import java.util.ArrayList;
import java.util.Random;

//AbstractHaspMap Reimplemented with max load added
  public abstract class AbstractHashMap<K, V> extends AbstractMap<K, V> {
        protected int n = 0;                 // number of entries in the dictionary
        protected int capacity;              // length of the table
        private int prime;                   // prime factor
        private long scale, shift;           // the shift and scaling factors

        protected double maxLoadFactor;

        //Constructor
        public AbstractHashMap(int cap, int p, double loadFactor) {
            prime = p;
            capacity = cap;
            maxLoadFactor = loadFactor;
            Random rand = new Random();
            scale = rand.nextInt(prime - 1) + 1;
            shift = rand.nextInt(prime);
            createTable();
        }

        public AbstractHashMap(int cap, double loadFactor) {
            this(cap, 109345121, loadFactor);
        }

        public AbstractHashMap(double loadFactor) {
            this(17, 109345121, loadFactor);
        }

        // public methods


        @Override
        public int size() {
            return n;
        }

        @Override
        public V get(K key) {
            return bucketGet(hashValue(key), key);
        }

        @Override
        public V remove(K key) {
            return bucketRemove(hashValue(key), key);
        }

        @Override
        public V put(K key, V value) {
            V answer = bucketPut(hashValue(key), key, value);
            if ((double)n/capacity > maxLoadFactor)
                resize(2 * capacity - 1);
            return answer;
        }

        // private utilities
        private int hashValue(K key) {
            return (int) ((Math.abs(key.hashCode() * scale + shift) % prime) % capacity);
        }


        private void resize(int newCap) {
            ArrayList<Entry<K, V>> buffer = new ArrayList<>(n);
            for (Entry<K, V> e : entrySet())
                buffer.add(e);

            capacity = newCap;
            createTable();                     // based on updated capacity
            n = 0;                             // will be recomputed while reinserting entries
            for (Entry<K, V> e : buffer)
                put(e.getKey(), e.getValue());
        }

        // protected abstract methods to be implemented by subclasses

        protected abstract void createTable();
        protected abstract V bucketGet(int h, K k);
        protected abstract V bucketPut(int h, K k, V v);
        protected abstract V bucketRemove(int h, K k);
    }
