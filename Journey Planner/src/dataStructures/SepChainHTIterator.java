package dataStructures;

import dataStructures.exceptions.NoSuchElementException;

/**
 * SepChain Hash Table Iterator
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 * @complexity Space: O(1)
 */

class SepChainHTIterator<K,V> implements Iterator<Map.Entry<K,V>> {

    // The table of sets (collision lists)
    private final Set<Map.Entry<K,V>>[] table;

    // Index of the next set to be visited
    private int nextPos;

    // Iterator of the set currently being traversed
    private Iterator<Map.Entry<K,V>> currentIt;

    public SepChainHTIterator(Set<Map.Entry<K,V>>[] table) {
        this.table = table;
        rewind();
    }

    // Moves forward until currentIt has a next element, or the table ends.

    /**
     * @complexity Time: O(n)
     */
    private void advance() {
        while ((currentIt == null || !currentIt.hasNext()) && nextPos < table.length) {
            currentIt = table[nextPos].iterator();
            nextPos++;
        }
    }

    /**
     * Returns true if next would return an element
     * rather than throwing an exception.
     * @complexity Time: O(1)
     */
    public boolean hasNext() {
        return currentIt != null && currentIt.hasNext();
    }

    /**
     * Returns the next element in the iteration.
     * @throws NoSuchElementException - if call is made without verifying pre-condition
     * @complexity Time: O(1)
     */
    public Map.Entry<K,V> next() throws NoSuchElementException {
        if (!hasNext())
            throw new NoSuchElementException();
        Map.Entry<K,V> entry = currentIt.next();
        advance();
        return entry;
    }

    /**
     * Restarts the iteration.
     * After rewind, if the iteration is not empty, next will return the first element.
     * @complexity Time: O(1)
     */
    public void rewind() {
        nextPos = 0;
        currentIt = null;
        advance();
    }
}

