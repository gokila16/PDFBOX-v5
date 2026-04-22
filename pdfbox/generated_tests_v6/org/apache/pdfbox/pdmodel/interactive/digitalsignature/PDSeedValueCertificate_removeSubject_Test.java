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

public class PDSeedValueCertificate_removeSubject_Test {

    private class PDSeedValueCertificate {
        private COSDictionary dictionary = new COSDictionary();

        public void removeSubject(byte[] subject) {
            COSArray array = dictionary.getCOSArray(COSName.SUBJECT);
            if (array != null) {
                array.remove(new COSString(subject));
            }
        }
    }

    @Test
    public void removeSubject_happyPath() throws Exception {
        COSArray array = new COSArray();
        COSDictionary dictionary = new COSDictionary();
        dictionary.set(COSName.SUBJECT, array);
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        byte[] subject = new byte[0]; // Assuming this subject is already in the array
        array.add(new COSString(subject)); // Adding the subject to the array
        instance.removeSubject(subject);
        Assertions.assertFalse(array.indexOf(new COSString(subject)) >= 0, "Subject should be removed from the array");
    }

    @Test
    public void removeSubject_subjectNotFound() throws Exception {
        COSArray array = new COSArray();
        COSDictionary dictionary = new COSDictionary();
        dictionary.set(COSName.SUBJECT, array);
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        byte[] subject = new byte[0]; // Subject not added to the array
        instance.removeSubject(subject);
        Assertions.assertEquals(0, array.indexOf(new COSString(subject)), "Array size should remain unchanged when subject is not found");
    }

    @Test
    public void removeSubject_nullInput() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        byte[] subject = null; // Null input
        Assertions.assertThrows(NullPointerException.class, () -> instance.removeSubject(subject));
    }
}