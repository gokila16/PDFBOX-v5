package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDCryptFilterDictionary_isEncryptMetaData_Test {

    @Test
    public void isEncryptMetaDataReturnsTrueWhenExplicitlyTrue() throws Exception {
        // Setup:
        PDCryptFilterDictionary instance = new PDCryptFilterDictionary();
        COSDictionary dictionary = instance.getCOSObject();
        COSBoolean cosBooleanTrue = COSBoolean.TRUE;
        dictionary.setItem(COSName.ENCRYPT_META_DATA, cosBooleanTrue);
        
        // Method calls:
        boolean result = instance.isEncryptMetaData();
        
        // Assertions:
        Assertions.assertEquals(true, result);
    }

    @Test
    public void isEncryptMetaDataReturnsFalseWhenExplicitlyFalse() throws Exception {
        // Setup:
        PDCryptFilterDictionary instance = new PDCryptFilterDictionary();
        COSDictionary dictionary = instance.getCOSObject();
        COSBoolean cosBooleanFalse = COSBoolean.FALSE;
        dictionary.setItem(COSName.ENCRYPT_META_DATA, cosBooleanFalse);
        
        // Method calls:
        boolean result = instance.isEncryptMetaData();
        
        // Assertions:
        Assertions.assertEquals(false, result);
    }

    @Test
    public void isEncryptMetaDataReturnsTrueWhenNotPresent() throws Exception {
        // Setup:
        PDCryptFilterDictionary instance = new PDCryptFilterDictionary();
        // The dictionary is empty by default, so ENCRYPT_META_DATA is not present.
        
        // Method calls:
        boolean result = instance.isEncryptMetaData();
        
        // Assertions:
        Assertions.assertEquals(true, result);
    }

    @Test
    public void isEncryptMetaDataReturnsTrueWhenNotCOSBoolean() throws Exception {
        // Setup:
        PDCryptFilterDictionary instance = new PDCryptFilterDictionary();
        COSDictionary dictionary = instance.getCOSObject();
        COSName cosNameA = COSName.A; // Using a COSName as a non-boolean COSBase
        dictionary.setItem(COSName.ENCRYPT_META_DATA, cosNameA);
        
        // Method calls:
        boolean result = instance.isEncryptMetaData();
        
        // Assertions:
        Assertions.assertEquals(true, result);
    }
}