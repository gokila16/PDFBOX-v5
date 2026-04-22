package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;

public class PDAnnotationLine_setCaptionVerticalOffset_Test {

    @Test
    @DisplayName("setCaptionVerticalOffset_coArrayDoesNotExist: Verify that when the 'CO' entry does not exist in the underlying dictionary, a new COSArray is created with the correct initial values and set.")
    void setCaptionVerticalOffset_coArrayDoesNotExist() throws Exception {
        // Setup
        PDAnnotationLine instance = new PDAnnotationLine();
        float offset = 10.5f;

        // Method calls
        instance.setCaptionVerticalOffset(offset);

        // Assertions
        COSDictionary cosObject = instance.getCOSObject();
        COSArray resultCoArray = cosObject.getCOSArray(COSName.CO);
        Assertions.assertNotNull(resultCoArray);
        float[] expectedArray = { 0.0f, offset };
        float[] actualArray = resultCoArray.toFloatArray();
        Assertions.assertArrayEquals(expectedArray, actualArray, 0.001f);
    }

    @Test
    @DisplayName("setCaptionVerticalOffset_coArrayExists: Verify that when the 'CO' entry already exists as a COSArray, its second element is updated with the new offset.")
    void setCaptionVerticalOffset_coArrayExists() throws Exception {
        // Setup
        PDAnnotationLine instance = new PDAnnotationLine();
        COSArray initialCoArray = new COSArray();
        initialCoArray.setFloatArray(new float[] { 0.0f, 5.0f });
        COSDictionary cosObject = instance.getCOSObject();
        cosObject.setItem(COSName.CO, initialCoArray);
        float offset = 20.0f;

        // Method calls
        instance.setCaptionVerticalOffset(offset);

        // Assertions
        COSDictionary cosObjectAfterCall = instance.getCOSObject();
        COSArray resultCoArray = cosObjectAfterCall.getCOSArray(COSName.CO);
        Assertions.assertNotNull(resultCoArray);
        float[] expectedArray = { 0.0f, offset };
        float[] actualArray = resultCoArray.toFloatArray();
        Assertions.assertArrayEquals(expectedArray, actualArray, 0.001f);
    }
}