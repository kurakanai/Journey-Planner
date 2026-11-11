package dataStructures;

import dataStructures.exceptions.EmptyQueueException;
import dataStructures.exceptions.FullQueueException;

class QueueInArray<E> implements Queue<E> {
    // Default capacity of the queue.
    static final int DEFAULTCAPACITY = 1000;
    private final List<E> elements;
    private final int capacity;

    public QueueInArray( ){
        elements = new ArrayClass<>(DEFAULTCAPACITY);
        capacity=DEFAULTCAPACITY;
    }

    public QueueInArray(int capacity){
        elements = new ArrayClass<>(capacity);
        this.capacity=capacity;
    }

    /**
     * Returns true iff the queue contains no elements.
     */
    public boolean isEmpty() {
        return elements.isEmpty();
    }

    /**
     * Returns the number of elements in the queue.
     */
    public int size() {
        return elements.size();
    }

    /**
     * Inserts the specified element at the rear of the queue (last position): O(1).
     * ArrayClass grows by itself, so the capacity is checked here.
     * @throws FullQueueException if the queue is full
     */
    public void enqueue(E element) throws FullQueueException {
        if (elements.size() == capacity)
            throw new FullQueueException();
        elements.addLast(element);
    }

    /**
     * Returns the element at the front of the queue (first position).
     * @throws EmptyQueueException if the queue is empty
     */
    public E peek() throws EmptyQueueException {
        if (isEmpty())
            throw new EmptyQueueException();
        return elements.getFirst();
    }

    /**
     * Removes and returns the element at the front of the queue.
     * O(n): the remaining elements are shifted to the left.
     * @throws EmptyQueueException if the queue is empty
     */
    public E dequeue() throws EmptyQueueException {
        if (isEmpty())
            throw new EmptyQueueException();
        return elements.removeFirst();
    }
}
