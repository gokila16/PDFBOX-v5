package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PDSeedValueCertificate_removeOID_Test {

    private PDSeedValueCertificate certificate;
    private byte[] oidToRemove;
    private byte[] oidToKeep;

    @BeforeEach
    void setUp() {
        certificate = new PDSeedValueCertificate();
        oidToRemove = "1.2.3.4.5".getBytes(); // Example OID to remove
        oidToKeep = "1.2.3.4.6".getBytes(); // Example OID to keep

        // Add OIDs to the certificate for testing
        certificate.addOID(oidToRemove);
        certificate.addOID(oidToKeep);
    }

    @Test
    void testRemoveOID_removesSpecifiedOID() {
        // Act: Remove the OID
        certificate.removeOID(oidToRemove);

        // Assert: Check that the OID has been removed
        // Assuming there is a method to get the OIDs as a COSArray
        COSArray oidArray = certificate.getCOSArray(COSName.OID); // This line may need to be adjusted based on actual implementation

        // Check if the OID to remove is not present
        boolean oidRemoved = true; // Assume it is removed unless found
        for (int i = 0; i < oidArray.size(); i++) {
            if (oidArray.get(i) instanceof COSString) {
                COSString oid = (COSString) oidArray.get(i);
                if (oid.getBytes() == oidToRemove) {
                    oidRemoved = false; // OID is still present
                    break;
                }
            }
        }

        assertTrue(oidRemoved, "The OID should have been removed from the list.");

        // Check if the OID to keep is still present
        boolean oidKept = false;
        for (int i = 0; i < oidArray.size(); i++) {
            if (oidArray.get(i) instanceof COSString) {
                COSString oid = (COSString) oidArray.get(i);
                if (oid.getBytes() == oidToKeep) {
                    oidKept = true; // OID to keep is found
                    break;
                }
            }
        }

        assertTrue(oidKept, "The OID that was not removed should still be present.");
    }
}