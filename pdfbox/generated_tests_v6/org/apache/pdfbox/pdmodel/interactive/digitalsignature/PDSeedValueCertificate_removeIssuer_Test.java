package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDSeedValueCertificate_removeIssuer_Test {

    @Test
    public void removeIssuer_happyPath() throws Exception {
        COSArray array = new COSArray();
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.ISSUER, array);
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        byte[] issuer = new byte[0]; // Assuming this represents a valid issuer
        array.add(new COSString(issuer)); // Add issuer to the array
        instance.removeIssuer(issuer);
        Assertions.assertFalse(array.indexOf(new COSString(issuer)) >= 0, "Issuer should be removed from the array.");
    }

    @Test
    public void removeIssuer_issuerNotPresent() throws Exception {
        COSArray array = new COSArray();
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.ISSUER, array);
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        byte[] issuer = new byte[0]; // Assuming this represents a valid issuer
        instance.removeIssuer(issuer);
        Assertions.assertEquals(0, array.toCOSStringStringList().size(), "Array should remain empty when issuer is not present.");
    }

    @Test
    public void removeIssuer_nullIssuer() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        byte[] issuer = (byte[]) null; // Cast null to byte[]
        Assertions.assertThrows(NullPointerException.class, () -> instance.removeIssuer(issuer));
    }
}