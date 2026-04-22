package org.apache.pdfbox.pdfparser.PDFXrefStreamParser;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdfparser.ObjectNumbers; // Added import for ObjectNumbers

public class ObjectNumbers_next_Test {

    @Test
    public void nextReturnsNumbersWithinSingleRange() throws Exception {
        long[] start = {10L};
        long[] end = {13L};
        ObjectNumbers objectNumbers = new ObjectNumbers(start, end);

        Long result1 = objectNumbers.next();
        Long result2 = objectNumbers.next();
        Long result3 = objectNumbers.next();

        Assertions.assertEquals(10L, result1);
        Assertions.assertEquals(11L, result2);
        Assertions.assertEquals(12L, result3);
    }

    @Test
    public void nextTransitionsToNextRange() throws Exception {
        long[] start = {10L, 20L};
        long[] end = {12L, 23L};
        ObjectNumbers objectNumbers = new ObjectNumbers(start, end);

        Long result1 = objectNumbers.next();
        Long result2 = objectNumbers.next();
        Long result3 = objectNumbers.next();
        Long result4 = objectNumbers.next();
        Long result5 = objectNumbers.next();

        Assertions.assertEquals(10L, result1);
        Assertions.assertEquals(11L, result2);
        Assertions.assertEquals(20L, result3);
        Assertions.assertEquals(21L, result4);
        Assertions.assertEquals(22L, result5);
    }

    @Test
    public void nextThrowsNoSuchElementExceptionWhenAllRangesExhausted() throws Exception {
        long[] start = {10L, 20L};
        long[] end = {11L, 21L};
        ObjectNumbers objectNumbers = new ObjectNumbers(start, end);

        Long result1 = objectNumbers.next();
        Long result2 = objectNumbers.next();

        Assertions.assertEquals(10L, result1);
        Assertions.assertEquals(20L, result2);
        Assertions.assertThrows(NoSuchElementException.class, () -> objectNumbers.next());
    }

    @Test
    public void nextThrowsNoSuchElementExceptionWithInitialEmptyRange() throws Exception {
        long[] start = {10L};
        long[] end = {10L}; // Empty range: 10 to 10 (exclusive of 10)
        ObjectNumbers objectNumbers = new ObjectNumbers(start, end);

        Assertions.assertThrows(NoSuchElementException.class, () -> objectNumbers.next());
    }

    @Test
    public void nextThrowsNoSuchElementExceptionWithMultipleRangesIncludingEmptyOnes() throws Exception {
        long[] start = {10L, 15L, 20L};
        long[] end = {11L, 15L, 21L}; // Range 10-11, Range 15-15 (empty), Range 20-21
        ObjectNumbers objectNumbers = new ObjectNumbers(start, end);

        Long result1 = objectNumbers.next();
        Long result2 = objectNumbers.next();

        Assertions.assertEquals(10L, result1);
        Assertions.assertEquals(20L, result2);
        Assertions.assertThrows(NoSuchElementException.class, () -> objectNumbers.next());
    }
}