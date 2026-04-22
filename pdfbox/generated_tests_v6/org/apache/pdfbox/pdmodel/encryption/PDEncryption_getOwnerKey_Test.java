package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDEncryption_getOwnerKey_Test {

    @Test
    void testGetOwnerKeyHappyPath() throws IOException {
        COSString owner = COSString.parseHex("00000000000000000000000000000000"); // Example hex string for owner key
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.O, owner);
        PDEncryption instance = new PDEncryption();
        instance.setDictionary(dictionary); // Assuming a method to set the dictionary exists
        byte[] result = instance.getOwnerKey();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(32, result.length);
    }

    @Test
    void testGetOwnerKeyRevision5() throws IOException {
        COSString owner = COSString.parseHex("00000000000000000000000000000000000000000000000000"); // Example hex string for owner key
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.O, owner);
        PDEncryption instance = new PDEncryption();
        instance.setDictionary(dictionary); // Assuming a method to set the dictionary exists
        instance.setRevision(5); // Assuming a method to set the revision exists
        byte[] result = instance.getOwnerKey();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(48, result.length);
    }

    @Test
    void testGetOwnerKeyThrowsIOException() throws IOException {
        PDEncryption instance = new PDEncryption();
        instance.setDictionary((COSDictionary) null); // Assuming a method to set the dictionary exists
        Assertions.assertThrows(IOException.class, () -> instance.getOwnerKey());
    }
}