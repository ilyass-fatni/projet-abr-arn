package abr_projet;

/*
 * Tests JUnit adaptés au nouveau ABR
 */

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

class ABRTest {

    @Test
    void testSize() {
        ABR<Integer> arbre = new ABR<>();
        assertEquals(0, arbre.size());

        arbre.add(10);
        assertEquals(1, arbre.size());

        arbre.add(20);
        arbre.add(5);
        assertEquals(3, arbre.size());
    }

    @Test
    void testABRComparator() {
        Comparator<Integer> comparateur = Integer::compare;
        ABR<Integer> arbre = new ABR<>(comparateur);

        arbre.add(15);
        arbre.add(25);
        arbre.add(5);

        assertTrue(arbre.contains(15));
        assertTrue(arbre.contains(25));
        assertTrue(arbre.contains(5));
    }

    @Test
    void testABRCollection() {
        List<Integer> liste = Arrays.asList(10, 20, 5, 15);
        ABR<Integer> arbre = new ABR<>(liste);

        assertTrue(arbre.contains(10));
        assertTrue(arbre.contains(20));
        assertTrue(arbre.contains(5));
        assertTrue(arbre.contains(15));
    }

    @Test
    void testIterator() {
        ABR<Integer> arbre = new ABR<>();
        arbre.add(10);
        arbre.add(5);
        arbre.add(15);

        Iterator<Integer> it = arbre.iterator();
        assertTrue(it.hasNext());
        assertEquals(5, it.next());
        assertEquals(10, it.next());
        assertEquals(15, it.next());
        assertFalse(it.hasNext());
    }

    @Test
    void testAddAll() {
        ABR<Integer> arbre = new ABR<>();
        List<Integer> liste = Arrays.asList(10, 20, 5);

        arbre.addAll(liste);

        assertTrue(arbre.contains(10));
        assertTrue(arbre.contains(20));
        assertTrue(arbre.contains(5));
    }

    @Test
    void testContains() {
        ABR<Integer> arbre = new ABR<>();
        arbre.add(10);
        arbre.add(5);
        arbre.add(20);

        assertTrue(arbre.contains(10));
        assertFalse(arbre.contains(15));
    }

    @Test
    void testRemove() {
        ABR<Integer> arbre = new ABR<>();
        arbre.add(10);
        arbre.add(5);
        arbre.add(20);

        assertTrue(arbre.remove(10));
        assertFalse(arbre.contains(10));

        assertFalse(arbre.remove(15));
    }

    @Test
    void testAdd() {
        ABR<Integer> arbre = new ABR<>();
        arbre.add(10);
        arbre.add(20);
        arbre.add(5);

        assertTrue(arbre.contains(10));
        assertTrue(arbre.contains(20));
        assertTrue(arbre.contains(5));
    }

    @Test
    void testToString() {
        ABR<Integer> arbreVide = new ABR<>();
        assertEquals("", arbreVide.toString());

        ABR<Integer> arbre = new ABR<>();
        arbre.add(10);
        arbre.add(5);
        arbre.add(20);

        String repr = arbre.toString();

        assertTrue(repr.contains("10"));
        assertTrue(repr.contains("5"));
        assertTrue(repr.contains("20"));
    }
}
