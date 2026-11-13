package tests;

import dataStructures.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SepChainHashTableTest {

    private Map<String, Integer> map;

    @BeforeEach
    public void setup() {
        map = new SepChainHashTable<>();
    }

    @Test
    public void testInsertElements() {
        assertEquals(0, map.size());

        map.put("London", 1);
        map.put("Paris", 2);

        assertEquals(2, map.size());
        assertEquals(1, map.get("London"));
        assertEquals(2, map.get("Paris"));
    }

    @Test
    public void testUpdateExistingElementMaintainsSizeInvariant() {
        map.put("London", 1);
        assertEquals(1, map.size());

        map.put("London", 5);

        assertEquals(1, map.size());
        assertEquals(5, map.get("London"));
    }

    @Test
    public void testRemoveElement() {
        map.put("London", 1);
        map.put("Paris", 2);
        assertEquals(2, map.size());

        map.remove("London");

        assertEquals(1, map.size());
        assertEquals(null, map.get("London"));
        assertEquals(2, map.get("Paris"));
    }

    @Test
    public void testRemoveNonExistentElementMaintainsSizeInvariant() {
        map.put("London", 1);
        assertEquals(1, map.size());

        map.remove("Paris");

        assertEquals(1, map.size());
        assertEquals(1, map.get("London"));
    }

    @Test
    public void testInsertMultipleElementsForLoadFactorAndCollisions() {
        for (int i = 0; i < 1000; i++) {
            map.put("Key" + i, i);
        }

        assertEquals(1000, map.size());

        for (int i = 0; i < 1000; i++) {
            assertEquals(i, map.get("Key" + i));
        }
    }

    @Test
    public void testEmptyMapBehavior() {
        boolean isEmptyInitially = (map.size() == 0);
        assertTrue(isEmptyInitially);

        assertEquals(null, map.get("London"));

        map.put("London", 1);
        boolean isNotEmpty = (map.size() > 0);
        assertTrue(isNotEmpty);
    }
}