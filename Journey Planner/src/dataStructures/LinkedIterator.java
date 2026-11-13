package dataStructures;

import dataStructures.exceptions.NoSuchElementException;

/**
 * Implementation of an Iterator for Linked List
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 * @complexity Space: O(1)
 */
class LinkedIterator<E>  implements Iterator<E> {

    /**
     * First node of the list.
     */
    private final LinkedNode<E> first;

    /**
     * Node with the next element in the iteration.
     */
    LinkedNode<E> nextToReturn;

    /**
     * SinglyIterator constructor
     * @param first - Node with the first element of the iteration
     */
    public LinkedIterator(LinkedNode<E> first) {
        this.first=first;
        nextToReturn=first;
    }

    /**
     * Returns true iff the iteration has more elements
     * @complexity Time: O(1)
     */
    public boolean hasNext() {
        return nextToReturn != null;
    }

    /**
     * Returns the next element in the iteration.
     * @throws NoSuchElementException - if !hasNext()
     * @complexity Time: O(1)
     */
    public E next( ){
        if ( !this.hasNext() )
            throw new NoSuchElementException();
        E elem = nextToReturn.getElement();
        nextToReturn = nextToReturn.getNext();
        return elem;
    }

    /**
     * Restart the iterator
     * @complexity Time: O(1)
     */
    @Override
    public void rewind(){
        nextToReturn = first;
    }
}