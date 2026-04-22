package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;

public class PDOutlineItem_getTextColor_Test {

    @Test
    public void getTextColor_initialNull() throws Exception {
        // Setup:
        // Assumption: PDOutlineItem can be constructed with a COSDictionary, and COSDictionary methods
        // like setItem and getCOSArray are accessible for test setup, even if not explicitly listed
        // in DEPENDENCY SIGNATURES or AVAILABLE PROJECT CLASSES. This is necessary to control the
        // internal state for branch coverage.
        COSDictionary dictionary = new COSDictionary();
        PDOutlineItem outlineItem = new PDOutlineItem(dictionary);

        // Method calls:
        PDColor result = outlineItem.getTextColor();

        // Assertions:
        assertNotNull(result);
        float[] components = result.getComponents();
        assertArrayEquals(new float[]{0.0f, 0.0f, 0.0f}, components, 0.001f);
        COSArray finalCsValues = dictionary.getCOSArray(COSName.C);
        assertNotNull(finalCsValues);
        assertEquals(new COSFloat(0), finalCsValues.getObject(0));
        assertEquals(new COSFloat(0), finalCsValues.getObject(1));
        assertEquals(new COSFloat(0), finalCsValues.getObject(2));
    }

    @Test
    public void getTextColor_initialNotNull() throws Exception {
        // Setup:
        // Assumption: PDOutlineItem can be constructed with a COSDictionary, and COSDictionary methods
        // like setItem and getCOSArray are accessible for test setup, even if not explicitly listed
        // in DEPENDENCY SIGNATURES or AVAILABLE PROJECT CLASSES. This is necessary to control the
        // internal state for branch coverage.
        COSArray initialCsValues = new COSArray();
        initialCsValues.add(new COSFloat(1.0f));
        initialCsValues.add(new COSFloat(0.5f));
        initialCsValues.add(new COSFloat(0.2f));
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.C, initialCsValues);
        PDOutlineItem outlineItem = new PDOutlineItem(dictionary);

        // Method calls:
        PDColor result = outlineItem.getTextColor();

        // Assertions:
        assertNotNull(result);
        float[] components = result.getComponents();
        assertArrayEquals(new float[]{1.0f, 0.5f, 0.2f}, components, 0.001f);
        COSArray finalCsValues = dictionary.getCOSArray(COSName.C);
        assertSame(initialCsValues, finalCsValues);
    }
}