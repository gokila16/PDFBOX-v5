package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDEncryption_getCryptFilterDictionary_Test {

    @Test
    public void testGetCryptFilterDictionary_HappyPath() throws Exception {
        COSDictionary cfDict = new COSDictionary();
        COSDictionary cryptDict = new COSDictionary();
        cfDict.setItem(COSName.CF, cryptDict);
        PDEncryption instance = new PDEncryption();
        instance.setItem(COSName.CF, (COSObjectable) cfDict); // Cast to COSObjectable
        PDCryptFilterDictionary result = instance.getCryptFilterDictionary(COSName.CF);
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof PDCryptFilterDictionary);
    }

    @Test
    public void testGetCryptFilterDictionary_NonExistentFilter() throws Exception {
        COSDictionary cfDict = new COSDictionary();
        PDEncryption instance = new PDEncryption();
        instance.setItem(COSName.CF, (COSObjectable) cfDict); // Cast to COSObjectable
        PDCryptFilterDictionary result = instance.getCryptFilterDictionary(COSName.CF);
        Assertions.assertNull(result);
    }

    @Test
    public void testGetCryptFilterDictionary_NullInput() throws Exception {
        PDEncryption instance = new PDEncryption();
        Assertions.assertThrows(NullPointerException.class, () -> instance.getCryptFilterDictionary((COSName) null));
    }
}