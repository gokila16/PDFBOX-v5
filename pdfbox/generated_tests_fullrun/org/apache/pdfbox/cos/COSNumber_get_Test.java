package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSFloat;

public class COSNumber_get_Test {

    @Test
    public void get_singleDigitInteger() throws IOException {
        // Scenario: Verifies that a single digit string returns the correct COSInteger.
        // Covers branches: Branch 1, Branch 2, Branch 6a
        // Setup: none
        // Method calls: COSNumber.get(String)
        // Assertions: assertEquals(COSInteger, COSNumber)
        String number = "5";
        COSNumber cosNumber = COSNumber.get(number);
        assertEquals(COSInteger.get(5L), cosNumber);
    }

    @Test
    public void get_singleCharHyphen() throws IOException {
        // Scenario: Verifies that a single hyphen string returns COSInteger.ZERO.
        // Covers branches: Branch 1, Branch 2, Branch 3, Branch 3a
        // Setup: none
        // Method calls: COSNumber.get(String)
        // Assertions: assertSame(COSInteger, COSNumber)
        String number = "-";
        COSNumber cosNumber = COSNumber.get(number);
        assertSame(COSInteger.ZERO, cosNumber);
    }

    @Test
    public void get_singleCharDot() throws IOException {
        // Scenario: Verifies that a single dot string returns COSInteger.ZERO.
        // Covers branches: Branch 1, Branch 2, Branch 3, Branch 3a
        // Setup: none
        // Method calls: COSNumber.get(String)
        // Assertions: assertSame(COSInteger, COSNumber)
        String number = ".";
        COSNumber cosNumber = COSNumber.get(number);
        assertSame(COSInteger.ZERO, cosNumber);
    }

    @Test
    public void get_singleCharNonNumericThrowsIOException() throws Exception {
        // Scenario: Verifies that a single non-numeric, non-hyphen, non-dot character throws IOException.
        // Covers branches: Branch 1, Branch 2, Branch 3, Branch 4
        // Setup: none
        // Method calls: COSNumber.get(String)
        // Assertions: assertThrows(IOException.class, () -> COSNumber.get(String))
        String number = "a";
        assertThrows(IOException.class, () -> COSNumber.get(number));
    }

    @Test
    public void get_singleCharPlusThrowsIOException() throws Exception {
        // Scenario: Verifies that a single plus sign string throws IOException.
        // Covers branches: Branch 1, Branch 2, Branch 3, Branch 4
        // Setup: none
        // Method calls: COSNumber.get(String)
        // Assertions: assertThrows(IOException.class, () -> COSNumber.get(String))
        String number = "+";
        assertThrows(IOException.class, () -> COSNumber.get(number));
    }

    @Test
    public void get_floatNumber() throws IOException {
        // Scenario: Verifies that a valid float string returns a COSFloat object.
        // Covers branches: Branch 1, Branch 5, Branch 5a
        // Setup: none
        // Method calls: COSNumber.get(String)
        // Assertions: assertTrue(COSNumber instanceof COSFloat), assertEquals(COSFloat, COSNumber)
        String number = "123.45";
        COSNumber cosNumber = COSNumber.get(number);
        assertTrue(cosNumber instanceof COSFloat);
        COSFloat expectedFloat = new COSFloat(number);
        assertEquals(expectedFloat, cosNumber);
    }

    @Test
    public void get_integerNumber() throws IOException {
        // Scenario: Verifies that a valid integer string (longer than 1 char) returns the correct COSInteger.
        // Covers branches: Branch 1, Branch 5, Branch 6, Branch 6a
        // Setup: none
        // Method calls: COSNumber.get(String)
        // Assertions: assertEquals(COSInteger, COSNumber)
        String number = "123";
        COSNumber cosNumber = COSNumber.get(number);
        assertEquals(COSInteger.get(123L), cosNumber);
    }

    @Test
    public void get_negativeIntegerNumber() throws IOException {
        // Scenario: Verifies that a valid negative integer string returns the correct COSInteger.
        // Covers branches: Branch 1, Branch 5, Branch 6, Branch 6a
        // Setup: none
        // Method calls: COSNumber.get(String)
        // Assertions: assertEquals(COSInteger, COSNumber)
        String number = "-456";
        COSNumber cosNumber = COSNumber.get(number);
        assertEquals(COSInteger.get(-456L), cosNumber);
    }

