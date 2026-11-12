package dataStructures;

import java.io.Serial;

/**
 * @complexity Space O(n)
 */
public class SetLinkedList<E> extends LinkedList<E> implements Set<E> {

    @Serial
    private static final long serialVersionUID = 1L;

    public SetLinkedList(){
        super();
    }

    @Override
    void addElem(E element) {
        addLastNode(new SinglyListNode<>(element));
    }

    /**
     * If there is an element in the set equals to a specified element,
     * returns the element; otherwise, returns null.
     *
     * @param element
     * @return an element in the set equals to a specified element,
     * or null otherwise
     */
    @Override
    public E get(E element) {
        pairNode<E> pair = nodeOf(element);
        if (pair == null)
            return null;
        return pair.node().getElement();
    }

    /**
     * If there is an element in the set equals to a specified element,
     * returns true; otherwise, returns false.
     *
     * @param element
     * @return
     */
    @Override
    public boolean contains(E element) {
        if (isEmpty())
            return false;
        return get(element)!=null;
    }

    /**
     * Inserts the element,
     * if there is not an element in the set equals to the specified element and return true.
     * otherwise returns false
     * @param element to be added
     * @return true if insert the element, otherwise false
     */
    public boolean put(E element){
        if (nodeOf(element) != null)
            return false;
        addFirstNode(new SinglyListNode<>(element));   // O(1): inserts at the head
        invariant();
        return true;
    }

    /**
     * If there is an element in the set equals to the specified element
     * replace the element and return old element.
     * otherwise returns null
     *
     * @param element to be added
     * @return old element, otherwise null
     */
    @Override
    public E replace(E element) {
        pairNode<E> pair = nodeOf(element);
        if (pair == null)
            return null;
        E old = pair.node().getElement();
        pair.node().setElement(element);
        return old;
    }

    /**
     * If there is an element in the set equals to the specified element,
     * removes it from the set and returns the element;
     * otherwise, returns null.
     *
     * @param element to be removed
     * @return element removed,
     * or null if the set does not an element equals
     */
    @Override
    public E remove(E element) {
        pairNode<E> pair = nodeOf(element);
        if (pair == null)
            return null;

        if (pair.prev() == null)
            return removeFirstNode();

        E removed = pair.node().getElement();
        if (pair.node() == tail)
            removeLastNode(pair);
        else
            removeMiddleNode(pair);
        return removed;
    }

    
    private void invariant(){
        assert allDif();
    }

    private boolean allDif() {
        for (LinkedNode<E> a = head; a != null; a = a.getNext())
            for (LinkedNode<E> b = a.getNext(); b != null; b = b.getNext())
                if (a.getElement().equals(b.getElement()))
                    return false;
        return true;
    }
}
