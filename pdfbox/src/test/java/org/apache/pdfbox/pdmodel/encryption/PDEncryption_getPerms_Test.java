package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDEncryptionGetPermsTest {

    @Test
    void getPermsReturnsByteArrayWhenPermsEntryExistsAndIsCOSString() throws IOException {
        // Setup:
        PDEncryption instance = new PDEncryption();
        COSDictionary dictionary = (COSDictionary) instance.getCOSObject();
        byte[] expectedPermsBytes = new byte[] { 0x01, 0x02, 0x03, 0x04, 0x05, 0x06, 0x07, 0x08, 0x09, 0x0A, 0x0B, 0x0C, 0x0D, 0x0E, 0x0F, 0x10 };
        COSString permsCosString = new COSString(expectedPermsBytes);
        dictionary.put(COSName.PERMS, permsCosString);

        // Method calls:
        byte[] actualPerms = instance.getPerms();

        // Assertions:
        Assertions.assertNotNull(actualPerms);
        Assertions.assertArrayEquals(expectedPermsBytes, actualPerms);
    }

    @Test
    void getPermsReturnsNullWhenPermsEntryDoesNotExist() throws IOException {
        // Setup:
        PDEncryption instance = new PDEncryption();
        // dictionary is implicitly empty or does not contain COSName.PERMS by default

        // Method calls:
        byte[] actualPerms = instance.getPerms();

        // Assertions:
        Assertions.assertNull(actualPerms);
    }

    @Test
    void getPermsReturnsNullWhenPermsEntryExistsButIsNotCOSString() throws IOException {
        // Setup:
        PDEncryption instance = new PDEncryption();
        COSDictionary dictionary = (COSDictionary) instance.getCOSObject();
        COSArray permsCosArray = new COSArray();
        dictionary.put(COSName.PERMS, permsCosArray);

        // Method calls:
        byte[] actualPerms = instance.getPerms();

        // Assertions:
        Assertions.assertNull(actualPerms);
    }
}