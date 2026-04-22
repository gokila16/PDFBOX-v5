package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDSignature_getContents_0_Test {

    private PDSignature pdSignature;

    @BeforeEach
    void setUp() {
        // Create a new PDSignature object
        pdSignature = new PDSignature();
    }

    @Test
    void testGetContentsReturnsCorrectByteArray() {
        // Arrange: Set up a mock signature
        byte[] expectedSignatureBytes = "mockSignature".getBytes();
        pdSignature.setContents(new COSString(expectedSignatureBytes)); // Assuming setContents is a valid method

        // Act: Call the getContents method
        byte[] actualSignatureBytes = pdSignature.getContents();

        // Assert: Verify that the returned byte array matches the expected signature bytes
        assertArrayEquals(expectedSignatureBytes, actualSignatureBytes, "The contents byte array should match the expected signature bytes.");
    }

    @Test
    void testGetContentsReturnsEmptyArrayWhenNoContents() {
        // Act: Call the getContents method
        byte[] actualSignatureBytes = pdSignature.getContents();

        // Assert: Verify that the returned byte array is empty
        assertEquals(0, actualSignatureBytes.length, "The contents byte array should be empty when there is no CONTENTS entry.");
    }
}