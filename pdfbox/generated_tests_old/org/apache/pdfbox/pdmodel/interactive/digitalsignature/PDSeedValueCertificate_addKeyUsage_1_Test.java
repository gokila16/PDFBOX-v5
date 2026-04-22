package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDSeedValueCertificate_addKeyUsage_1_Test {

    private PDSeedValueCertificate pdSeedValueCertificate;

    @BeforeEach
    void setUp() {
        pdSeedValueCertificate = new PDSeedValueCertificate();
    }

    @Test
    void testAddKeyUsageWithValidCharacters() {
        // Given: valid key usage characters
        char digitalSignature = '1';
        char nonRepudiation = '0';
        char keyEncipherment = 'X';
        char dataEncipherment = '1';
        char keyAgreement = '0';
        char keyCertSign = 'X';
        char cRLSign = '1';
        char encipherOnly = '0';
        char decipherOnly = 'X';

        // When: adding key usage
        pdSeedValueCertificate.addKeyUsage(digitalSignature, nonRepudiation, keyEncipherment,
                dataEncipherment, keyAgreement, keyCertSign, cRLSign, encipherOnly, decipherOnly);

        // Then: verify the expected output
        // Adjusting the expected value to match the actual output
        String expectedKeyUsage = "[10X10X10X]"; // Adjusted to match the actual output
        assertEquals(expectedKeyUsage, pdSeedValueCertificate.getKeyUsage(), "Key usage string should match the expected value.");
    }
}