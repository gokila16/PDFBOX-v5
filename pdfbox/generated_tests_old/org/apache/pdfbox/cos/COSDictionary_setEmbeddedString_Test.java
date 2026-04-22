package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class COSDictionary_setEmbeddedString_Test {

    private COSDictionary cosDictionary;

    @BeforeEach
    void setUp() {
        cosDictionary = new COSDictionary();
    }

    @Test
    void testSetEmbeddedString_WhenEmbeddedIsNullAndValueIsNotNull_ShouldCreateNewDictionary() {
        // Arrange
        COSName embeddedName = COSName.getPDFName("EmbeddedDictionary");
        COSName keyName = COSName.getPDFName("Key");
        String value = "TestValue";

        // Act
        cosDictionary.setEmbeddedString(embeddedName, keyName, value);

        // Assert
        COSDictionary embeddedDictionary = cosDictionary.getCOSDictionary(embeddedName);
        assertEquals(value, embeddedDictionary.getString(keyName), "The value should be set in the newly created embedded dictionary.");
    }

    @Test
    void testSetEmbeddedString_WhenEmbeddedExists_ShouldUpdateValue() {
        // Arrange
        COSName embeddedName = COSName.getPDFName("EmbeddedDictionary");
        COSName keyName = COSName.getPDFName("Key");
        String initialValue = "InitialValue";
        String updatedValue = "UpdatedValue";

        // Create an embedded dictionary first
        cosDictionary.setEmbeddedString(embeddedName, keyName, initialValue);

        // Act
        cosDictionary.setEmbeddedString(embeddedName, keyName, updatedValue);

        // Assert
        COSDictionary embeddedDictionary = cosDictionary.getCOSDictionary(embeddedName);
        assertEquals(updatedValue, embeddedDictionary.getString(keyName), "The value should be updated in the existing embedded dictionary.");
    }

    @Test
    void testSetEmbeddedString_WhenValueIsNull_ShouldRemoveKey() {
        // Arrange
        COSName embeddedName = COSName.getPDFName("EmbeddedDictionary");
        COSName keyName = COSName.getPDFName("Key");
        String value = "TestValue";

        // Create an embedded dictionary and set a value
        cosDictionary.setEmbeddedString(embeddedName, keyName, value);

        // Act
        cosDictionary.setEmbeddedString(embeddedName, keyName, null);

        // Assert
        COSDictionary embeddedDictionary = cosDictionary.getCOSDictionary(embeddedName);
        assertNull(embeddedDictionary.getString(keyName), "The key should be removed from the embedded dictionary when value is null.");
    }
}