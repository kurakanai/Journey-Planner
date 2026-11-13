package dataStructures;

import java.io.*;

/**
 * SepChain Hash Table
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 * @complexity Space: O(n)
 */
public class SepChainHashTable<K,V> extends HashTable<K,V> {

    @Serial
    private static final long serialVersionUID = 1L;

    //Load factors
    static final float IDEAL_LOAD_FACTOR =0.75f;
    static final float MAX_LOAD_FACTOR =0.9f;
    private static final int NUMCOLLISION = 3;

    // The array of set.
    private transient Set<Entry<K,V>>[] table;

    public SepChainHashTable( ){
        this(DEFAULT_CAPACITY);
    }
    
    public SepChainHashTable( int capacity ){
       super();
       table = createTable(capacity);
    }

    /**
     * @complexity Time: O(n)
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private Set<Entry<K,V>>[] createTable(int capacity){
        Set<Entry<K,V>>[] aux;
        int arraySize = HashTable.nextPrime((int) (capacity / IDEAL_LOAD_FACTOR));
        maxSize = (int)(arraySize * MAX_LOAD_FACTOR);
        // Compiler gives a warning.
        aux = (Set<Entry<K,V>>[]) new Set[arraySize];
        for ( int i = 0; i < arraySize; i++ )
            aux[i] = new SetLinkedList<>();
        return aux;
    }

    /**
     * @complexity best O(n), worstO(n^2)
     */
    private void rehash() {
        Set<Entry<K,V>>[] oldTable = table;

        table = createTable((int) (oldTable.length * FACTOR * IDEAL_LOAD_FACTOR));
        currentSize = 0;

        for (Set<Entry<K,V>> set : oldTable) {
            Iterator<Entry<K,V>> it = set.iterator();
            while (it.hasNext()) {
                Entry<K,V> entry = it.next();
                put(entry.key(), entry.value());
            }
        }
    }

    // Returns the hash value of the specified key.

    /**
     * @complexity Time: O(1)
     */
    int hash( K key ){
        return Math.abs( key.hashCode() ) % table.length;
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * returns its value; otherwise, returns null.
     *
     * @param key whose associated value is to be returned
     * @return value of entry in the dictionary whose key is the specified key,
     * or null if the dictionary does not have an entry with that key
     * @complexity Time: best O(1), worst O(n)
     */
    @Override
    public V get(K key) {
        Entry<K,V> entry = table[hash(key)].get(new Entry<>(key, null));
        if (entry == null)
            return null;
        return entry.value();
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * replaces its value by the specified value and returns the old value;
     * otherwise, inserts the entry (key, value) and returns null.
     *
     * @param key   with which the specified value is to be associated
     * @param value to be associated with the specified key
     * @return previous value associated with the key,
     * or null if the dictionary does not have an entry with that key
     * @complexity Time: best O(1), worst O(n)
     */
    @Override
    public V put(K key, V value) {
        if (isFull())
            rehash();

        Entry<K,V> newEntry = new Entry<>(key, value);
        Set<Entry<K,V>> set = table[hash(key)];

        if (set.contains(newEntry)) {
            Entry<K,V> old = set.replace(newEntry);
            return old.value();
        }

        set.put(newEntry);
        currentSize++;
        return null;
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * removes it from the dictionary and returns its value;
     * otherwise, returns null.
     *
     * @param key whose entry is to be removed from the map
     * @return previous value associated with the key,
     * or null if the dictionary does not an entry with that key
     * @complexity Time: best O(1), worst O(n)
     */
    @Override
    public V remove(K key) {
        Entry<K,V> removed = table[hash(key)].remove(new Entry<>(key, null));
        if (removed == null)
            return null;
        currentSize--;
        return removed.value();
    }

    /**
     * Returns an iterator of the entries in the dictionary.
     *
     * @return iterator of the entries in the dictionary
     * @complexity Time: O(1)
     */
    @Override
    public Iterator<Entry<K, V>> iterator() {
        return new SepChainHTIterator<>(table);
    }

    /**
     * @complexity Time: O(n)
     */
    void writeData(ObjectOutputStream oos)
            throws IOException {
        oos.writeInt(table.length);
    }

    /**
     * @complexity Time: O(n)
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    void readData(ObjectInputStream ios)
            throws IOException, ClassNotFoundException {
        int arraySize = ios.readInt();
        table = (Set<Entry<K,V>>[]) new Set[arraySize];
        for (int i = 0; i < arraySize; i++)
            table[i] = new SetLinkedList<>();
    }
}