package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;

public class PDAnnotationFreeText_setRectDifferences_Test {

    @Test
    public void setRectDifferences_validFloatsSetsRDEntry() throws Exception {
        // Setup:
        PDAnnotationFreeText instance = new PDAnnotationFreeText();
        float differenceLeft = 10.5f;
        float differenceTop = 20.1f;
        float differenceRight = 30.9f;
        float differenceBottom = 40.2f;

        // Method calls:
        instance.setRectDifferences(differenceLeft, differenceTop, differenceRight, differenceBottom);
        COSDictionary dictionary = instance.getCOSObject();
        COSBase rdEntry = dictionary.getItem(COSName.RD);

        // Assertions:
        assertNotNull(rdEntry, "The /RD entry should not be null.");
        assertTrue(rdEntry instanceof COSArray, "The /RD entry should be a COSArray.");
        COSArray margins = (COSArray) rdEntry;
        COSFloat floatLeft = (COSFloat) margins.getObject(0);
        assertEquals(differenceLeft, floatLeft.floatValue(), 0.001f, "The first element should be differenceLeft.");
        COSFloat floatTop = (COSFloat) margins.getObject(1);
        assertEquals(differenceTop, floatTop.floatValue(), 0.001f, "The second element should be differenceTop.");
        COSFloat floatRight = (COSFloat) margins.getObject(2);
        assertEquals(differenceRight, floatRight.floatValue(), 0.001f, "The third element should be differenceRight.");
        COSFloat floatBottom = (COSFloat) margins.getObject(3);
        assertEquals(differenceBottom, floatBottom.floatValue(), 0.001f, "The fourth element should be differenceBottom.");
        assertThrows(IndexOutOfBoundsException.class, () -> margins.getObject(4), "Accessing index 4 should throw IndexOutOfBoundsException, indicating array size is 4.");
    }
}