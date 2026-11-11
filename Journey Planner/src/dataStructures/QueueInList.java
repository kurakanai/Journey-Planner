package dataStructures;

import dataStructures.exceptions.EmptyQueueException;

public class QueueInList<E> implements Queue<E> {

    // Memory of the queue: a list.
    private final List<E> list;

    public QueueInList( ){
        list = new SinglyLinkedList<>();
    }

    /**
     * Returns true iff the queue contains no elements.
     */
    public boolean isEmpty() {
        return list.isEmpty();
    }

    /**
     * Returns the number of elements in the queue.
     */
    public int size() {
        return list.size();
    }

    /**
     * Inserts the specified element at the rear of the queue.
     * The rear is the last position of the list: O(1), the list has a tail.
     */
    public void enqueue(E element) {
        list.addLast(element);
    }

    /**
     * Returns the element at the front of the queue.
     * @throws EmptyQueueException if the queue is empty
     */
    public E peek() throws EmptyQueueException {
        if (isEmpty())
            throw new EmptyQueueException();
        return list.getFirst();
    }

    /**
     * Removes and returns the element at the front of the queue.
     * The front is the first position of the list: O(1).
     * @throws EmptyQueueException if the queue is empty
     */
    public E dequeue() throws EmptyQueueException {
        if (isEmpty())
            throw new EmptyQueueException();
        return list.removeFirst();
    }
}
