package org.apache.pdfbox.cos;

import org.apache.pdfbox.pdmodel.common.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSDictionary_getString_Test {

    private final COSDictionary instance = new COSDictionary();

    @Test
    public void happyPathTest() throws Exception {
        COSName key = new COSName("validKey");
        COSString expectedValue = new COSString("expectedString");
        instance.setItem(key, expectedValue);
        String retval = instance.getString(key);
        Assertions.assertEquals("expectedString", retval);
    }

    @Test
    public void keyNotFoundTest() throws Exception {
        COSName key = new COSName("nonExistentKey");
        String retval = instance.getString(key);
        Assertions.assertNull(retval);
    }

    @Test
    public void nullKeyTest() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> instance.getString((COSName) null));
    }
}