    @Test
    public void get_positiveIntegerNumberWithSign() throws IOException {
        // Scenario: Verifies that a valid positive integer string (with '+') returns the correct COSInteger.
        // Covers branches: Branch 1, Branch 5, Branch 6, Branch 6a
        // Setup: none
        // Method calls: COSNumber.get(String)
        // Assertions: assertEquals(COSInteger, COSNumber)
        String number = "+789";
        COSNumber cosNumber = COSNumber.get(number);
        assertEquals(COSInteger.get(789L), cosNumber);
    }

    @Test
    public void get_malformedIntegerStringThrowsIOException() throws Exception {
        // Scenario: Verifies that a malformed integer string (e.g., "123a") throws IOException.
        // Covers branches: Branch 1, Branch 5, Branch 6, Branch 7, Branch 8, Branch 9, Branch 9a
        // Setup: none
        // Method calls: COSNumber.get(String)
        // Assertions: assertThrows(IOException.class, () -> COSNumber.get(String))
        String number = "123a";
        assertThrows(IOException.class, () -> COSNumber.get(number));
    }

    @Test
    public void get_malformedIntegerStringWithSignThrowsIOException() throws Exception {
        // Scenario: Verifies that a malformed integer string with a sign (e.g., "+123a") throws IOException.
        // Covers branches: Branch 1, Branch 5, Branch 6, Branch 7, Branch 8, Branch 9, Branch 9a
        // Setup: none
        // Method calls: COSNumber.get(String)
        // Assertions: assertThrows(IOException.class, () -> COSNumber.get(String))
        String number = "+123a";
        assertThrows(IOException.class, () -> COSNumber.get(number));
    }

    @Test
    public void get_outOfRangePositiveInteger() throws IOException {
        // Scenario: Verifies that an integer string too large for long returns COSInteger.OUT_OF_RANGE_MAX.
        // Covers branches: Branch 1, Branch 5, Branch 6, Branch 7, Branch 8, Branch 9, Branch 10, Branch 10b
        // Setup: String largeNumberString = String.valueOf(Long.MAX_VALUE) + "0";
        // Method calls: COSNumber.get(String)
        // Assertions: assertSame(COSInteger, COSNumber)
        String largeNumberString = String.valueOf(Long.MAX_VALUE) + "0";
        COSNumber cosNumber = COSNumber.get(largeNumberString);
        assertSame(COSInteger.OUT_OF_RANGE_MAX, cosNumber);
    }

    @Test
    public void get_outOfRangeNegativeInteger() throws IOException {
        // Scenario: Verifies that an integer string too small for long returns COSInteger.OUT_OF_RANGE_MIN.
        // Covers branches: Branch 1, Branch 5, Branch 6, Branch 7, Branch 8, Branch 9, Branch 10, Branch 10a
        // Setup: String smallNumberString = String.valueOf(Long.MIN_VALUE) + "0";
        // Method calls: COSNumber.get(String)
        // Assertions: assertSame(COSInteger, COSNumber)
        String smallNumberString = String.valueOf(Long.MIN_VALUE) + "0";
        COSNumber cosNumber = COSNumber.get(smallNumberString);
        assertSame(COSInteger.OUT_OF_RANGE_MIN, cosNumber);
    }

    @Test
    public void get_emptyStringReturnsOutOfRangeMax() throws IOException {
        // Scenario: Verifies that an empty string returns COSInteger.OUT_OF_RANGE_MAX.
        // Covers branches: Branch 1, Branch 5, Branch 6, Branch 7, Branch 8, Branch 9, Branch 10, Branch 10b
        // Setup: none
        // Method calls: COSNumber.get(String)
        // Assertions: assertSame(COSInteger, COSNumber)
        String number = "";
        COSNumber cosNumber = COSNumber.get(number);
        assertSame(COSInteger.OUT_OF_RANGE_MAX, cosNumber);
    }
}