package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class COSDictionary_setName_Test {

    @Test
    public void setNameWithNonNullValueForInternedConstant() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = COSName.TYPE;
        String value = "Trans";

        // Method calls:
        dictionary.setName(key, value);

        // Assertions:
        assertNotNull(dictionary.getItem(key));
        assertTrue(dictionary.getItem(key) instanceof COSName);
        assertEquals(COSName.TRANS, dictionary.getItem(key));
    }

    @Test
    public void setNameWithNullValueNoExistingEntry() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = COSName.S;
        String value = null;

        // Method calls:
        dictionary.setName(key, value);

        // Assertions:
        assertNull(dictionary.getItem(key));
    }

    @Test
    public void setNameWithNonConstantStringValue() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = COSName.A;
        String value = "MyCustomValue";

        // Method calls:
        dictionary.setName(key, value);

        // Assertions:
        assertNotNull(dictionary.getItem(key));
        assertTrue(dictionary.getItem(key) instanceof COSName);
    }
}