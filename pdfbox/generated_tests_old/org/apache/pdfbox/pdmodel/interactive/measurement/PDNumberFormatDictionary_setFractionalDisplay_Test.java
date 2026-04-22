package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PDNumberFormatDictionary_setFractionalDisplay_Test {

    private PDNumberFormatDictionary pdNumberFormatDictionary;

    @BeforeEach
    void setUp() {
        pdNumberFormatDictionary = new PDNumberFormatDictionary();
    }

    @Test
    void testSetFractionalDisplayWithValidValueDecimal() {
        String expectedValue = "D";
        pdNumberFormatDictionary.setFractionalDisplay(expectedValue);
        assertEquals(expectedValue, pdNumberFormatDictionary.getCOSObject().getString("F"));
    }

    @Test
    void testSetFractionalDisplayWithValidValueFraction() {
        String expectedValue = "F";
        pdNumberFormatDictionary.setFractionalDisplay(expectedValue);
        assertEquals(expectedValue, pdNumberFormatDictionary.getCOSObject().getString("F"));
    }

    @Test
    void testSetFractionalDisplayWithValidValueRound() {
        String expectedValue = "R";
        pdNumberFormatDictionary.setFractionalDisplay(expectedValue);
        assertEquals(expectedValue, pdNumberFormatDictionary.getCOSObject().getString("F"));
    }

    @Test
    void testSetFractionalDisplayWithValidValueTruncate() {
        String expectedValue = "T";
        pdNumberFormatDictionary.setFractionalDisplay(expectedValue);
        assertEquals(expectedValue, pdNumberFormatDictionary.getCOSObject().getString("F"));
    }

    @Test
    void testSetFractionalDisplayWithNullValue() {
        pdNumberFormatDictionary.setFractionalDisplay(null);
        assertEquals(null, pdNumberFormatDictionary.getCOSObject().getString("F"));
    }

    @Test
    void testSetFractionalDisplayWithInvalidValue() {
        String invalidValue = "X";
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            pdNumberFormatDictionary.setFractionalDisplay(invalidValue);
        });
        assertEquals("Value must be \"D\", \"F\", \"R\", or \"T\", (or null).", exception.getMessage());
    }
}