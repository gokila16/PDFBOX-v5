package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class COSNumber_get_Test {

    @Test
    public void testGetSingleDigit() throws IOException {
        // Test for a single digit string
        String singleDigit = "5";
        COSNumber result = COSNumber.get(singleDigit);
        assertEquals(COSInteger.get(5), result, "Expected COSInteger for single digit '5'");
    }

    @Test
    public void testGetNegativeSingleDigit() throws IOException {
        // Test for a negative single digit string
        String negativeSingleDigit = "-5";
        COSNumber result = COSNumber.get(negativeSingleDigit);
        assertEquals(COSInteger.get(-5), result, "Expected COSInteger for negative single digit '-5'");
    }

    @Test
    public void testGetFloatNumber() throws IOException {
        // Test for a valid float number string
        String floatNumber = "3.14";
        COSNumber result = COSNumber.get(floatNumber);
        assertEquals(new COSFloat(floatNumber), result, "Expected COSFloat for float number '3.14'");
    }

    @Test
    public void testGetValidLongNumber() throws IOException {
        // Test for a valid long number string
        String longNumber = "123456789";
        COSNumber result = COSNumber.get(longNumber);
        assertEquals(COSInteger.get(123456789), result, "Expected COSInteger for long number '123456789'");
    }

    @Test
    public void testGetInvalidNumber() {
        // Test for an invalid number string
        String invalidNumber = "abc";
        IOException exception = assertThrows(IOException.class, () -> {
            COSNumber.get(invalidNumber);
        });
        assertEquals("Not a number: " + invalidNumber, exception.getMessage());
    }

    @Test
    public void testGetOutOfRangeNumber() {
        // Test for a number that is out of range
        String outOfRangeNumber = "1e1000"; // Example of a large number in scientific notation
        IOException exception = assertThrows(IOException.class, () -> {
            COSNumber.get(outOfRangeNumber);
        });
        assertEquals("Not a number: " + outOfRangeNumber, exception.getMessage());
    }
}