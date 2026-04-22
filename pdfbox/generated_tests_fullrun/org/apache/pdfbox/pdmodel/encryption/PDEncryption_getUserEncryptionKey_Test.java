package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDEncryption_getUserEncryptionKey_Test
{
    @Test
    public void ueKeyExistsAndIsCosString32Bytes() throws IOException
    {
        COSDictionary dictionary = new COSDictionary();
        PDEncryption instance = new PDEncryption(dictionary);
        String hexString = "000102030405060708090A0B0C0D0E0F101112131415161718191A1B1C1D1E1F"; // 32 bytes
        COSString userEncryptionKey = COSString.parseHex(hexString);
        dictionary.setItem(COSName.UE, userEncryptionKey);
        byte[] expectedKeyBytes = new byte[32];
        for (int i = 0; i < 32; i++) { expectedKeyBytes[i] = (byte) i; }

        byte[] result = instance.getUserEncryptionKey();

        Assertions.assertNotNull(result);
        Assertions.assertEquals(32, result.length);
        Assertions.assertArrayEquals(expectedKeyBytes, result);
    }

    @Test
    public void ueKeyExistsAndIsCosStringShorterThan32Bytes() throws IOException
    {
        COSDictionary dictionary = new COSDictionary();
        PDEncryption instance = new PDEncryption(dictionary);
        String hexString = "01020304"; // 4 bytes
        COSString userEncryptionKey = COSString.parseHex(hexString);
        dictionary.setItem(COSName.UE, userEncryptionKey);
        byte[] expectedKeyBytes = new byte[32];
        expectedKeyBytes[0] = 0x01; expectedKeyBytes[1] = 0x02; expectedKeyBytes[2] = 0x03; expectedKeyBytes[3] = 0x04; // Rest are zeros by default

        byte[] result = instance.getUserEncryptionKey();

        Assertions.assertNotNull(result);
        Assertions.assertEquals(32, result.length);
        Assertions.assertArrayEquals(expectedKeyBytes, result);
    }

    @Test
    public void ueKeyExistsAndIsCosStringLongerThan32Bytes() throws IOException
    {
        COSDictionary dictionary = new COSDictionary();
        PDEncryption instance = new PDEncryption(dictionary);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 40; i++) { sb.append(String.format("%02X", i)); } // 40 bytes hex string
        String hexString = sb.toString();
        COSString userEncryptionKey = COSString.parseHex(hexString);
        dictionary.setItem(COSName.UE, userEncryptionKey);
        byte[] expectedKeyBytes = new byte[32];
        for (int i = 0; i < 32; i++) { expectedKeyBytes[i] = (byte) i; } // First 32 bytes

        byte[] result = instance.getUserEncryptionKey();

        Assertions.assertNotNull(result);
        Assertions.assertEquals(32, result.length);
        Assertions.assertArrayEquals(expectedKeyBytes, result);
    }

    @Test
    public void ueKeyDoesNotExist() throws IOException
    {
        COSDictionary dictionary = new COSDictionary();
        PDEncryption instance = new PDEncryption(dictionary); // Empty dictionary

        byte[] result = instance.getUserEncryptionKey();

        Assertions.assertNull(result);
    }

    @Test
    public void ueKeyIsNull() throws IOException
    {
        COSDictionary dictionary = new COSDictionary();
        PDEncryption instance = new PDEncryption(dictionary);
        dictionary.setItem(COSName.UE, (COSString) null); // Explicitly set to null

        byte[] result = instance.getUserEncryptionKey();

        Assertions.assertNull(result);
    }

    @Test
    public void ueKeyIsWrongType() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        PDEncryption instance = new PDEncryption(dictionary);
        COSArray wrongTypeObject = new COSArray();
        dictionary.setItem(COSName.UE, wrongTypeObject);

        Assertions.assertThrows(ClassCastException.class, () -> instance.getUserEncryptionKey());
    }
}