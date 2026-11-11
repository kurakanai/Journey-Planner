package dataStructures;

import dataStructures.exceptions.EmptyQueueException;
import dataStructures.exceptions.FullQueueException;

public class QueueInCircularArray<E> implements Queue<E>{

    // Default capacity of the queue.
    static final int DEFAULT_CAPACITY = 1000;

    // Memory of the queue: a circular array.
    private E[] array;

    // Index of the element at the front of the queue.
    private int front;

    // Number of elements in the queue.
    private int currentSize;

    @SuppressWarnings("unchecked")
    public QueueInCircularArray( int capacity ) {
        // Compiler gives a warning.
        array = (E[]) new Object[capacity];
        front = 0;
        currentSize = 0;
    }

    public QueueInCircularArray( ) {
        this(DEFAULT_CAPACITY);
    }

    /**
     * Returns true iff the queue contains no elements.
     */
    public boolean isEmpty() {
        return currentSize == 0;
    }

    /**
     * Returns the number of elements in the queue.
     */
    public int size() {
        return currentSize;
    }

    /**
     * Inserts the specified element at the rear of the queue: O(1).
     * @throws FullQueueException if the queue is full
     */
    public void enqueue(E element) throws FullQueueException {
        if (currentSize == array.length)
            throw new FullQueueException();
        int rear = (front + currentSize) % array.length;
        array[rear] = element;
        currentSize++;
    }

    /**
     * Returns the element at the front of the queue.
     * @throws EmptyQueueException if the queue is empty
     */
    public E peek() throws EmptyQueueException {
        if (isEmpty())
            throw new EmptyQueueException();
        return array[front];
    }

    /**
     * Removes and returns the element at the front of the queue: O(1).
     * @throws EmptyQueueException if the queue is empty
     */
    public E dequeue() throws EmptyQueueException {
        if (isEmpty())
            throw new EmptyQueueException();
        E element = array[front];
        array[front] = null;               // helps the garbage collector
        front = (front + 1) % array.length;
        currentSize--;
        return element;
    }
}
