package org.apache.pdfbox.pdmodel.PDPageTree;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

public class PageIterator_next_Test {

    @Test
    void testEmptyList() throws Exception {
        PageIterator<String> iterator = new PageIterator<>(Collections.emptyList(), 5);
        assertFalse(iterator.hasNext());
        assertThrows(NoSuchElementException.class, iterator::next);
    }

    @Test
    void testSinglePageExactFit() throws Exception {
        List<Integer> items = Arrays.asList(1, 2, 3, 4, 5);
        PageIterator<Integer> iterator = new PageIterator<>(items, 5);

        assertTrue(iterator.hasNext());
        assertEquals(Arrays.asList(1, 2, 3, 4, 5), iterator.next());
        assertFalse(iterator.hasNext());
        assertThrows(NoSuchElementException.class, iterator::next);
    }

    @Test
    void testSinglePagePartialFit() throws Exception {
        List<String> items = Arrays.asList("A", "B", "C");
        PageIterator<String> iterator = new PageIterator<>(items, 5);

        assertTrue(iterator.hasNext());
        assertEquals(Arrays.asList("A", "B", "C"), iterator.next());
        assertFalse(iterator.hasNext());
        assertThrows(NoSuchElementException.class, iterator::next);
    }

    @Test
    void testMultiplePagesExactFit() throws Exception {
        List<Character> items = Arrays.asList('a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j');
        PageIterator<Character> iterator = new PageIterator<>(items, 5);

        assertTrue(iterator.hasNext());
        assertEquals(Arrays.asList('a', 'b', 'c', 'd', 'e'), iterator.next());

        assertTrue(iterator.hasNext());
        assertEquals(Arrays.asList('f', 'g', 'h', 'i', 'j'), iterator.next());

        assertFalse(iterator.hasNext());
        assertThrows(NoSuchElementException.class, iterator::next);
    }

    @Test
    void testMultiplePagesPartialLastPage() throws Exception {
        List<Double> items = Arrays.asList(1.1, 2.2, 3.3, 4.4, 5.5, 6.6, 7.7);
        PageIterator<Double> iterator = new PageIterator<>(items, 3);

        assertTrue(iterator.hasNext());
        assertEquals(Arrays.asList(1.1, 2.2, 3.3), iterator.next());

        assertTrue(iterator.hasNext());
        assertEquals(Arrays.asList(4.4, 5.5, 6.6), iterator.next());

        assertTrue(iterator.hasNext());
        assertEquals(Arrays.asList(7.7), iterator.next());

        assertFalse(iterator.hasNext());
        assertThrows(NoSuchElementException.class, iterator::next);
    }

    @Test
    void testPageSizeOne() throws Exception {
        List<String> items = Arrays.asList("X", "Y", "Z");
        PageIterator<String> iterator = new PageIterator<>(items, 1);

        assertTrue(iterator.hasNext());
        assertEquals(Collections.singletonList("X"), iterator.next());

        assertTrue(iterator.hasNext());
        assertEquals(Collections.singletonList("Y"), iterator.next());

        assertTrue(iterator.hasNext());
        assertEquals(Collections.singletonList("Z"), iterator.next());

        assertFalse(iterator.hasNext());
        assertThrows(NoSuchElementException.class, iterator::next);
    }

    @Test
    void testPageSizeLargerThanList() throws Exception {
        List<String> items = Arrays.asList("One", "Two");
        PageIterator<String> iterator = new PageIterator<>(items, 10);

        assertTrue(iterator.hasNext());
        assertEquals(Arrays.asList("One", "Two"), iterator.next());

        assertFalse(iterator.hasNext());
        assertThrows(NoSuchElementException.class, iterator::next);
    }
}