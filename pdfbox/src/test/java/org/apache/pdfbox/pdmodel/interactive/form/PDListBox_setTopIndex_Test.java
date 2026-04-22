package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.form.PDListBox;

public class PDListBox_setTopIndex_Test {

    @Test
    void setTopIndexWithNonNullValue() throws Exception {
        // Setup:
        PDListBox instance = new PDListBox(/* PDAcroForm */null);
        COSDictionary cosObject = instance.getCOSObject();
        Integer topIndex = 123;

        // Method calls:
        instance.setTopIndex(topIndex);

        // Assertions:
        assertEquals(123, cosObject.getInt(COSName.TI));
        assertTrue(cosObject.containsKey(COSName.TI));
    }

    @Test
    void setTopIndexWithNullValue() throws Exception {
        // Setup:
        PDListBox instance = new PDListBox(/* PDAcroForm */null);
        COSDictionary cosObject = instance.getCOSObject();
        cosObject.setInt(COSName.TI, 999); // Pre-set a value to ensure removal
        Integer topIndex = null;

        // Method calls:
        instance.setTopIndex(topIndex);

        // Assertions:
        assertFalse(cosObject.containsKey(COSName.TI));
        assertNull(cosObject.getItem(COSName.TI));
    }
}