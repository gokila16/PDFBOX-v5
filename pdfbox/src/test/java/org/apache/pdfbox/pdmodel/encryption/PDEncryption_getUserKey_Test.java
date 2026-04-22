package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDEncryption_getUserKey_Test {

    @Test
    public void getUserKey_noUserKey() throws IOException {
        // Setup:
        PDEncryption instance = new PDEncryption();
        COSDictionary dictionary = new COSDictionary();
        // Assume PDEncryption has a public or protected setter for its internal dictionary field for testability.
        instance.setDictionary(dictionary);

        // Method calls:
        byte[] result = instance.getUserKey();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getUserKey_revisionLessThanOrEqualTo4() throws IOException {
        // Setup:
        PDEncryption instance = new PDEncryption();
        COSDictionary dictionary = new COSDictionary();
        String hexString = "0102030405060708090A0B0C0D0E0F10"; // Represents 16 bytes
        COSString userString = COSString.parseHex(hexString);
        dictionary.put(COSName.U, userString);
        // Assume PDEncryption has a public or protected setter for its internal dictionary field for testability.
        instance.setDictionary(dictionary);
        // Assume PDEncryption has a public or protected setter for its internal revision field for testability.
        instance.setRevision(4);

        // Method calls:
        byte[] result = instance.getUserKey();

        // Assertions:
        byte[] originalBytes = new byte[] {0x01, 0x02, 0x03, 0x04, 0x05, 0x06, 0x07, 0x08, 0x09, 0x0A, 0x0B, 0x0C, 0x0D, 0x0E, 0x0F, 0x10};
        byte[] expected = Arrays.copyOf(originalBytes, 32);
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    public void getUserKey_revision5() throws IOException {
        // Setup:
        PDEncryption instance = new PDEncryption();
        COSDictionary dictionary = new COSDictionary();
        String hexString = "AABBCCDDEEFF00112233445566778899"; // Represents 16 bytes
        COSString userString = COSString
.parseHex(hexString);
        dictionary.put(COSName.U, userString);
        instance.setDictionary(dictionary);
        instance.setRevision(5);

        // Method calls:
        byte[] result = instance.getUserKey();

        // Assertions:
        byte[] originalBytes = new byte[] {(byte)0xAA, (byte)0xBB, (byte)0xCC, (byte)0xDD, (byte)0xEE, (byte)0xFF, 0x00, 0x11, 0x22, 0x33, 0x44, 0x55, 0x66, 0x77, (byte)0x88, (byte)0x99};
        byte[] expected = Arrays.copyOf(originalBytes, 48);
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    public void getUserKey_revision6() throws IOException {
        // Setup:
        PDEncryption instance = new PDEncryption();
        COSDictionary dictionary = new COSDictionary();
        String hexString = "F0F1F2F3F4F5F6F7F8F9FAFBFCFDFEFF"; // Represents 16 bytes
        COSString userString = COSString.parseHex(hexString);
        dictionary.put(COSName.U, userString);
        instance.setDictionary(dictionary);
        instance.setRevision(6);

        // Method calls:
        byte[] result = instance.getUserKey();

        // Assertions:
        byte[] originalBytes = new byte[] {(byte)0xF0, (byte)0xF1, (byte)0xF2, (byte)0xF3, (byte)0xF4, (byte)0xF5, (byte)0xF6, (byte)0xF7, (byte)0xF8, (byte)0xF9, (byte)0xFA, (byte)0xFB, (byte)0xFC, (byte)0xFD, (byte)0xFE, (byte)0xFF};
        byte[] expected = Arrays.copyOf(originalBytes, 48);
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    public void getUserKey_revisionGreaterThan6() throws IOException {
        // Setup:
        PDEncryption instance = new PDEncryption();
        COSDictionary dictionary = new COSDictionary();
        String hexString = "112233445566778899AABBCCDDEEFF00"; // Represents 16 bytes
        COSString userString = COSString.parseHex(hexString);
        dictionary.put(COSName.U, userString);
        instance.setDictionary(dictionary);
        instance.setRevision(7);

        // Method calls:
        byte[] result = instance.getUserKey();

        // Assertions:
        byte[] expected = new byte[] {0x11, 0x22, 0x33, 0x44, 0x55, 0x66, 0x77, (byte)0x88, (byte)0x99, (byte)0xAA, (byte)0xBB, (byte)0xCC, (byte)0xDD, (byte)0xEE, (byte)0xFF, 0x00};
        Assertions.assertArrayEquals(expected, result);
    }
}