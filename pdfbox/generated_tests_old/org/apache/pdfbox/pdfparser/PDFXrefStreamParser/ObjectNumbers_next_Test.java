package org.apache.pdfbox.pdfparser.PDFXrefStreamParser;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class ObjectNumbers_next_Test {

    private ObjectNumbers objectNumbers;

    @BeforeEach
    void setUp() {
        // Assuming the constructor takes two arrays for start and end
        long[] start = {1, 5, 10};
        long[] end = {4, 9, 15};
        objectNumbers = new ObjectNumbers(start, end);
    }

    @Test
    void testNextReturnsCorrectValuesInRange() {
        // Test the typical usage scenario
        assertEquals(Long.valueOf(1), objectNumbers.next());
        assertEquals(Long.valueOf(2), objectNumbers.next());
        assertEquals(Long.valueOf(3), objectNumbers.next());
        assertEquals(Long.valueOf(4), objectNumbers.next());
        assertEquals(Long.valueOf(5), objectNumbers.next());
        assertEquals(Long.valueOf(6), objectNumbers.next());
        assertEquals(Long.valueOf(7), objectNumbers.next());
        assertEquals(Long.valueOf(8), objectNumbers.next());
        assertEquals(Long.valueOf(9), objectNumbers.next());
        assertEquals(Long.valueOf(10), objectNumbers.next());
        assertEquals(Long.valueOf(11), objectNumbers.next());
        assertEquals(Long.valueOf(12), objectNumbers.next());
        assertEquals(Long.valueOf(13), objectNumbers.next());
        assertEquals(Long.valueOf(14), objectNumbers.next());
        assertEquals(Long.valueOf(15), objectNumbers.next());
    }

    @Test
    void testNextThrowsNoSuchElementExceptionWhenExceedingRange() {
        // Exhaust the range and expect an exception
        for (int i = 0; i < 15; i++) {
            objectNumbers.next();
        }
        assertThrows(NoSuchElementException.class, () -> objectNumbers.next());
    }
}