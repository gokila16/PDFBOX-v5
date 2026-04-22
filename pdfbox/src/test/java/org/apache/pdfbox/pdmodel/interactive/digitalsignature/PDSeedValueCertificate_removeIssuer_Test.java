package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;

public class PDSeedValueCertificate_removeIssuer_Test {

    @Test
    public void removeIssuer_arrayIsNull() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        byte[] issuer = new byte[0];
        COSDictionary dictionary = instance.getCOSObject();
        // dictionary is empty by default, so getCOSArray(COSName.ISSUER) will return null.

        // Method calls:
        instance.removeIssuer(issuer);

        // Assertions:
        assertNull(dictionary.getCOSArray(COSName.ISSUER));
    }

    @Test
    public void removeIssuer_issuerPresentInArray() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        COSDictionary dictionary = instance.getCOSObject();
        COSArray issuerArray = new COSArray();
        byte[] issuer = new byte[0];
        COSString targetIssuerString = new COSString(issuer);
        issuerArray.add(targetIssuerString);
        dictionary.setItem(COSName.ISSUER, issuerArray);

        // Method calls:
        instance.removeIssuer(issuer);

        // Assertions:
        COSArray updatedArray = dictionary.getCOSArray(COSName.ISSUER);
        assertNotNull(updatedArray);
        assertEquals(-1, updatedArray.indexOf(targetIssuerString));
    }

    @Test
    public void removeIssuer_issuerNotPresentInArray() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        COSDictionary dictionary = instance.getCOSObject();
        COSArray issuerArray = new COSArray();
        byte[] issuer = new byte[0];
        COSString otherIssuerString = new COSString("some_other_issuer".getBytes());
        issuerArray.add(otherIssuerString);
        dictionary.setItem(COSName.ISSUER, issuerArray);

        // Method calls:
        instance.removeIssuer(issuer);

        // Assertions:
        COSArray updatedArray = dictionary.getCOSArray(COSName.ISSUER);
        assertNotNull(updatedArray);
        assertEquals(0, updatedArray.indexOf(otherIssuerString)); // Ensure the other issuer is still there
        assertEquals(-1, updatedArray.indexOf(new COSString(issuer))); // Ensure the target issuer was not added/found
    }
}