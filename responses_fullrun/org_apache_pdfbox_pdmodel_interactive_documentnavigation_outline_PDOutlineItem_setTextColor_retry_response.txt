package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import java.awt.Color;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNull;

public class PDOutlineItem_setTextColor_Test {

    @Test
    void setTextColor_validColor_setsCorrectRGBValues() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDOutlineItem pdOutlineItem = new PDOutlineItem(dictionary);
        Color textColor = Color.RED;

        // Method calls:
        pdOutlineItem.setTextColor(textColor);

        // Assertions:
        COSBase item = dictionary.getItem(COSName.C);
        assertNotNull(item);
        assertTrue(item instanceof COSArray);
        COSArray colorArray = (COSArray) item;

        // Verify elements at expected indices and their values
        COSFloat redFloat = (COSFloat) colorArray.getObject(0);
        COSFloat greenFloat = (COSFloat) colorArray.getObject(1);
        COSFloat blueFloat = (COSFloat) colorArray.getObject(2);

        assertNotNull(redFloat);
        assertNotNull(greenFloat);
        assertNotNull(blueFloat);

        assertEquals(1.0f, redFloat.floatValue(), 0.001f);
        assertEquals(0.0f, greenFloat.floatValue(), 0.001f);
        assertEquals(0.0f, blueFloat.floatValue(), 0.001f);

        // Verify that there are exactly 3 elements by asserting that accessing the 4th element (index 3)
        // throws an IndexOutOfBoundsException, as COSArray.getObject(index) does not return null for out-of-bounds.
        assertThrows(IndexOutOfBoundsException.class, () -> colorArray.getObject(3));
    }

    @Test
    void setTextColor_nullColor_throwsNullPointerException() {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDOutlineItem pdOutlineItem = new PDOutlineItem(dictionary);
        Color textColor = null;

        // Method calls:
        assertThrows(NullPointerException.class, () -> pdOutlineItem.setTextColor(textColor));
        // Assertions:
        // The assertThrows call verifies the expected exception.
    }
}