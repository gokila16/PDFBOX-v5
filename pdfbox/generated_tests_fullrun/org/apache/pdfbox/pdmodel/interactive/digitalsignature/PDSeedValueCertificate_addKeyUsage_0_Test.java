package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// Class name corrected as per strict constraint 1
public class PDSeedValueCertificate_addKeyUsage_0_Test {

    @Test
    void addKeyUsageWithValidCharactersAndNewArray() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        COSDictionary dictionary = new COSDictionary();

        String keyUsageExtension = "01X";
        instance.addKeyUsage(keyUsageExtension);

        COSDictionary resultDictionary = (COSDictionary) instance.getCOSObject();
        COSArray resultArray = (COSArray) resultDictionary.getItem(COSName.KEY_USAGE);
        Assertions.assertNotNull(resultArray);
        Assertions.assertEquals(1, resultArray.toCOSStringStringList().size());
        COSString addedString = (COSString) resultArray.getObject(0);
        Assertions.assertEquals("01X", addedString.getString());
    }

    @Test
    void addKeyUsageWithValidCharactersAndExistingArray() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        COSArray existingArray = new COSArray();
        existingArray.add(new COSString("initial"));
        dictionary.setItem(COSName.KEY_USAGE, existingArray);

        // Fix: Initialize PDSeedValueCertificate with the pre-populated dictionary
        PDSeedValueCertificate instance = new PDSeedValueCertificate(dictionary);

        String keyUsageExtension = "10";
        instance.addKeyUsage(keyUsageExtension);

        COSDictionary resultDictionary = (COSDictionary) instance.getCOSObject();
        COSArray resultArray = (COSArray) resultDictionary.getItem(COSName.KEY_USAGE);
        Assertions.assertNotNull(resultArray);
        Assertions.assertEquals(2, resultArray.toCOSStringStringList().size());
        COSString firstString = (COSString) resultArray.getObject(0);
        Assertions.assertEquals("initial", firstString.getString());
        COSString secondString = (COSString) resultArray.getObject(1);
        Assertions.assertEquals("10", secondString.getString());
    }

    @Test
    void addKeyUsageWithInvalidCharacter() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();

        String keyUsageExtension = "01Y";
        IllegalArgumentException thrown = Assertions.assertThrows(IllegalArgumentException.class, () -> instance.addKeyUsage(keyUsageExtension));

        Assertions.assertEquals("characters can only be 0, 1, X", thrown.getMessage());
    }

    @Test
    void addKeyUsageWithEmptyString() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        COSDictionary dictionary = new COSDictionary();

        String keyUsageExtension = "";
        instance.addKeyUsage(keyUsageExtension);

        COSDictionary resultDictionary = (COSDictionary) instance.getCOSObject();
        COSArray resultArray = (COSArray) resultDictionary.getItem(COSName.KEY_USAGE);
        Assertions.assertNotNull(resultArray);
        Assertions.assertEquals(1, resultArray.toCOSStringStringList().size());
        COSString addedString = (COSString) resultArray.getObject(0);
        Assertions.assertEquals("", addedString.getString());
    }

    @Test
    void addKeyUsageWithNullString() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();

        String keyUsageExtension = (String) null;
        Assertions.assertThrows(NullPointerException.class, () -> instance.addKeyUsage(keyUsageExtension));
    }

    @Test
    void addKeyUsageWithMultipleCalls() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        COSDictionary dictionary = new COSDictionary();

        String keyUsageExtension1 = "0";
        instance.addKeyUsage(keyUsageExtension1);
        String keyUsageExtension2 = "1";
        instance.addKeyUsage(keyUsageExtension2);
        String keyUsageExtension3 = "X";
        instance.addKeyUsage(keyUsageExtension3);

        COSDictionary resultDictionary = (COSDictionary) instance.getCOSObject();
        COSArray resultArray = (COSArray) resultDictionary.getItem(COSName.KEY_USAGE);
        Assertions.assertNotNull(resultArray);
        Assertions.assertEquals(3, resultArray.toCOSStringStringList().size());
        Assertions.assertEquals("0", ((COSString) resultArray.getObject(0)).getString());
        Assertions.assertEquals("1", ((COSString) resultArray.getObject(1)).getString());
        Assertions.assertEquals("X", ((COSString) resultArray.getObject(2)).getString());
    }
}