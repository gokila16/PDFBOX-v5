package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;

public class FDFAnnotationLine_setCaptionVerticalOffset_Test {

    @Test
    void setCaptionVerticalOffset_initialCall_createsNewArrayAndSetsPositiveOffset() throws Exception {
        FDFAnnotationLine instance = new FDFAnnotationLine();
        float offset = 10.5f;
        instance.setCaptionVerticalOffset(offset);
        COSDictionary dictionary = instance.getCOSObject();
        COSArray result = (COSArray) dictionary.getCOSArray(COSName.CO);
        float[] resultArray = result.toFloatArray();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, resultArray.length);
        Assertions.assertEquals(0.0f, resultArray[0], 0.001f);
        Assertions.assertEquals(offset, resultArray[1], 0.001f);
    }

    @Test
    void setCaptionVerticalOffset_initialCall_createsNewArrayAndSetsNegativeOffset() throws Exception {
        FDFAnnotationLine instance = new FDFAnnotationLine();
        float offset = -5.0f;
        instance.setCaptionVerticalOffset(offset);
        COSDictionary dictionary = instance.getCOSObject();
        COSArray result = (COSArray) dictionary.getCOSArray(COSName.CO);
        float[] resultArray = result.toFloatArray();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, resultArray.length);
        Assertions.assertEquals(0.0f, resultArray[0], 0.001f);
        Assertions.assertEquals(offset, resultArray[1], 0.001f);
    }

    @Test
    void setCaptionVerticalOffset_initialCall_createsNewArrayAndSetsZeroOffset() throws Exception {
        FDFAnnotationLine instance = new FDFAnnotationLine();
        float offset = 0.0f;
        instance.setCaptionVerticalOffset(offset);
        COSDictionary dictionary = instance.getCOSObject();
        COSArray result = (COSArray) dictionary.getCOSArray(COSName.CO);
        float[] resultArray = result.toFloatArray();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, resultArray.length);
        Assertions.assertEquals(0.0f, resultArray[0], 0.001f);
        Assertions.assertEquals(offset, resultArray[1], 0.001f);
    }

    @Test
    void setCaptionVerticalOffset_subsequentCall_updatesExistingArrayWithPositiveOffset() throws Exception {
        FDFAnnotationLine instance = new FDFAnnotationLine();
        COSDictionary dictionary = instance.getCOSObject();
        COSArray initialArray = new COSArray();
        // Replaced setFloatArray with individual add calls to avoid the reported "wrong number of arguments"
        initialArray.add(new COSFloat(0.0f));
        initialArray.add(new COSFloat(5.0f));
        dictionary.setItem(COSName.CO, initialArray);
        float offset = 15.0f;
        instance.setCaptionVerticalOffset(offset);
        COSArray result = (COSArray) dictionary.getCOSArray(COSName.CO);
        float[] resultArray = result.toFloatArray();
        Assertions.assertSame(initialArray, result);
        Assertions.assertEquals(2, resultArray.length);
        Assertions.assertEquals(0.0f, resultArray[0], 0.001f);
        Assertions.assertEquals(offset, resultArray[1], 0.001f);
    }

    @Test
    void setCaptionVerticalOffset_subsequentCall_updatesExistingArrayWithNegativeOffset() throws Exception {
        FDFAnnotationLine instance = new FDFAnnotationLine();
        COSDictionary dictionary = instance.getCOSObject();
        COSArray initialArray = new COSArray();
        // Replaced setFloatArray with individual add calls to avoid the reported "wrong number of arguments"
        initialArray.add(new COSFloat(0.0f));
        initialArray.add(new COSFloat(5.0f));
        dictionary.setItem(COSName.CO, initialArray);
        float offset = -10.0f;
        instance.setCaptionVerticalOffset(offset);
        COSArray result = (COSArray) dictionary.getCOSArray(COSName.CO);
        float[] resultArray = result.toFloatArray();
        Assertions.assertSame(initialArray, result);
        Assertions.assertEquals(2, resultArray.length);
        Assertions.assertEquals(0.0f, resultArray[0], 0.001f);
        Assertions.assertEquals(offset, resultArray[1], 0.001f);
    }

    @Test
    void setCaptionVerticalOffset_subsequentCall_updatesExistingArrayWithZeroOffset() throws Exception {
        FDFAnnotationLine instance = new FDFAnnotationLine();
        COSDictionary dictionary = instance.getCOSObject();
        COSArray initialArray = new COSArray();
        // Replaced setFloatArray with individual add calls to avoid the reported "wrong number of arguments"
        initialArray.add(new COSFloat(0.0f));
        initialArray.add(new COSFloat(5.0f));
        dictionary.setItem(COSName.CO, initialArray);
        float offset = 0.0f;
        instance.setCaptionVerticalOffset(offset);
        COSArray result = (COSArray) dictionary.getCOSArray(COSName.CO);
        float[] resultArray = result.toFloatArray();
        Assertions.assertSame(initialArray, result);
        Assertions.assertEquals(2, resultArray.length);
        Assertions.assertEquals(0.0f, resultArray[0], 0.001f);
        Assertions.assertEquals(offset, resultArray[1], 0.001f);
    }

    @Test
    void setCaptionVerticalOffset_subsequentCall_existingArrayTooSmallGrowsAndUpdates() throws Exception {
        FDFAnnotationLine instance = new FDFAnnotationLine();
        COSDictionary dictionary = instance.getCOSObject();
        COSArray initialArray = new COSArray();
        initialArray.add(new COSFloat(100.0f)); // Array with one element
        dictionary.setItem(COSName.CO, initialArray);
        float offset = 20.0f;
        instance.setCaptionVerticalOffset(offset);
        COSArray result = (COSArray) dictionary.getCOSArray(COSName.CO);
        float[] resultArray = result.toFloatArray();
        Assertions.assertSame(initialArray, result);
        Assertions.assertEquals(2, resultArray.length);
        Assertions.assertEquals(100.0f, resultArray[0], 0.001f);
        Assertions.assertEquals(offset, resultArray[1], 0.001f);
    }
}