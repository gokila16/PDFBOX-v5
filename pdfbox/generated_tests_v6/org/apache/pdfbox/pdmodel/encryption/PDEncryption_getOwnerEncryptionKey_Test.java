package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDEncryption_getOwnerEncryptionKey_Test {

    @Test
    public void getOwnerEncryptionKeyReturns32ByteArrayWhenOwnerEncryptionKeyExists() throws IOException {
        COSString ownerEncryptionKey = COSString.parseHex("0123456789ABCDEF0123456789ABCDEF01234567");
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.OE, ownerEncryptionKey);
        PDEncryption instance = new PDEncryption(dictionary);
        byte[] result = instance.getOwnerEncryptionKey();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(32, result.length);
    }

    @Test
    public void getOwnerEncryptionKeyReturnsNullWhenOwnerEncryptionKeyDoesNotExist() throws IOException {
        COSDictionary dictionary = new COSDictionary();
        PDEncryption instance = new PDEncryption(dictionary);
        byte[] result = instance.getOwnerEncryptionKey();
        Assertions.assertNull(result);
    }

    @Test
    public void getOwnerEncryptionKeyThrowsIOExceptionWhenDataAccessErrorOccurs() throws IOException {
        COSDictionary dictionary = new COSDictionary() {
            @Override
            public COSString getDictionaryObject(COSName key) {
                throw new IOException("Data access error");
            }
        };
        PDEncryption instance = new PDEncryption(dictionary);
        Assertions.assertThrows(IOException.class, () -> instance.getOwnerEncryptionKey());
    }
}