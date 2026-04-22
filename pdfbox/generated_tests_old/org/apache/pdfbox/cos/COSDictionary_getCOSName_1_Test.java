package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class COSDictionary_getCOSName_1_Test {

    @Test
    void testGetCOSName_ReturnsCOSName_WhenKeyExists() {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary();
        COSName expectedName = COSName.getPDFName("TestName");
        cosDictionary.setItem(COSName.getPDFName("KeyName"), expectedName);
        
        // Act
        COSName actualName = cosDictionary.getCOSName(COSName.getPDFName("KeyName"), COSName.getPDFName("DefaultName"));

        // Assert
        assertEquals(expectedName, actualName, "The COSName returned should match the expected COSName.");
    }

    @Test
    void testGetCOSName_ReturnsDefaultValue_WhenKeyDoesNotExist() {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary();
        COSName defaultName = COSName.getPDFName("DefaultName");
        
        // Act
        COSName actualName = cosDictionary.getCOSName(COSName.getPDFName("NonExistentKey"), defaultName);

        // Assert
        assertEquals(defaultName, actualName, "The COSName returned should be the default value when the key does not exist.");
    }

    @Test
    void testGetCOSName_ReturnsDefaultValue_WhenKeyIsNull() {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary();
        COSName defaultName = COSName.getPDFName("DefaultName");
        
        // Act
        COSName actualName = cosDictionary.getCOSName(null, defaultName);

        // Assert
        assertEquals(defaultName, actualName, "The COSName returned should be the default value when the key is null.");
    }
}