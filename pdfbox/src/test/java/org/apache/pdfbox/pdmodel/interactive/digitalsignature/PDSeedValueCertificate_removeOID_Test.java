package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import java.util.Arrays;
import java.util.List;

public class PDSeedValueCertificate_removeOID_Test {

    // Helper method to convert COSArray of COSString to List<String> for assertions
    // Uses the allowed COSArray.toCOSStringStringList() method
    private static List<String> cosArrayToCOSStringStringList(COSArray array) {
        if (array == null) {
            return null;
        }
        return array.toCOSStringStringList();
    }

    @Test
    public void removeOIDWhenArrayExistsAndOIDIsPresent() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        // Assuming PDSeedValueCertificate extends COSDictionary, allowing direct manipulation
        COSArray existingOIDs = new COSArray();
        existingOIDs.add(new COSString("1.2.3.4".getBytes()));
        existingOIDs.add(new COSString("5.6.7.8".getBytes()));
        instance.setItem(COSName.OID, existingOIDs);
        byte[] oidToRemove = "1.2.3.4".getBytes();

        // Method calls:
        instance.removeOID(oidToRemove);

        // Assertions:
        COSArray updatedArray = (COSArray) instance.getItem(COSName.OID);
        Assertions.assertNotNull(updatedArray);
        Assertions.assertEquals(1, updatedArray.toCOSStringStringList().size()); // Replaced size()
        Assertions.assertEquals(Arrays.asList("5.6.7.8"), cosArrayToCOSStringStringList(updatedArray));
    }

    @Test
    public void removeOIDWhenArrayExistsAndOIDIsNotPresent() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        // Assuming PDSeedValueCertificate extends COSDictionary
        COSArray existingOIDs = new COSArray();
        existingOIDs.add(new COSString("1.2.3.4".getBytes()));
        existingOIDs.add(new COSString("5.6.7.8".getBytes()));
        instance.setItem(COSName.OID, existingOIDs);
        byte[] oidToRemove = "9.9.9.9".getBytes();

        // Method calls:
        instance.removeOID(oidToRemove);

        // Assertions:
        COSArray updatedArray = (COSArray) instance.getItem(COSName.OID);
        Assertions.assertNotNull(updatedArray);
        Assertions.assertEquals(2
, updatedArray.toCOSStringStringList().size()); // Replaced size()
        Assertions.assertEquals(Arrays.asList("1.2.3.4", "5.6.7.8"), cosArrayToCOSStringStringList(updatedArray));
    }

    @Test
    public void removeOIDWhenArrayDoesNotExist() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        // Assuming PDSeedValueCertificate extends COSDictionary, and initially empty
        byte[] oidToRemove = "1.2.3.4".getBytes();

        // Method calls:
        instance.removeOID(oidToRemove);

        // Assertions:
        COSArray array = (COSArray) instance.getItem(COSName.OID); // Use getItem and cast
        Assertions.assertNull(array); // Should still be null as no array was added
    }

    @Test
    public void removeOIDWhenArrayExistsAndOIDIsPresentMultipleTimes() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        // Assuming PDSeedValueCertificate extends COSDictionary
        COSArray existingOIDs = new COSArray();
        existingOIDs.add(new COSString("1.2.3.4".getBytes()));
        existingOIDs.add(new COSString("5.6.7.8".getBytes()));
        existingOIDs.add(new COSString("1.2.3.4".getBytes()));
        instance.setItem(COSName.OID, existingOIDs);
        byte[] oidToRemove = "1.2.3.4".getBytes();

        // Method calls:
        instance.removeOID(oidToRemove);

        // Assertions:
        COSArray updatedArray = (COSArray) instance.getItem(COSName.OID);
        Assertions.assertNotNull(updatedArray);
        Assertions.assertEquals(2, updatedArray.toCOSStringStringList().size()); // Replaced size()
        Assertions.assertEquals(Arrays.asList("5.6.7.8", "1.2.3.4"), cosArrayToCOSStringStringList(updatedArray));
    }

    @Test
    public void removeOIDWithEmptyArray() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        // Assuming PDSeedValueCertificate extends COSDictionary
        COSArray existingOIDs = new COSArray();
        instance.setItem(COSName.OID, existingOIDs);
        byte[] oidToRemove = "1.2.3.4".getBytes();

        // Method calls:
        instance.removeOID(oidToRemove);

        // Assertions:
        COSArray updatedArray = (COSArray) instance.getItem(COSName.OID);
        Assertions.assertNotNull(updatedArray);
        Assertions.assertTrue(updatedArray.toCOSStringStringList().isEmpty()); // Replaced isEmpty()
    }

    @Test
    public void removeOIDWithNullOIDParameter() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        // Assuming PDSeedValueCertificate extends COSDictionary
        COSArray existingOIDs = new COSArray();
        existingOIDs.add(new COSString("1.2.3.4".getBytes()));
        instance.setItem(COSName.OID, existingOIDs); // Ensure array is not null to reach COSString constructor
        byte[] oidToRemove = null;

        // Method calls:
        // No direct call, wrapped in lambda for assertThrows
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.removeOID(oidToRemove));
    }

    @Test
    public void removeOIDWithEmptyOIDParameter() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        // Assuming PDSeedValueCertificate extends COSDictionary
        COSArray existingOIDs = new COSArray();
        existingOIDs.add(new COSString(new byte[0])); // Add an empty OID
        existingOIDs.add(new COSString("1.2.3.4".getBytes()));
        instance.setItem(COSName.OID, existingOIDs);
        byte[] oidToRemove = new byte[0];

        // Method calls:
        instance.removeOID(oidToRemove);

        // Assertions:
        COSArray updatedArray = (COSArray) instance.getItem(COSName.OID);
        Assertions.assertNotNull(updatedArray);
        Assertions.assertEquals(1, updatedArray.toCOSStringStringList().size()); // Replaced size()
        Assertions.assertEquals(Arrays.asList("1.2.3.4"), cosArrayToCOSStringStringList(updatedArray));
    }
}