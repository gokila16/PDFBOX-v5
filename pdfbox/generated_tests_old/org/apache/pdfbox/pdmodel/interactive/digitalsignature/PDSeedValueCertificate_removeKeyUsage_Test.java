package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PDSeedValueCertificate_removeKeyUsage_Test {

    private PDSeedValueCertificate certificate;

    @BeforeEach
    void setUp() {
        certificate = new PDSeedValueCertificate();
        // Initialize the key usage with a List containing some key usages
        List<String> keyUsageList = new ArrayList<>();
        keyUsageList.add("0");
        keyUsageList.add("1");
        keyUsageList.add("X");
        // Assuming there is a method to set the key usage list directly
        certificate.setKeyUsage(keyUsageList);
    }

    @Test
    void testRemoveKeyUsage_RemovesExistingKeyUsage() {
        // Arrange
        String keyUsageToRemove = "1";

        // Act
        certificate.removeKeyUsage(keyUsageToRemove);

        // Assert
        List<String> updatedKeyUsageList = certificate.getKeyUsage(); // Assuming this method exists
        assertFalse(containsKeyUsage(updatedKeyUsageList, keyUsageToRemove), 
            "The key usage '" + keyUsageToRemove + "' should have been removed.");
        assertTrue(containsKeyUsage(updatedKeyUsageList, "0"), 
            "The key usage '0' should still be present.");
        assertTrue(containsKeyUsage(updatedKeyUsageList, "X"), 
            "The key usage 'X' should still be present.");
    }

    @Test
    void testRemoveKeyUsage_NonExistentKeyUsage() {
        // Arrange
        String nonExistentKeyUsage = "2";

        // Act
        certificate.removeKeyUsage(nonExistentKeyUsage);

        // Assert
        List<String> updatedKeyUsageList = certificate.getKeyUsage(); // Assuming this method exists
        assertTrue(containsKeyUsage(updatedKeyUsageList, "0"), 
            "The key usage '0' should still be present.");
        assertTrue(containsKeyUsage(updatedKeyUsageList, "1"), 
            "The key usage '1' should still be present.");
        assertTrue(containsKeyUsage(updatedKeyUsageList, "X"), 
            "The key usage 'X' should still be present.");
    }

    // Helper method to check if a key usage exists in the List
    private boolean containsKeyUsage(List<String> list, String keyUsage) {
        return list.contains(keyUsage);
    }
}