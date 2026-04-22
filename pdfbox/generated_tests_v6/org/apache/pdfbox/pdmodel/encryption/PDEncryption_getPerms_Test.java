package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDEncryption_getPerms_Test {

    @Test
    void happyPathGetPerms() throws IOException {
        COSString permsCosString = COSString.parseHex("00112233445566778899aabbccddeeff");
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.PERMS, permsCosString);
        PDEncryption instance = new PDEncryption();
        byte[] perms = instance.getPerms();
        Assertions.assertNotNull(perms);
        Assertions.assertEquals(16, perms.length);
        Assertions.assertArrayEquals(new byte[]{0, 17, 34, 51, 68, 85, 102, 119, 136, 153, -112, -99, -86, -73, -60, -47}, perms);
    }

    @Test
    void noPermsEntry() throws IOException {
        COSDictionary dictionary = new COSDictionary();
        PDEncryption instance = new PDEncryption();
        byte[] perms = instance.getPerms();
        Assertions.assertNull(perms);
    }

    @Test
    void ioExceptionOnAccess() throws IOException {
        // TODO: Setup a scenario that causes an IOException (e.g., using a mock or a specific state of the dictionary).
        PDEncryption instance = new PDEncryption();
        Assertions.assertThrows(IOException.class, () -> instance.getPerms());
    }
}