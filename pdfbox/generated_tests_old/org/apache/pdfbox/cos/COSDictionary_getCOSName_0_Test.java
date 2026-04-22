package org.apache.pdfbox.cos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class COSDictionary_getCOSName_0_Test {

    private COSDictionary cosDictionary;

    @BeforeEach
    void setUp() {
        cosDictionary = new COSDictionary();
    }

    @Test
    void testGetCOSName_ReturnsNull_WhenKeyDoesNotExist() {
        // Act
        COSName actualCOSName = cosDictionary.getCOSName(COSName.getPDFName("NON_EXISTENT_KEY"));

        // Assert
        assertNull(actualCOSName, "The COSName returned should be null when the key does not exist.");
    }

    @Test
    void testGetCOSName_ReturnsNull_WhenValueIsNotCOSName() {
        // Arrange
        COSBase nonCOSNameValue = new COSInteger(123); // Assuming COSInteger constructor is accessible
        cosDictionary.setItem(COSName.getPDFName("KEY"), nonCOSNameValue);

        // Act
        COSName actualCOSName = cosDictionary.getCOSName(COSName.getPDFName("KEY"));

        // Assert
        assertNull(actualCOSName, "The COSName returned should be null when the value is not a COSName.");
    }

    @Test
    void testGetCOSName_ReturnsCOSName_WhenKeyExists() {
        // Arrange
        COSName expectedCOSName = COSName.getPDFName("TestName");
        cosDictionary.setItem(COSName.getPDFName("KEY"), expectedCOSName);

        // Act
        COSName actualCOSName = cosDictionary.getCOSName(COSName.getPDFName("KEY"));

        // Assert
        assertEquals(expectedCOSName, actualCOSName, "The COSName returned should match the expected COSName.");
    }
}