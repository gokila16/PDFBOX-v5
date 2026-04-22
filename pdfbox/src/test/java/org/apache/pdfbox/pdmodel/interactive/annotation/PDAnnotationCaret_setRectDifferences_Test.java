package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;

public class PDAnnotationCaret_setRectDifferences_Test {

    @Test
    @DisplayName("setRectDifferences_positiveValues_setsCOSArrayCorrectly")
    void setRectDifferences_positiveValues_setsCOSArrayCorrectly() throws Exception {
        // Setup:
        PDAnnotationCaret instance = new PDAnnotationCaret();
        float differenceLeft = 10.5f;
        float differenceTop = 20.0f;
        float differenceRight = 5.2f;
        float differenceBottom = 15.8f;

        // Method calls:
        instance.setRectDifferences(differenceLeft, differenceTop, differenceRight, differenceBottom);
        COSDictionary cosObject = instance.getCOSObject();
        COSBase actualMarginsBase = cosObject.getItem(COSName.RD);

        // Assertions:
        Assertions.assertNotNull(actualMarginsBase, "The /RD entry should not be null.");
        Assertions.assertTrue(actualMarginsBase instanceof COSArray, "The /RD entry should be a COSArray.");
        COSArray actualMargins = (COSArray) actualMarginsBase;
        
        // Assert that there are exactly four elements by checking indices 0-3 and then asserting index 4 is out of bounds.
        Assertions.assertTrue(actualMargins.getObject(0) instanceof COSFloat, "The first element should be a COSFloat.");
        Assertions.assertEquals(differenceLeft, ((COSFloat) actualMargins.getObject(0)).floatValue(), 0.001f, "The left difference should match the input.");
        Assertions.assertTrue(actualMargins.getObject(1) instanceof COSFloat, "The second element should be a COSFloat.");
        Assertions.assertEquals(differenceTop, ((COSFloat) actualMargins.getObject(1)).floatValue(), 0.001f, "The top difference should match the input.");
        Assertions.assertTrue(actualMargins.getObject(2) instanceof COSFloat, "The third element should be a COSFloat.");
        Assertions.assertEquals(differenceRight, ((COSFloat) actualMargins.getObject(2)).floatValue(), 0.001f, "The right difference should match the input.");
        Assertions.assertTrue(actualMargins.getObject(3) instanceof COSFloat, "The fourth element should be a COSFloat.");
        Assertions.assertEquals(differenceBottom, ((COSFloat) actualMargins.getObject(3)).floatValue(), 0.001f, "The bottom difference should match the input.");
        
        // Verify that there are no more than 4 elements
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> actualMargins.getObject(4), "The COSArray should contain exactly four elements, so index 4 should be out of bounds.");
    }

    @Test
    @DisplayName("setRectDifferences_zeroAndNegativeValues_setsCOSArrayCorrectly")
    void setRectDifferences_zeroAndNegativeValues_setsCOSArrayCorrectly() throws Exception {
        // Setup:
        PDAnnotationCaret instance = new PDAnnotationCaret();
        float differenceLeft = -5.0f;
        float differenceTop = 0.0f;
        float differenceRight = -1.2f;
        float differenceBottom = 0.0f;

        // Method calls:
        instance.setRectDifferences(differenceLeft, differenceTop, differenceRight, differenceBottom);
        COSDictionary cosObject = instance.getCOSObject();
        COSBase actualMarginsBase = cosObject.getItem(COSName.RD);

        // Assertions:
        Assertions.assertNotNull(actualMarginsBase, "The /RD entry should not be null.");
        Assertions.assertTrue(actualMarginsBase instanceof COSArray, "The /RD entry should be a COSArray.");
        COSArray actualMargins = (COSArray) actualMarginsBase;
        
        // Assert that there are exactly four elements by checking indices 0-3 and then asserting index 4 is out of bounds.
        Assertions.assertTrue(actualMargins.getObject(0) instanceof COSFloat, "The first element should be a COSFloat.");
        Assertions.assertEquals(differenceLeft, ((COSFloat) actualMargins.getObject(0)).floatValue(), 0.001f, "The left difference should match the input.");
        Assertions.assertTrue(actualMargins.getObject(1) instanceof COSFloat, "The second element should be a COSFloat.");
        Assertions.assertEquals(differenceTop, ((COSFloat) actualMargins.getObject(1)).floatValue(), 0.001f, "The top difference should match the input.");
        Assertions.assertTrue(actualMargins.getObject(2) instanceof COSFloat, "The third element should be a COSFloat.");
        Assertions.assertEquals(differenceRight, ((COSFloat) actualMargins.getObject(2)).floatValue(), 0.001f, "The right difference should match the input.");
        Assertions.assertTrue(actualMargins.getObject(3) instanceof COSFloat, "The fourth element should be a COSFloat.");
        Assertions.assertEquals(differenceBottom, ((COSFloat) actualMargins.getObject(3)).floatValue(), 0.001f, "The bottom difference should match the input.");

        // Verify that there are no more than 4 elements
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> actualMargins.getObject(4), "The COSArray should contain exactly four elements, so index 4 should be out of bounds.");
    }
}