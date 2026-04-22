package org.apache.pdfbox.pdmodel.encryption;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class PDEncryption_getCryptFilterDictionary_Test {

    private PDEncryption pdEncryption;
    private COSDictionary dictionary;

    @BeforeEach
    void setUp() {
        // Initialize the PDEncryption object and the COSDictionary
        pdEncryption = new PDEncryption();
        dictionary = new COSDictionary();
        
        // Assuming PDEncryption has a method to set the dictionary
        pdEncryption.setDictionary(dictionary); // This method is assumed for the sake of the test
    }

    @Test
    void testGetCryptFilterDictionary_ReturnsCryptFilter_WhenExists() {
        // Arrange
        COSName cryptFilterName = COSName.getPDFName("MyCryptFilter");
        COSDictionary cryptFilterDict = new COSDictionary();
        dictionary.setItem(COSName.CF, new COSDictionary());
        dictionary.getCOSDictionary(COSName.CF).setItem(cryptFilterName, cryptFilterDict);

        // Act
        PDCryptFilterDictionary result = pdEncryption.getCryptFilterDictionary(cryptFilterName);

        // Assert
        assertNotNull(result, "Expected a non-null PDCryptFilterDictionary when the crypt filter exists.");
    }

    @Test
    void testGetCryptFilterDictionary_ReturnsNull_WhenCryptFilterDoesNotExist() {
        // Arrange
        COSName cryptFilterName = COSName.getPDFName("NonExistentFilter");
        dictionary.setItem(COSName.CF, new COSDictionary());

        // Act
        PDCryptFilterDictionary result = pdEncryption.getCryptFilterDictionary(cryptFilterName);

        // Assert
        assertNull(result, "Expected null when the crypt filter does not exist.");
    }

    @Test
    void testGetCryptFilterDictionary_ReturnsNull_WhenCFIsNull() {
        // Arrange
        COSName cryptFilterName = COSName.getPDFName("MyCryptFilter");

        // Act
        PDCryptFilterDictionary result = pdEncryption.getCryptFilterDictionary(cryptFilterName);

        // Assert
        assertNull(result, "Expected null when the CF dictionary is not present.");
    }
}