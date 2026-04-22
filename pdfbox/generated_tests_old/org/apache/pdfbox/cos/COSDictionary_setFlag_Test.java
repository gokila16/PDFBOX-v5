package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class COSDictionary_setFlag_Test {

    private COSDictionary cosDictionary;

    @BeforeEach
    void setUp() {
        cosDictionary = new COSDictionary();
    }

    @Test
    void testSetFlag_WhenValueIsTrue_ShouldSetBitFlag() {
        COSName fieldName = COSName.getPDFName("TestField");
        int bitFlag = 0b0001; // Set the first bit
        boolean value = true;

        // Initially, the flag should be 0
        cosDictionary.setInt(fieldName, 0);
        cosDictionary.setFlag(fieldName, bitFlag, value);

        // Verify that the bit flag is set
        int expectedFlags = 0b0001; // Expect the first bit to be set
        int actualFlags = cosDictionary.getInt(fieldName, 0);
        assertEquals(expectedFlags, actualFlags, "The bit flag should be set to true.");
    }

    @Test
    void testSetFlag_WhenValueIsFalse_ShouldClearBitFlag() {
        COSName fieldName = COSName.getPDFName("TestField");
        int bitFlag = 0b0001; // Set the first bit
        boolean value = false;

        // Initially set the flag to true
        cosDictionary.setInt(fieldName, 0b0001);
        cosDictionary.setFlag(fieldName, bitFlag, value);

        // Verify that the bit flag is cleared
        int expectedFlags = 0b0000; // Expect the first bit to be cleared
        int actualFlags = cosDictionary.getInt(fieldName, 0);
        assertEquals(expectedFlags, actualFlags, "The bit flag should be cleared.");
    }

    @Test
    void testSetFlag_WhenMultipleFlagsAreSet_ShouldCorrectlySetAndClearFlags() {
        COSName fieldName = COSName.getPDFName("TestField");
        int bitFlag1 = 0b0001; // Set the first bit
        int bitFlag2 = 0b0010; // Set the second bit

        // Set both flags to true
        cosDictionary.setFlag(fieldName, bitFlag1, true);
        cosDictionary.setFlag(fieldName, bitFlag2, true);

        // Verify that both flags are set
        int expectedFlags = 0b0011; // Expect both bits to be set
        int actualFlags = cosDictionary.getInt(fieldName, 0);
        assertEquals(expectedFlags, actualFlags, "Both bit flags should be set.");

        // Now clear the first flag
        cosDictionary.setFlag(fieldName, bitFlag1, false);

        // Verify that the first flag is cleared and the second remains set
        expectedFlags = 0b0010; // Expect only the second bit to be set
        actualFlags = cosDictionary.getInt(fieldName, 0);
        assertEquals(expectedFlags, actualFlags, "The first bit flag should be cleared, and the second should remain set.");
    }
}