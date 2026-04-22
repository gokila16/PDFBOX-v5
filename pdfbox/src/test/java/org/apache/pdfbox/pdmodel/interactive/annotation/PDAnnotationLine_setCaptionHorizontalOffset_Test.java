package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Assertions.assertSame;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;

public class PDAnnotationLine_setCaptionHorizontalOffset_Test {

    @Test
    public void setCaptionHorizontalOffset_initialCall_createsNewArray() throws Exception {
        // Setup:
        PDAnnotationLine instance = new PDAnnotationLine();
        float offset = 12.3f;
        COSDictionary dictionary = instance.getCOSObject();
        COSArray initialArray = dictionary.getCOSArray(COSName.CO); // This should be null initially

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
    public void setCaptionHorizontalOffset_existingArray_updatesFirstElement() throws Exception {
        // Setup:
        PDAnnotationLine instance = new PDAnnotationLine();
        float offset = 45.6f;
        COSDictionary dictionary = instance.getCOSObject();
        COSArray existingArray = new COSArray();
        existingArray.add(new COSFloat(10.0f));
        existingArray.add(new COSFloat(20.0f));
        dictionary.setItem(COSName.CO, existingArray);

        // Method calls:
        instance.setCaptionHorizontalOffset(offset);

        // Assertions:
        COSArray result = dictionary.getCOSArray(COSName.CO);
        assertSame(existingArray, result);
        float[] floatArray = result.toFloatArray();
        assertEquals(2, floatArray.length);
        assertEquals(offset, floatArray[0], 0.001f);
        assertEquals(20.0f, floatArray[1], 0.001f);
    }
}