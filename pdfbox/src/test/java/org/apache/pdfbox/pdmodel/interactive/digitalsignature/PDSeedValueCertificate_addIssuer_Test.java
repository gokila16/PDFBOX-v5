package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import java.util.List;

public class PDSeedValueCertificate_addIssuer_Test
{
    // Assuming PDSeedValueCertificate has a default constructor that initializes its COSDictionary
    // and a getCOSObject() method to access it, as implied by the test plan.

    @Test
    void addIssuerWhenNoExistingIssuerArray() throws Exception
    {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        COSDictionary dictionary = instance.getCOSObject();
        byte[] issuer = "test_issuer_bytes".getBytes();
        COSString expectedCosString = new COSString(issuer);

        // Method calls:
        instance.addIssuer(issuer);

        // Assertions:
        COSArray result = (COSArray) dictionary.getItem(COSName.ISSUER);
        Assertions.assertNotNull(result);
        List<String> stringList = result.toCOSStringStringList();
        Assertions.assertEquals(1, stringList.size());
        Assertions.assertEquals(expectedCosString.getString(), stringList.get(0));
    }

    @Test
    void addIssuerWhenExistingIssuerArrayPresent() throws Exception
    {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        COSDictionary dictionary = instance.getCOSObject();
        COSArray existingArray = new COSArray();
        byte[] initialIssuerBytes = "initial_issuer".getBytes();
        COSString initialCosString = new COSString(initialIssuerBytes);
        existingArray.add(initialCosString);
        dictionary.setItem(COSName.ISSUER, existingArray);
        byte[] newIssuerBytes = "new_issuer_bytes".getBytes();
        COSString newCosString = new COSString(newIssuerBytes);

        // Method calls:
        instance.addIssuer(newIssuerBytes);

        // Assertions:
        COSArray result = (COSArray) dictionary.getItem(COSName.ISSUER);
        Assertions.assertSame(existingArray, result);
        List<String> stringList = result.toCOSStringStringList();
        Assertions.assertEquals(2, stringList.size());
        Assertions.assertEquals(initialCosString.getString(), stringList.get(0));
        Assertions.assertEquals(newCosString.getString(), stringList.get(1));
    }

    @Test
    void addEmptyIssuerBytes() throws Exception
    {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        COSDictionary dictionary = instance.getCOSObject();
        byte[] issuer = new byte[0];
        COSString expectedCosString = new COSString(issuer);

        // Method calls:
        instance.addIssuer(issuer);

        // Assertions:
        COSArray result = (COSArray) dictionary.getItem(COSName.ISSUER);
        Assertions.assertNotNull(result);
        List<String> stringList = result.toCOSStringStringList();
        Assertions.assertEquals(1, stringList.size());
        Assertions.assertEquals(expectedCosString.getString(), stringList.get(0));
    }
}