package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSDictionary; // Importing COSDictionary
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PDSeedValueCertificate_getKeyUsage_Test {

    private PDSeedValueCertificate certificate;

    @BeforeEach
    void setUp() {
        // Assuming there is a constructor that accepts a COSDictionary
        certificate = new PDSeedValueCertificate(createDictionaryWithKeyUsage(null)); // Initialize with null for the first test
    }

    @Test
    void testGetKeyUsage_WithValidKeyUsage() {
        // Arrange
        COSArray keyUsageArray = new COSArray();
        keyUsageArray.add(new COSString("111000000")); // digitalSignature, non-Repudiation, keyEncipherment
        keyUsageArray.add(new COSString("000000111")); // keyAgreement, keyCertSign, cRLSign

        // Create a new certificate with a valid key usage dictionary
        certificate = new PDSeedValueCertificate(createDictionaryWithKeyUsage(keyUsageArray));

        // Act
        List<String> keyUsages = certificate.getKeyUsage();

        // Assert
        assertEquals(2, keyUsages.size(), "Expected two key usage strings to be returned.");
        assertEquals("111000000", keyUsages.get(0), "First key usage string does not match expected value.");
        assertEquals("000000111", keyUsages.get(1), "Second key usage string does not match expected value.");
    }

    @Test
    void testGetKeyUsage_WithNullKeyUsage() {
        // Act
        List<String> keyUsages = certificate.getKeyUsage();

        // Assert
        assertNull(keyUsages, "Expected null when key usage is not present.");
    }

    private COSDictionary createDictionaryWithKeyUsage(COSArray keyUsageArray) {
        COSDictionary dictionary = new COSDictionary();
        if (keyUsageArray != null) {
            dictionary.setItem(COSName.KEY_USAGE, keyUsageArray);
        }
        return dictionary;
    }
}