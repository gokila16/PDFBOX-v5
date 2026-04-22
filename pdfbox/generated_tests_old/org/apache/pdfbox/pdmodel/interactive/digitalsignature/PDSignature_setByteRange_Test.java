package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSInteger;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDSignature_setByteRange_Test {

    private PDSignature pdSignature;

    @BeforeEach
    void setUp() {
        pdSignature = new PDSignature();
    }

    @Test
    void testSetByteRange_ValidInput_SetsByteRangeCorrectly() {
        // Arrange
        int[] validByteRange = {0, 100, 200, 300};

        // Act
        pdSignature.setByteRange(validByteRange);

        // Assert
        COSArray byteRangeArray = pdSignature.getByteRange(); // Assuming this method returns a COSArray
        assertEquals(4, byteRangeArray.size(), "Byte range array should contain 4 elements.");
        assertEquals(COSInteger.get(0), byteRangeArray.get(0), "First element should be 0.");
        assertEquals(COSInteger.get(100), byteRangeArray.get(1), "Second element should be 100.");
        assertEquals(COSInteger.get(200), byteRangeArray.get(2), "Third element should be 200.");
        assertEquals(COSInteger.get(300), byteRangeArray.get(3), "Fourth element should be 300.");
    }

    @Test
    void testSetByteRange_InvalidInput_DoesNotSetByteRange() {
        // Arrange
        int[] invalidByteRange = {0, 100}; // Invalid because length is not 4

        // Act
        pdSignature.setByteRange(invalidByteRange);

        // Assert
        COSArray byteRangeArray = pdSignature.getByteRange(); // Assuming this method returns a COSArray
        assertEquals(null, byteRangeArray, "Byte range should not be set for invalid input.");
    }
}