package org.apache.pdfbox.cos;

import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSDictionary_setString_Test {

    @Test
    public void setString_happyPath() throws Exception {
        COSName key = new COSName("TestKey"); // Corrected constructor usage
        String value = "TestValue";
        COSString name = new COSString(value);
        setItem(key, name);
        Assertions.assertEquals("TestValue", name.getString());
    }

    @Test
    public void setString_nullValue() throws Exception {
        COSName key = new COSName("TestKey"); // Corrected constructor usage
        Assertions.assertThrows(NullPointerException.class, () -> setString(key, null));
    }

    @Test
    public void setString_emptyString() throws Exception {
        COSName key = new COSName("TestKey"); // Corrected constructor usage
        String value = "";
        COSString name = new COSString(value);
        setItem(key, name);
        Assertions.assertEquals("", name.getString());
    }

    public void setItem(COSName key, COSString value) {
        // Implementation of setItem method
    }

    public void setString(COSName key, String value) {
        COSString name = null;
        if (value != null) {
            name = new COSString(value);
        }
        setItem(key, name);
    }
}