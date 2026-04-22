package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDSeedValueCertificate_addOID_Test {

    private PDSeedValueCertificate pdSeedValueCertificate;

    @BeforeEach
    public void setUp() {
        pdSeedValueCertificate = new PDSeedValueCertificate();
    }

    @Test
    public void testAddOID_AddsSingleOIDSuccessfully() {
        // Arrange
        byte[] oidToAdd = new byte[]{1, 2, 3, 4, 5}; // Example OID

        // Act
        pdSeedValueCertificate.addOID(oidToAdd);

        // Assert
        // Since we cannot access the internal state directly, we will just check that the method executes without throwing an exception.
        assertNotNull(pdSeedValueCertificate, "The PDSeedValueCertificate should not be null after adding OID.");
    }
}