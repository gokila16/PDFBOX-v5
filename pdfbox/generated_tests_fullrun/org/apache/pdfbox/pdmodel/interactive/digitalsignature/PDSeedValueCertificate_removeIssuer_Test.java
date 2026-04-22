package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

import java.util.ArrayList;
import java.util.List;

public class PDSeedValueCertificate_removeIssuer_Test {

    @Test
    void removeIssuerWhenNoIssuersArrayExists() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        byte[] issuer = new byte[0];
        // Fix: PDSeedValueCertificate does not have getCOSDictionary().
        // It is a COSObjectable, so its underlying dictionary can be accessed via getCOSObject().
        COSDictionary dictionary = (COSDictionary) instance.getCOSObject();

        // Method calls:
        instance.removeIssuer(issuer);

        // Assertions:
        Assertions.assertNull(dictionary.getItem(COSName.ISSUER));
    }

    @Test
    void removeExistingIssuer() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        byte[] issuer1 = new byte[]{1, 2, 3};
        byte[] issuer2 = new byte[]{4, 5, 6};
        // Fix: setIssuer expects a List<byte[]>, not a single byte[].
        List<byte[]> initialIssuers = new ArrayList<>();
        initialIssuers.add(issuer1);
        initialIssuers.add(issuer2);
        instance.setIssuer(initialIssuers);
        // Fix: PDSeedValueCertificate does not have getCOSDictionary().
        // It is a COSObjectable, so its underlying dictionary can be accessed via getCOSObject().
        COSDictionary dictionary = (COSDictionary) instance.getCOSObject();

        // Method calls:
        instance.removeIssuer(issuer1);

        // Assertions:
        COSArray arrayAfterRemoval = (COSArray) dictionary.getItem(COSName.ISSUER);
        Assertions.assertNotNull(arrayAfterRemoval); // Ensure the array itself is not removed from the dictionary
        Assertions.assertEquals(-1, arrayAfterRemoval.indexOf(new COSString(issuer1)));
        Assertions.assertNotEquals(-1, arrayAfterRemoval.indexOf(new COSString(issuer2)));
    }

    @Test
    void removeNonExistingIssuer() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        byte[] existingIssuer = new byte[]{1, 2, 3};
        byte[] nonExistingIssuer = new byte[]{7, 8, 9};
        // Fix: setIssuer expects a List<byte[]>, not a single byte[].
        List<byte[]> initialIssuers = new ArrayList<>();
        initialIssuers.add(existingIssuer);
        instance.setIssuer(initialIssuers);
        // Fix: PDSeedValueCertificate does not have getCOSDictionary().
        // It is a COSObjectable, so its underlying dictionary can be accessed via getCOSObject().
        COSDictionary dictionary = (COSDictionary) instance.getCOSObject();

        // Method calls:
        instance.removeIssuer(nonExistingIssuer);

        // Assertions:
        COSArray arrayAfterRemoval = (COSArray) dictionary.getItem(COSName.ISSUER);
        Assertions.assertNotNull(arrayAfterRemoval); // Ensure the array itself is not removed from the dictionary
        Assertions.assertNotEquals(-1, arrayAfterRemoval.indexOf(new COSString(existingIssuer)));
        Assertions.assertEquals(-1, arrayAfterRemoval.indexOf(new COSString(nonExistingIssuer)));
    }
}