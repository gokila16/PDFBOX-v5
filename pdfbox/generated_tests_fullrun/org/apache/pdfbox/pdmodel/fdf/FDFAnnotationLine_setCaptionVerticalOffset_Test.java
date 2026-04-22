package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;

public class FDFAnnotationLine_setCaptionVerticalOffset_Test {

    @Test
    public void setCaptionVerticalOffset_initialCall_createsNewArray() throws Exception {
        // Setup:
        FDFAnnotationLine instance = new FDFAnnotationLine();
        float offset = 12.3f;

        // Method calls:
        instance.setCaptionVerticalOffset(offset);

        // Assertions:
        COSDictionary annotDictionary = instance.getCOSObject();
        COSArray result = annotDictionary.getCOSArray(COSName.CO);
        Assertions.assertNotNull(result);
        org.apache.pdfbox.cos.COSBase firstElement = result.getObject(0);
        org.apache.pdfbox.cos.COSBase secondElement = result.getObject(1);
        // The original test attempted to access index 2, which caused an IndexOutOfBoundsException
        // because the array created by setFloatArray(new float[] { 0.f, offset }) has only two elements (indices 0 and 1).
        // Removed: org.apache.pdfbox.cos.COSBase thirdElement = result.getObject(2);
        Assertions.assertNotNull(firstElement);
        Assertions.assertNotNull(secondElement);
        // Removed: Assertions.assertNull(thirdElement); // This assertion is no longer valid without thirdElement
        Assertions.assertEquals(new COSFloat(0.0f), firstElement);
        Assertions.assertEquals(new COSFloat(offset), secondElement);
    }

    @Test
    public void setCaptionVerticalOffset_subsequentCall_updatesExistingArray() throws Exception {
        // Setup:
        FDFAnnotationLine instance = new FDFAnnotationLine();
        COSArray initialArray = new COSArray();
        initialArray.setFloatArray(new float[] { 5.0f, 10.0f });
        COSDictionary annotDictionary = instance.getCOSObject();
        annotDictionary.setItem(COSName.CO, initialArray);
        float newOffset = 25.5f;

        // Method calls:
        instance.setCaptionVerticalOffset(newOffset);

        // Assertions:
        COSDictionary annotDictionaryAfterCall = instance.getCOSObject();
        COSArray result = annotDictionaryAfterCall.getCOSArray(COSName.CO);
        Assertions.assertSame(initialArray, result); // Verify it's the same instance
        org.apache.pdfbox.cos.COSBase firstElement = result.getObject(0);
        org.apache.pdfbox.cos.COSBase secondElement = result.getObject(1);
        // The original test attempted to access index 2, which caused an IndexOutOfBoundsException
        // because the array created by setFloatArray(new float[] { 5.0f, 10.0f }) has only two elements (indices 0 and 1).
        // Removed: org.apache.pdfbox.cos.COSBase thirdElement = result.getObject(2);
        Assertions.assertNotNull(firstElement);
        Assertions.assertNotNull(secondElement);
        // Removed: Assertions.assertNull(thirdElement); // This assertion is no longer valid without thirdElement
        Assertions.assertEquals(new COSFloat(5.0f), firstElement); // Verify first element is unchanged
        Assertions.assertEquals(new COSFloat(newOffset), secondElement); // Verify second element is updated
    }
}