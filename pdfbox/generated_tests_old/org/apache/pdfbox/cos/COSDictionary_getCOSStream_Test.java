package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class COSDictionary_getCOSStream_Test {

    private COSDictionary cosDictionary;

    @BeforeEach
    void setUp() {
        cosDictionary = new COSDictionary();
    }

    @Test
    void testGetCOSStream_ReturnsCOSStream_WhenKeyExists() {
        // Arrange
        COSName key = COSName.getPDFName("streamKey");
        COSStream expectedCOSStream = new COSStream(); // Assuming COSStream is a concrete class
        cosDictionary.setItem(key, expectedCOSStream);

        // Act
        COSStream actualCOSStream = cosDictionary.getCOSStream(key);

        // Assert
        assertEquals(expectedCOSStream, actualCOSStream, "The COSStream returned should match the expected COSStream.");
    }

    @Test
    void testGetCOSStream_ReturnsNull_WhenKeyDoesNotExist() {
        // Arrange
        COSName nonExistentKey = COSName.getPDFName("nonExistentKey");

        // Act
        COSStream actualCOSStream = cosDictionary.getCOSStream(nonExistentKey);

        // Assert
        assertNull(actualCOSStream, "The COSStream returned should be null when the key does not exist.");
    }

    @Test
    void testGetCOSStream_ReturnsNull_WhenValueIsNotCOSStream() {
        // Arrange
        COSName key = COSName.getPDFName("nonStreamKey");
        // Create a concrete subclass of COSBase for testing purposes
        COSBase nonStreamValue = new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) {
                // No implementation needed for this test
            }
        };
        cosDictionary.setItem(key, nonStreamValue);

        // Act
        COSStream actualCOSStream = cosDictionary.getCOSStream(key);

        // Assert
        assertNull(actualCOSStream, "The COSStream returned should be null when the value is not a COSStream.");
    }
}