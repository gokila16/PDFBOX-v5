package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PDSeedValueCertificate_removeIssuer_Test {

    private PDSeedValueCertificate pdSeedValueCertificate;
    private byte[] issuerToRemove;
    private byte[] anotherIssuer;

    @BeforeEach
    void setUp() {
        pdSeedValueCertificate = new PDSeedValueCertificate();
        issuerToRemove = "Issuer1".getBytes(); // Example issuer
        anotherIssuer = "Issuer2".getBytes(); // Another issuer

        // Adding issuers to the certificate for testing
        pdSeedValueCertificate.addIssuer(issuerToRemove);
        pdSeedValueCertificate.addIssuer(anotherIssuer);
    }

    @Test
    void testRemoveIssuerSuccessfully() {
        // Ensure the issuer is present before removal
        assertTrue(containsIssuer(issuerToRemove));

        // Remove the issuer
        pdSeedValueCertificate.removeIssuer(issuerToRemove);

        // Verify the issuer has been removed
        assertFalse(containsIssuer(issuerToRemove));
    }

    @Test
    void testRemoveNonExistentIssuer() {
        byte[] nonExistentIssuer = "NonExistentIssuer".getBytes();

        // Ensure the non-existent issuer is not present
        assertFalse(containsIssuer(nonExistentIssuer));

        // Attempt to remove the non-existent issuer
        pdSeedValueCertificate.removeIssuer(nonExistentIssuer);

        // Verify that the other issuer is still present
        assertTrue(containsIssuer(anotherIssuer));
    }

    // Helper method to check if an issuer is present
    private boolean containsIssuer(byte[] issuer) {
        // Assuming PDSeedValueCertificate has a method to check if an issuer exists
        // This is a placeholder for the actual logic.
        // You may need to implement this based on the actual methods available in PDSeedValueCertificate.
        // For example, if there's a method to check if an issuer exists:
        return pdSeedValueCertificate.hasIssuer(issuer); // Replace with actual method if available
    }
}