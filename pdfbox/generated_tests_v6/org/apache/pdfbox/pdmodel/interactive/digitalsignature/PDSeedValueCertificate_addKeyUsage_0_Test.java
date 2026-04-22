package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDSeedValueCertificate_addKeyUsage_0_Test {

    @Test
    void addKeyUsage_validInput() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        String keyUsageExtension = "01X";
        instance.addKeyUsage(keyUsageExtension);
        
        COSArray actualValue = instance.getDictionary().getCOSArray(COSName.KEY_USAGE);
        COSArray expectedValue = new COSArray();
        expectedValue.add(new COSString(keyUsageExtension));
        
        Assertions.assertEquals(expectedValue, actualValue);
    }

    @Test
    void addKeyUsage_invalidCharacter() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        String keyUsageExtension = "test"; // Invalid input
        
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.addKeyUsage(keyUsageExtension));
    }

    @Test
    void addKeyUsage_emptyString() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        String keyUsageExtension = ""; // Valid input as per the method's logic
        instance.addKeyUsage(keyUsageExtension);
        
        COSArray actualValue = instance.getDictionary().getCOSArray(COSName.KEY_USAGE);
        COSArray expectedValue = new COSArray();
        expectedValue.add(new COSString(keyUsageExtension));
        
        Assertions.assertEquals(expectedValue, actualValue);
    }
}