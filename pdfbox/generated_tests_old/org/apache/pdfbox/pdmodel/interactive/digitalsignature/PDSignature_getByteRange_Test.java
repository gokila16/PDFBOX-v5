package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class PDSignature_getByteRange_Test {

    private PDSignature pdSignature;

    @BeforeEach
    public void setUp() {
        pdSignature = new PDSignature();
    }

    @Test
    public void testGetByteRange_WithValidByteRange() {
        // Arrange
        COSArray byteRangeArray = new COSArray();
        byteRangeArray.add(COSInteger.get(0)); // Start of the first range
        byteRangeArray.add(COSInteger.get(100)); // Length of the first range
        byteRangeArray.add(COSInteger.get(200)); // Start of the second range
        byteRangeArray.add(COSInteger.get(300)); // Length of the second range

        // Assuming there's a method to set the byte range in PDSignature
        pdSignature.setCOSArray(COSName.BYTERANGE, byteRangeArray);

        // Act
        int[] result = pdSignature.getByteRange();

        // Assert
        int[] expectedByteRange = {0, 100, 200, 300};
        assertArrayEquals(expectedByteRange, result, "The byte range should match the expected values.");
    }

    @Test
    public void testGetByteRange_WithNoByteRange() {
        // Act
        int[] result = pdSignature.getByteRange();

        // Assert
        int[] expectedByteRange = {};
        assertArrayEquals(expectedByteRange, result, "The byte range should be an empty array when none is present.");
    }
}