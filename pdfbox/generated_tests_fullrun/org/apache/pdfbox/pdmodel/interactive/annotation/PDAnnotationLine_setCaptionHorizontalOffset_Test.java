package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;

public class PDAnnotationLine_setCaptionHorizontalOffset_Test {

    @Test
    void setCaptionHorizontalOffset_initializesArrayWhenNotPresent() throws Exception {
        // Setup:
        PDAnnotationLine instance = new PDAnnotationLine();
        COSDictionary dictionary = instance.getCOSObject();
        float offset = 123.45f;

        // Method calls:
        instance.setCaptionHorizontalOffset(offset);

        // Assertions:
        COSArray result = dictionary.getCOSArray(COSName.CO);
        assertNotNull(result);
        float[] floatArray = result.toFloatArray();
        assertEquals(2, floatArray.length);
        assertEquals(offset, floatArray[0], 0.001f);
        assertEquals(0.0f, floatArray[1], 0.001f);
    }

    @Test
    void setCaptionHorizontalOffset_updatesExistingArray() throws Exception {
        // Setup:
        PDAnnotationLine instance = new PDAnnotationLine();
        COSDictionary dictionary = instance.getCOSObject();
        COSArray initialArray = new COSArray();
        initialArray.setFloatArray(new float[] { 10.0f, 20.0f });
        dictionary.setItem(COSName.CO, initialArray);
        float offset = 543.21f;

        // Method calls:
        instance.setCaptionHorizontalOffset(offset);

        // Assertions:
        COSArray result = dictionary.getCOSArray(COSName.CO);
        assertSame(initialArray, result);
        float[] floatArray = result.toFloatArray();
        assertEquals(2, floatArray.length);
        assertEquals(offset, floatArray[0], 0.001f);
        assertEquals(20.0f, floatArray[1], 0.001f);
    }
}