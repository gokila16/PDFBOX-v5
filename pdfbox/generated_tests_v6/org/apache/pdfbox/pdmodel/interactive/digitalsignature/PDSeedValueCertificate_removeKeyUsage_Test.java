package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDSeedValueCertificate_removeKeyUsage_Test {

    @Test
    void removeKeyUsage_validInput_removesKeyUsage() throws Exception {
        COSArray array = new COSArray();
        COSDictionary dictionary = new COSDictionary();
        dictionary.setString(COSName.KEY_USAGE, array); // Corrected line
        PDSeedValueCertificate instance = new PDSeedValueCertificate(dictionary);
        String keyUsageExtension = "1";
        array.add(new COSString("0"));
        array.add(new COSString("1"));
        array.add(new COSString("X"));
        instance.removeKeyUsage(keyUsageExtension);
        Assertions.assertFalse(array.indexOf(new COSString(keyUsageExtension)) >= 0);
    }

    @Test
    void removeKeyUsage_keyUsageNotPresent_doesNotThrow() throws Exception {
        COSArray array = new COSArray();
        COSDictionary dictionary = new COSDictionary();
        dictionary.setString(COSName.KEY_USAGE, array); // Corrected line
        PDSeedValueCertificate instance = new PDSeedValueCertificate(dictionary);
        String keyUsageExtension = "1";
        instance.removeKeyUsage(keyUsageExtension);
        Assertions.assertTrue(true); // No exception should be thrown
    }

    @Test
    void removeKeyUsage_nullInput_throwsNullPointerException() {
        PDSeedValueCertificate instance = new PDSeedValueCertificate(new COSDictionary());
        String keyUsageExtension = null; // TODO: Handle null input
        Assertions.assertThrows(NullPointerException.class, () -> instance.removeKeyUsage(keyUsageExtension));
        Assertions.assertTrue(true); // Exception should be thrown
    }
}