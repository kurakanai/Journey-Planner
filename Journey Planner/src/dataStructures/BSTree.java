package dataStructures;

import dataStructures.exceptions.EmptyMapException;
import dataStructures.Map.Entry;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Binary Search Tree Sorted Map
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
public class BSTree<K extends Comparable<K>,V> extends BTree<Entry<K,V>> implements SortedMap<K,V>{

    /**
     * Comparator
     */
    private Comparator<K> comparator;

    /**
     * Default comparator
     * @param <K>
     */
    static class DefaultComparator<K extends Comparable<K>> implements Comparator<K> {
        public int compare(K a, K b)  {
            return a.compareTo(b);
        }
    }

    /**
     * Constructors
     */
    public BSTree(){
        super();
        comparator= new DefaultComparator<>();
    }

    public BSTree(Comparator<K> compare){
        super();
        comparator = compare;
    }

    /**
     * Returns the entry with the smallest key in the map.
     *
     * @return
     * @throws EmptyMapException
     */
    public Entry<K, V> minEntry() {
        if (isEmpty())
            throw new EmptyMapException();
        return furtherLeftElement().getElement();
    }

    /**
     * Returns the entry with the largest key in the map.
     *
     * @return
     * @throws EmptyMapException
     */
    public Entry<K, V> maxEntry() {
        if (isEmpty())
            throw new EmptyMapException();
        return furtherRightElement().getElement();
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * returns its value; otherwise, returns null.
     *
     * @param key whose associated value is to be returned
     * @return value of entry in the dictionary whose key is the specified key,
     * or null if the dictionary does not have an entry with that key
     */
    public V get(K key) {
        tri<K, V> t = getParentNode(key);
        if (t.node() == null)
            return null;
        return t.node().getElement().value();
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * replaces its value by the specified value and returns the old value;
     * otherwise, inserts the entry (key, value) and returns null.
     *
     * @param key   with which the specified value is to be associated
     * @param value to be associated with the specified key
     * @return previous value associated with key,
     * or null if the dictionary does not have an entry with that key
     */
    public V put(K key, V value) {
        tri<K, V> t = getParentNode(key);

        if (t.node() != null) {
            V old = t.node().getElement().value();
            t.node().setElement(new Entry<>(key, value));
            return old;
        }

        BTNode<Entry<K, V>> newNode = new BTNode<>(new Entry<>(key, value), t.parent());
        if (t.parent() == null)
            root = newNode;
        else if (t.cmp() > 0)
            t.parent().setLeftChild(newNode);
        else
            t.parent().setRightChild(newNode);
        currentSize++;
        return null;
    }

    /**
     * If there is an entry in the map whose key is the specified key,
     * removes it from the map and returns its value;
     * otherwise, returns null.
     *
     * @param key whose entry is to be removed from the map
     * @return previous value associated with key,
     * or null if the dictionary does not an entry with that key
     */
    public V remove(K key) {
        tri<K, V> t = getParentNode(key);
        BTNode<Entry<K, V>> node = t.node();
        if (node == null)
            return null;

        V old = node.getElement().value();
        BTNode<Entry<K, V>> parent = t.parent();
        BTNode<Entry<K, V>> left = (BTNode<Entry<K, V>>) node.getLeftChild();
        BTNode<Entry<K, V>> right = (BTNode<Entry<K, V>>) node.getRightChild();

        if (left != null && right != null) {
            BTNode<Entry<K, V>> successor = right.furtherLeftElement();
            node.setElement(successor.getElement());
            node = successor;
            parent = (BTNode<Entry<K, V>>) successor.getParent();
            left = null;
            right = (BTNode<Entry<K, V>>) successor.getRightChild();
        }

        BTNode<Entry<K, V>> child = left;
        if (child == null)
            child = right;

        if (child != null)
            child.setParent(parent);
        if (parent == null)
            root = child;
        else if (parent.getLeftChild() == node)
            parent.setLeftChild(child);
        else
            parent.setRightChild(child);

        currentSize--;
        return old;
    }

    record tri<K, V>(
            // father node
            BTNode<Entry<K, V>> parent,
            // null or update node
            BTNode<Entry<K, V>> node,
            // result of compare keys on father node and new element
            int cmp
    ) {}

    tri<K, V> getParentNode(K key) {
        BTNode<Entry<K, V>> parent = null;
        BTNode<Entry<K, V>> current = (BTNode<Entry<K, V>>) root;
        int cmp = 0;
        while (current != null) {
            cmp = comparator.compare(current.getElement().key(), key);
            if (cmp == 0)
                return new tri<>(parent, current, 0);
            parent = current;
            if (cmp > 0)
                current = (BTNode<Entry<K, V>>) current.getLeftChild();
            else
                current = (BTNode<Entry<K, V>>) current.getRightChild();
        }
        return new tri<>(parent, null, cmp);
    }

    /**
     * Returns an iterator of the entries in the dictionary.
     *
     * @return iterator of the entries in the dictionary
     */
    public Iterator<Entry<K, V>> iterator() {
        return new InOrderIterator<>((BTNode<Entry<K,V>>) root);
    }

    //Manual Serialization
    Iterator<Entry<K, V>> iteratorLevel() {
        return new BreadthIterator<>((BTNode<Entry<K,V>>)root);
    }

    void addElem(Entry<K, V> element) {
        put(element.key(),element.value());
    }

    void writeData(ObjectOutputStream oos) throws IOException {
        oos.writeObject(comparator);
    }

    @SuppressWarnings("unchecked")
    void readData(ObjectInputStream ois)
            throws IOException, ClassNotFoundException {
        comparator = (Comparator<K>) ois.readObject();
    }
}