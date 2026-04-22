package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDEncryption_getUserKey_Test {

    @Test
    void testGetUserKeyHappyPath() throws IOException {
        COSString userKey = COSString.parseHex("0123456789abcdef0123456789abcdef01234567");
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.U, userKey);
        PDEncryption instance = new PDEncryption();
        instance.dictionary = dictionary; // Set the dictionary for the instance
        byte[] result = instance.getUserKey();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(32, result.length);
    }

    @Test
    void testGetUserKeyRevision5() throws IOException {
        COSString userKey = COSString.parseHex("0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef");
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.U, userKey);
        PDEncryption instance = new PDEncryption();
        instance.dictionary = dictionary; // Set the dictionary for the instance
        byte[] result = instance.getUserKey();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(48, result.length);
    }

    @Test
    void testGetUserKeyThrowsIOException() throws IOException {
        PDEncryption instance = new PDEncryption();
        instance.dictionary = new COSDictionary(); // Set an empty dictionary to trigger IOException
        Assertions.assertThrows(IOException.class, () -> instance.getUserKey());
    }
}