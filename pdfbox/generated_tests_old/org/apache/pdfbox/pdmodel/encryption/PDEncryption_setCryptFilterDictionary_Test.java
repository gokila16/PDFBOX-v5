package org.apache.pdfbox.pdmodel.encryption;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDEncryption_setCryptFilterDictionary_Test {

    private PDEncryption pdEncryption;
    private COSDictionary dictionary;

    @BeforeEach
    void setUp() {
        pdEncryption = new PDEncryption();
        dictionary = new COSDictionary();
    }

    @Test
    void testSetCryptFilterDictionary_WhenCalled_SetsCryptFilterCorrectly() {
        // Arrange
        COSName cryptFilterName = COSName.getPDFName("MyCryptFilter");
        PDCryptFilterDictionary cryptFilterDictionary = new PDCryptFilterDictionary();

        // Act
        pdEncryption.setCryptFilterDictionary(cryptFilterName, cryptFilterDictionary);

        // Assert
        COSDictionary cfDictionary = dictionary.getCOSDictionary(COSName.CF);
        assertNotNull(cfDictionary, "Crypt filter dictionary should not be null after setting.");
        assertEquals(cryptFilterDictionary.getCOSObject(), cfDictionary.getItem(cryptFilterName), 
                     "The crypt filter dictionary should contain the correct filter for the given name.");
    }

    @Test
    void testSetCryptFilterDictionary_WhenNoCFDictionaryExists_CreatesNewCFDictionary() {
        // Arrange
        COSName cryptFilterName = COSName.getPDFName("AnotherCryptFilter");
        PDCryptFilterDictionary cryptFilterDictionary = new PDCryptFilterDictionary();

        // Act
        pdEncryption.setCryptFilterDictionary(cryptFilterName, cryptFilterDictionary);

        // Assert
        COSDictionary cfDictionary = dictionary.getCOSDictionary(COSName.CF);
        assertNotNull(cfDictionary, "A new crypt filter dictionary should be created.");
        assertEquals(cryptFilterDictionary.getCOSObject(), cfDictionary.getItem(cryptFilterName), 
                     "The new crypt filter dictionary should contain the correct filter for the given name.");
    }
}