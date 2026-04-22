package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDSeedValueCertificate_addSubject_Test {

    @Test
    public void addSubject_happyPath() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        byte[] subject = new byte[0];
        instance.addSubject(subject);
        COSArray array = instance.getCOSArray(COSName.SUBJECT);
        Assertions.assertEquals(1, array.toCOSStringStringList().size());
    }

    @Test
    public void addSubject_multipleCalls() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        byte[] subject1 = new byte[0];
        byte[] subject2 = new byte[1];
        instance.addSubject(subject1);
        instance.addSubject(subject2);
        COSArray array = instance.getCOSArray(COSName.SUBJECT);
        Assertions.assertEquals(2, array.toCOSStringStringList().size());
    }

    @Test
    public void addSubject_nullInput() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        byte[] subject = null; 
        Assertions.assertThrows(NullPointerException.class, () -> instance.addSubject(subject));
    }
}