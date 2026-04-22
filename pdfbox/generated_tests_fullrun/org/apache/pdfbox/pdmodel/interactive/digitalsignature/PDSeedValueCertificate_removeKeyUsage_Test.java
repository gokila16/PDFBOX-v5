package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDSeedValueCertificate;

public class PDSeedValueCertificate_removeKeyUsage_Test {

    @Test
    public void removeExistingKeyUsage() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray keyUsageArray = new COSArray();
        COSString existingKeyUsage1 = new COSString("01X");
        COSString existingKeyUsage2 = new COSString("10X");
        COSString keyUsageToRemove = new COSString("test");
        keyUsageArray.add(existingKeyUsage1);
        keyUsageArray.add(keyUsageToRemove);
        keyUsageArray.add(existingKeyUsage2);
        dictionary.setItem(COSName.KEY_USAGE, keyUsageArray);
        PDSeedValueCertificate instance = new PDSeedValueCertificate(dictionary);
        String keyUsageExtension = "test";

        // Method calls:
        instance.removeKeyUsage(keyUsageExtension);

        // Assertions:
        COSArray result = (COSArray) dictionary.getItem(COSName.KEY_USAGE);
        assertEquals(2, result.toCOSStringStringList().size()); // Replaced size()
        assertFalse(result.indexOf(keyUsageToRemove) != -1); // Replaced contains()
        assertTrue(result.indexOf(existingKeyUsage1) != -1); // Replaced contains()
        assertTrue(result.indexOf(existingKeyUsage2) != -1); // Replaced contains()
    }

    @Test
    public void removeNonExistingKeyUsage() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray keyUsageArray = new COSArray();
        COSString existingKeyUsage1 = new COSString("01X");
        COSString existingKeyUsage2 = new COSString("10X");
        keyUsageArray.add(existingKeyUsage1);
        keyUsageArray.add(existingKeyUsage2);
        dictionary.setItem(COSName.KEY_USAGE, keyUsageArray);
        PDSeedValueCertificate instance = new PDSeedValueCertificate(dictionary);
        String keyUsageExtension = "test";

        // Method calls:
        instance.removeKeyUsage(keyUsageExtension);

        // Assertions:
        COSArray result = (COSArray) dictionary.getItem(COSName.KEY_USAGE);
        assertEquals(2, result.toCOSStringStringList().size()); // Replaced size()
        assertTrue(result.indexOf(existingKeyUsage1) != -1); // Replaced contains()
        assertTrue(result.indexOf(existingKeyUsage2) != -1); // Replaced contains()
        assertFalse(result.indexOf(new COSString("test")) != -1); // Replaced contains()
    }

    @Test
    public void removeKeyUsageWhenArrayIsNull() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDSeedValueCertificate instance = new PDSeedValueCertificate(dictionary);
        String keyUsageExtension = "test";

        // Method calls:
        instance.removeKeyUsage(keyUsageExtension);

        // Assertions:
        assertFalse(dictionary.containsKey(COSName.KEY_USAGE));
        assertNull(dictionary.getCOSArray(COSName.KEY_USAGE));
    }
}