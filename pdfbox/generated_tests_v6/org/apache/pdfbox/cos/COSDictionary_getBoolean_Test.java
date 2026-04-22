package org.apache.pdfbox.cos;

import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSDictionary_getBoolean_Test {

    private COSDictionary dictionary;

    public COSDictionary_getBoolean_Test() {
        // Initialize the dictionary here if needed
        dictionary = new COSDictionary();
    }

    @Test
    public void testGetBooleanReturnsTrueForCOSBooleanTrue() throws Exception {
        COSName firstKey = new COSName("key1");
        COSName secondKey = new COSName("key2");
        COSBoolean cosBooleanTrue = COSBoolean.TRUE;
        dictionary.setItem(firstKey, cosBooleanTrue);
        dictionary.setItem(secondKey, cosBooleanTrue);
        
        boolean result = dictionary.getBoolean(firstKey, secondKey, false);
        Assertions.assertTrue(result);
    }

    @Test
    public void testGetBooleanReturnsFalseForCOSBooleanFalse() throws Exception {
        COSName firstKey = new COSName("key1");
        COSName secondKey = new COSName("key2");
        COSBoolean cosBooleanFalse = COSBoolean.FALSE;
        dictionary.setItem(firstKey, cosBooleanFalse);
        dictionary.setItem(secondKey, cosBooleanFalse);
        
        boolean result = dictionary.getBoolean(firstKey, secondKey, true);
        Assertions.assertFalse(result);
    }

    @Test
    public void testGetBooleanReturnsDefaultValueForNullEntry() throws Exception {
        COSName firstKey = new COSName("key1");
        COSName secondKey = new COSName("key2");
        
        boolean result = dictionary.getBoolean(firstKey, secondKey, true);
        Assertions.assertTrue(result);  // Assuming default value is true. Adjust based on actual default value.
    }
}