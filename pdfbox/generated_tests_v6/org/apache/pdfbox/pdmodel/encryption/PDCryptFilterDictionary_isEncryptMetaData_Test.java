package org.apache.pdfbox.pdmodel.encryption;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDCryptFilterDictionary_isEncryptMetaData_Test {

    @Test
    public void testIsEncryptMetaDataWhenCOSBooleanIsTrue() throws Exception {
        PDCryptFilterDictionary instance = new PDCryptFilterDictionary();
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.ENCRYPT_META_DATA, COSBoolean.TRUE);
        instance.setCOSObject(cosDictionary);
        Assertions.assertTrue(instance.isEncryptMetaData());
    }

    @Test
    public void testIsEncryptMetaDataWhenCOSBooleanIsFalse() throws Exception {
        PDCryptFilterDictionary instance = new PDCryptFilterDictionary();
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.ENCRYPT_META_DATA, COSBoolean.FALSE);
        instance.setCOSObject(cosDictionary);
        Assertions.assertFalse(instance.isEncryptMetaData());
    }

    @Test
    public void testIsEncryptMetaDataWhenNotSet() throws Exception {
        PDCryptFilterDictionary instance = new PDCryptFilterDictionary();
        COSDictionary cosDictionary = new COSDictionary();
        instance.setCOSObject(cosDictionary);
        Assertions.assertTrue(instance.isEncryptMetaData());
    }
}