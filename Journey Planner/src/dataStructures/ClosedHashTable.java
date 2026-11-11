package dataStructures;

import java.io.*;

/**
 * Closed Hash Table
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
public class ClosedHashTable<K,V> extends HashTable<K,V> {

    //Load factors
    static final float IDEAL_LOAD_FACTOR =0.5f;
    static final float MAX_LOAD_FACTOR =0.8f;
    static final int NOT_FOUND=-1;

    // removed cell
    static final Entry<?,?> REMOVED_CELL = new Entry<>(null,null);

    // The array of entries.
    private transient Entry<K,V>[] table;

    /**
     * Constructors
     */
    public ClosedHashTable( ){
        this(DEFAULT_CAPACITY);
    }

    public ClosedHashTable( int capacity ){
        super();
        table=createTable(capacity);
    }

    @SuppressWarnings("unchecked")
    private Entry<K,V>[] createTable(int capacity) {
        int arraySize = HashTable.nextPrime((int) (capacity / IDEAL_LOAD_FACTOR));
        maxSize = (int)(arraySize * MAX_LOAD_FACTOR);
        // Compiler gives a warning.
        Entry<K,V>[] aux = (Entry<K,V>[]) new Entry<?,?>[arraySize];
        for ( int i = 0; i < arraySize; i++ )
            aux[i] = null;
        return aux;
    }

    //Methods for handling collisions. Only one of them should be used!
    // Returns the hash value of the specified key.
    int hash( K key, int i ){
        return Math.abs( key.hashCode() + i) % table.length;
    }

    /**
     * Linear Proving
     * @param key to search
     * @return the index of the table, where is the entry with the specified key, or null
     */
    int searchLinearProving(K key) {
        for (int i = 0; i < table.length; i++) {
            int index = hash(key, i);
            Entry<K,V> entry = table[index];
            if (entry == null)
                return NOT_FOUND;
            if (entry != REMOVED_CELL && entry.key().equals(key))
                return index;
        }
        return NOT_FOUND;
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * returns its value; otherwise, returns null.
     *
     * @param key whose associated value is to be returned
     * @return value of entry in the dictionary whose key is the specified key,
     * or null if the dictionary does not have an entry with that key
     */
    @Override
    public V get(K key) {
        int index = searchLinearProving(key);
        if (index == NOT_FOUND)
            return null;
        return table[index].value();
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
     */
    @Override
    public V put(K key, V value) {
        int index = searchLinearProving(key);
        if (index != NOT_FOUND) {
            V oldValue = table[index].value();
            table[index] = new Entry<>(key, value);
            return oldValue;
        }

        if (isFull())
            rehash();

        for (int i = 0; i < table.length; i++) {
            int pos = hash(key, i);
            if (table[pos] == null || table[pos] == REMOVED_CELL) {
                table[pos] = new Entry<>(key, value);
                currentSize++;
                return null;
            }
        }
        return null;
    }

    private void rehash() {
        Entry<K, V>[] oldTable = table;

        table = createTable(oldTable.length);
        currentSize = 0;

        for (Entry<K, V> entry : oldTable) {
            if (entry != null && entry != REMOVED_CELL)
                put(entry.key(), entry.value());
        }
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * removes it from the dictionary and returns its value;
     * otherwise, returns null.
     *
     * @param key whose entry is to be removed from the map
     * @return previous value associated with the key,
     * or null if the dictionary does not an entry with that key
     */
    @Override
    @SuppressWarnings("unchecked")
    public V remove(K key) {
        int index = searchLinearProving(key);
        if (index == NOT_FOUND)
            return null;

        V oldValue = table[index].value();
        table[index] = (Entry<K,V>) REMOVED_CELL;
        currentSize--;
        return oldValue;
    }

    /**
     * Returns an iterator of the entries in the dictionary.
     *
     * @return iterator of the entries in the dictionary
     */
    @Override
    public Iterator<Entry<K, V>> iterator() {
        return new FilterIterator<>(
                new ArrayIterator<>(table,table.length),elem-> elem!=null && elem!= REMOVED_CELL);
    }

    void writeData(ObjectOutputStream oos)
            throws IOException {
        oos.writeInt(table.length);
    }

    @SuppressWarnings("unchecked")
    void readData(ObjectInputStream ios)
            throws IOException, ClassNotFoundException {
        int arraySize = ios.readInt();
        table = (Entry<K,V>[]) new Entry<?,?>[arraySize];
    }
}
