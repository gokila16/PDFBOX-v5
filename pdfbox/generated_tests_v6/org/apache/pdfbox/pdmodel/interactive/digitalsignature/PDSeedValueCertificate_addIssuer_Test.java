package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDSeedValueCertificate_addIssuer_Test {

    @Test
    public void addIssuer_happyPath() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        byte[] issuer = new byte[0];
        instance.addIssuer(issuer);
        Assertions.assertEquals(1, instance.getCOSArray(COSName.ISSUER).size());
        Assertions.assertArrayEquals(issuer, ((COSString) instance.getCOSArray(COSName.ISSUER).getObject(0)).getString().getBytes());
    }

    @Test
    public void addIssuer_edgeCase_emptyIssuer() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        byte[] issuer = new byte[0];
        instance.addIssuer(issuer);
        Assertions.assertEquals(1, instance.getCOSArray(COSName.ISSUER).size());
        Assertions.assertArrayEquals(issuer, ((COSString) instance.getCOSArray(COSName.ISSUER).getObject(0)).getString().getBytes());
    }

    @Test
    public void addIssuer_nullIssuer() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        byte[] issuer = null; // TODO: No construction provided for null issuer
        Assertions.assertThrows(NullPointerException.class, () -> instance.addIssuer(issuer));
    }
}