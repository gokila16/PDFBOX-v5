package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class COSDictionary_setItem_1_Test {

    private COSDictionary cosDictionary;
    private COSName testKey;

    @BeforeEach
    void setUp() {
        cosDictionary = new COSDictionary();
        testKey = COSName.getPDFName("TestKey");
    }

    @Test
    void testSetItem_WithNonNullValue_ShouldSetItemCorrectly() {
        // Arrange
        COSBase testValue = new COSBase() {}; // Use an anonymous subclass of COSBase

        // Act
        cosDictionary.setItem(testKey, testValue);

        // Assert
        assertNotNull(cosDictionary.getItem(testKey), "The item should be set correctly in the dictionary.");
    }

    @Test
    void testSetItem_WithNullValue_ShouldRemoveItem() {
        // Arrange
        COSBase testValue = new COSBase() {}; // Use an anonymous subclass of COSBase
        cosDictionary.setItem(testKey, testValue); // First set the item

        // Act
        cosDictionary.setItem(testKey, null);

        // Assert
        assertNull(cosDictionary.getItem(testKey), "The item should be removed from the dictionary when null is set.");
    }
}