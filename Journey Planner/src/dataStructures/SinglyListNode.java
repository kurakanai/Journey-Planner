package dataStructures;
import java.io.Serial;

/**
 * Singly List Node Implementation
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 * @complexity Space O(1)
 */
class SinglyListNode<E> implements LinkedNode<E> {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Element stored in the node.
     */
    @SuppressWarnings("serial")
    private E element;

    /**
     * (Pointer to) the next node.
     */
    private LinkedNode<E> next;

    /**
     *
     * @param theElement - The element to be contained in the node
     * @param theNext - the next node
     */
    public SinglyListNode( E theElement, SinglyListNode<E> theNext ) {
        element = theElement;
        next = theNext;
    }

    /**
     *
     * @param theElement to be contained in the node
     * @complexity Time: O(1)
     */
    public SinglyListNode( E theElement ) {
        this(theElement, null);
    }

    /**
     *
     * @return the element contained in the node
     * @complexity Time: O(1)
     */
    public E getElement( ) {
        return element;
    }

    /**
     *
     * @return the next node
     * @complexity Time: O(1)
     */
    public LinkedNode<E> getNext( ) {
        return next;
    }

    /**
     *
     * @param newElement - New element to replace the current element
     * @complexity Time: O(1)
     */
    public void setElement( E newElement ) {
        element = newElement;
    }

    /**
     *
     * @param newNext - node to replace the next node
     * @complexity Time: O(1)
     */
    public void setNext( LinkedNode<E> newNext ) {
        next = newNext;
    }
}
