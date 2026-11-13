package tests;

import dataStructures.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SetLinkedListTest {

    private SetLinkedList<String> set;

    @BeforeEach
    public void setup() {
        set = new SetLinkedList<>();
    }

    @Test
    public void testEmptySet() {
        assertTrue(set.isEmpty());
        assertEquals(0, set.size());
        assertFalse(set.contains("Apple"));
        assertEquals(null, set.get("Apple"));
    }

    @Test
    public void testPutElementsSuccess() {
        boolean addedFirst = set.put("Apple");
        assertTrue(addedFirst);
        assertEquals(1, set.size());
        assertFalse(set.isEmpty());

        boolean addedSecond = set.put("Banana");
        assertTrue(addedSecond);
        assertEquals(2, set.size());
    }

    @Test
    public void testPutDuplicateElementReturnsFalse() {
        set.put("Apple");
        assertEquals(1, set.size());

        boolean addedDuplicate = set.put("Apple");
        assertFalse(addedDuplicate);
        assertEquals(1, set.size());
    }

    @Test
    public void testGetAndContains() {
        set.put("Apple");
        set.put("Banana");

        assertTrue(set.contains("Apple"));
        assertEquals("Apple", set.get("Apple"));

        assertFalse(set.contains("Orange"));
        assertEquals(null, set.get("Orange"));
    }

    @Test
    public void testReplaceElement() {
        set.put("Apple");

        String oldElement = set.replace("Apple");
        assertEquals("Apple", oldElement);
        assertEquals(1, set.size());

        String nonExistentReplace = set.replace("Orange");
        assertEquals(null, nonExistentReplace);
    }

    @Test
    public void testRemoveFirstNode() {
        set.put("Apple");
        set.put("Banana");
        set.put("Orange");

        String removed = set.remove("Orange");

        assertEquals("Orange", removed);
        assertEquals(2, set.size());
        assertFalse(set.contains("Orange"));
    }

    @Test
    public void testRemoveMiddleNode() {
        set.put("Apple");
        set.put("Banana");
        set.put("Orange");

        String removed = set.remove("Banana");

        assertEquals("Banana", removed);
        assertEquals(2, set.size());
        assertFalse(set.contains("Banana"));
        assertTrue(set.contains("Orange"));
        assertTrue(set.contains("Apple"));
    }

    @Test
    public void testRemoveLastNode() {
        set.put("Apple");
        set.put("Banana");
        set.put("Orange");

        String removed = set.remove("Apple");

        assertEquals("Apple", removed);
        assertEquals(2, set.size());
        assertFalse(set.contains("Apple"));
        assertTrue(set.contains("Orange"));
        assertTrue(set.contains("Banana"));
    }

    @Test
    public void testRemoveNonExistentElement() {
        set.put("Apple");

        String removed = set.remove("Banana");

        assertEquals(null ,removed);
        assertEquals(1, set.size());
    }
}