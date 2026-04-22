package org.apache.pdfbox.pdmodel.encryption;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDCryptFilterDictionary_isEncryptMetaData_Test {

    private PDCryptFilterDictionary pdCryptFilterDictionary;

    @BeforeEach
    void setUp() {
        pdCryptFilterDictionary = new PDCryptFilterDictionary();
    }

    @Test
    void testIsEncryptMetaData_WhenEncryptMetaDataIsTrue() {
        // Arrange
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.ENCRYPT_META_DATA, COSBoolean.TRUE);
        // Assuming there's a way to set the dictionary in the constructor or another method
        pdCryptFilterDictionary = new PDCryptFilterDictionary(dictionary);

        // Act
        boolean result = pdCryptFilterDictionary.isEncryptMetaData();

        // Assert
        assertTrue(result, "Expected isEncryptMetaData to return true when the value is explicitly set to true.");
    }

    @Test
    void testIsEncryptMetaData_WhenEncryptMetaDataIsFalse() {
        // Arrange
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.ENCRYPT_META_DATA, COSBoolean.FALSE);
        // Assuming there's a way to set the dictionary in the constructor or another method
        pdCryptFilterDictionary = new PDCryptFilterDictionary(dictionary);

        // Act
        boolean result = pdCryptFilterDictionary.isEncryptMetaData();

        // Assert
        assertFalse(result, "Expected isEncryptMetaData to return false when the value is explicitly set to false.");
    }

    @Test
    void testIsEncryptMetaData_WhenEncryptMetaDataIsNotSet() {
        // Act
        boolean result = pdCryptFilterDictionary.isEncryptMetaData();

        // Assert
        assertTrue(result, "Expected isEncryptMetaData to return true when the value is not set (default behavior).");
    }
}