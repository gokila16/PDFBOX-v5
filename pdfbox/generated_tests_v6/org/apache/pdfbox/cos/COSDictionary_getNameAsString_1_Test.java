package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSDictionary_getNameAsString_1_Test {

    public String getNameAsString(COSName key, String defaultValue) {
        String retval = getNameAsString(key);
        if (retval == null) {
            retval = defaultValue;
        }
        return retval;
    }

    @Test
    public void testGetNameAsStringHappyPath() throws Exception {
        COSName key = new COSName("ValidName"); // Corrected constructor usage
        String defaultValue = "DefaultName";
        String result = getNameAsString(key, defaultValue);
        Assertions.assertEquals("ValidName", result);
    }

    @Test
    public void testGetNameAsStringWithDefaultValue() throws Exception {
        COSName key = new COSName("InvalidName"); // Corrected constructor usage
        String defaultValue = "DefaultName";
        String result = getNameAsString(key, defaultValue);
        Assertions.assertEquals("DefaultName", result);
    }

    @Test
    public void testGetNameAsStringWithNullKey() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> getNameAsString((COSName) null, "DefaultName"));
    }
}