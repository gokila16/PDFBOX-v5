package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.pdmodel.common.COSDictionary; // Ensure this import is correct
import org.apache.pdfbox.pdmodel.common.COSName; // Ensure this import is correct
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PDSeedValueMDP_setP_Test {

    private PDSeedValueMDP pdSeedValueMDP;
    private COSDictionary dictionary;

    @BeforeEach
    void setUp() {
        dictionary = new COSDictionary();
        pdSeedValueMDP = new PDSeedValueMDP(dictionary);
    }

    @Test
    void testSetP_ValidValue() {
        int validPValue = 2;
        pdSeedValueMDP.setP(validPValue);
        
        // Assert that the value is set correctly in the dictionary
        assertEquals(validPValue, dictionary.getInt(COSName.getPDFName("P")), "The P value should be set correctly in the dictionary.");
    }

    @Test
    void testSetP_ZeroValue() {
        int zeroValue = 0;
        pdSeedValueMDP.setP(zeroValue);
        
        // Assert that the value is set correctly in the dictionary
        assertEquals(zeroValue, dictionary.getInt(COSName.getPDFName("P")), "The P value should be set to 0 in the dictionary.");
    }

    @Test
    void testSetP_MaxValue() {
        int maxValue = 3;
        pdSeedValueMDP.setP(maxValue);
        
        // Assert that the value is set correctly in the dictionary
        assertEquals(maxValue, dictionary.getInt(COSName.getPDFName("P")), "The P value should be set to 3 in the dictionary.");
    }

    @Test
    void testSetP_NegativeValue_ThrowsException() {
        int negativeValue = -1;
        
        // Assert that an IllegalArgumentException is thrown for negative values
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            pdSeedValueMDP.setP(negativeValue);
        });
        
        assertEquals("Only values between 0 and 3 are allowed.", exception.getMessage());
    }

    @Test
    void testSetP_ExceedsMaxValue_ThrowsException() {
        int exceedingValue = 4;
        
        // Assert that an IllegalArgumentException is thrown for values greater than 3
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            pdSeedValueMDP.setP(exceedingValue);
        });
        
        assertEquals("Only values between 0 and 3 are allowed.", exception.getMessage());
    }
}