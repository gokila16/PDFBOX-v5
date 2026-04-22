package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSBase; // Added for casting getCOSObject()

public class PDSeedValueCertificate_addSubject_Test {

    @Test
    public void addSubject_newArrayCreatedWithEmptySubject() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        byte[] subject = new byte[0];

        // Method calls:
        instance.addSubject(subject);

        // Assertions:
        COSDictionary actualDictionary = (COSDictionary) instance.getCOSObject();
        COSArray actualArray = (COSArray) actualDictionary.getItem(COSName.SUBJECT);
        Assertions.assertNotNull(actualArray);
        Assertions.assertTrue(actualArray.getObject(0) instanceof COSString);
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> actualArray.getObject(1)); // Indirectly asserts size is 1
        COSString cosString = (COSString) actualArray.getObject(0);
        Assertions.assertEquals("", cosString.getString());
    }

    @Test
    public void addSubject_multipleCallsAddEmptySubjectsToArray() throws Exception {
        // Setup:
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        byte[] subject1 = new byte[0];
        byte[] subject2 = new byte[0];

        // Method calls:
        instance.addSubject(subject1);
        instance.addSubject(subject2);

        // Assertions:
        COSDictionary actualDictionary = (COSDictionary) instance.getCOSObject();
        COSArray actualArray = (COSArray) actualDictionary.getItem(COSName.SUBJECT);
        Assertions.assertNotNull(actualArray);
        Assertions.assertTrue(actualArray.getObject(0) instanceof COSString);
        Assertions.assertTrue(actualArray.getObject(1) instanceof COSString);
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> actualArray.getObject(2)); // Indirectly asserts size is 2
        COSString cosString1 = (COSString) actualArray.getObject(0);
        COSString cosString2 = (COSString) actualArray.getObject(1);
        Assertions.assertEquals("", cosString1.getString());
        Assertions.assertEquals("", cosString2.getString());
    }
}