package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PDSeedValueCertificate_addKeyUsage_0_Test {

    private PDSeedValueCertificate pdSeedValueCertificate;

    @BeforeEach
    void setUp() {
        pdSeedValueCertificate = new PDSeedValueCertificate();
    }

    @Test
    void testAddValidKeyUsage() {
        String validKeyUsage = "01X";
        assertDoesNotThrow(() -> pdSeedValueCertificate.addKeyUsage(validKeyUsage));
    }

    @Test
    void testAddInvalidKeyUsageThrowsException() {
        String invalidKeyUsage = "A"; // Invalid character

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            pdSeedValueCertificate.addKeyUsage(invalidKeyUsage);
        });

        assertEquals("characters can only be 0, 1, X", exception.getMessage(), "Exception message should indicate invalid characters.");
    }

    @Test
    void testAddEmptyKeyUsageThrowsException() {
        String emptyKeyUsage = ""; // Empty string

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            pdSeedValueCertificate.addKeyUsage(emptyKeyUsage);
        });

        assertEquals("characters can only be 0, 1, X", exception.getMessage(), "Exception message should indicate invalid characters.");
    }
}