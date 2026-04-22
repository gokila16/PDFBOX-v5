package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class COSDictionary_setEmbeddedInt_Test {

    private COSDictionary cosDictionary;

    @BeforeEach
    void setUp() {
        cosDictionary = new COSDictionary();
    }

    @Test
    void testSetEmbeddedInt_WhenEmbeddedDictionaryIsNull_ShouldCreateNewEmbeddedDictionary() {
        // Arrange
        COSName embeddedDictionaryName = COSName.getPDFName("EmbeddedDict");
        COSName keyName = COSName.getPDFName("Key");
        int valueToSet = 42;

        // Act
        cosDictionary.setEmbeddedInt(embeddedDictionaryName, keyName, valueToSet);

        // Assert
        COSDictionary embeddedDictionary = cosDictionary.getCOSDictionary(embeddedDictionaryName);
        assertEquals(valueToSet, embeddedDictionary.getInt(keyName), "The value set in the embedded dictionary should match the expected value.");
    }

    @Test
    void testSetEmbeddedInt_WhenEmbeddedDictionaryExists_ShouldUpdateValue() {
        // Arrange
        COSName embeddedDictionaryName = COSName.getPDFName("ExistingDict");
        COSName keyName = COSName.getPDFName("Key");
        int initialValue = 10;
        int updatedValue = 99;

        // Pre-populate the embedded dictionary
        cosDictionary.setEmbeddedInt(embeddedDictionaryName, keyName, initialValue);

        // Act
        cosDictionary.setEmbeddedInt(embeddedDictionaryName, keyName, updatedValue);

        // Assert
        COSDictionary embeddedDictionary = cosDictionary.getCOSDictionary(embeddedDictionaryName);
        assertEquals(updatedValue, embeddedDictionary.getInt(keyName), "The value in the embedded dictionary should be updated to the new value.");
    }
}