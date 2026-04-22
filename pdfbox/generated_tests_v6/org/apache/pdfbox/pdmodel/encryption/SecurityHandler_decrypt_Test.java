package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class SecurityHandler_decrypt_Test {

    @Test
    void decryptArrayHappyPath() throws IOException {
        PublicKeySecurityHandler instance = new PublicKeySecurityHandler();
        COSBase obj = new COSArray();
        long objNum = 0L;
        long genNum = 0L;
        COSArray array = new COSArray();
        array.add(new COSString("testString1"));
        array.add(new COSString("testString2"));
        instance.decrypt(array, objNum, genNum);
        Assertions.assertNotNull(array);
        Assertions.assertEquals(2, array.toCOSStringStringList().size());
    }

    @Test
    void decryptDictionaryWithCOSString() throws IOException {
        PublicKeySecurityHandler instance = new PublicKeySecurityHandler();
        COSBase obj = new COSDictionary();
        long objNum = 0L;
        long genNum = 0L;
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.getPDFName("key"), new COSString("testString"));
        instance.decrypt(dictionary, objNum, genNum);
        Assertions.assertNotNull(dictionary);
        Assertions.assertEquals("testString", dictionary.getString(COSName.getPDFName("key")));
    }

    @Test
    void decryptWithNullInput() throws Exception {
        PublicKeySecurityHandler instance = new PublicKeySecurityHandler();
        long objNum = 0L;
        long genNum = 0L;
        Assertions.assertThrows(NullPointerException.class, () -> instance.decrypt((COSBase) null, objNum, genNum));
    }
}