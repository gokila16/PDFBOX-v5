package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.fdf.FDFAnnotationLine;

public class FDFAnnotationLine_setCaptionHorizontalOffset_Test
{
    @Test
    void setCaptionHorizontalOffset_initializesArrayWhenNull() throws Exception
    {
        // Setup:
        FDFAnnotationLine instance = new FDFAnnotationLine();
        float offset = 123.45f;

        // Method calls:
        instance.setCaptionHorizontalOffset(offset);

        // Assertions:
        COSArray result = (COSArray) instance.getCOSObject().getCOSArray(COSName.CO);
        Assertions.assertNotNull(result);
        COSFloat firstElement = (COSFloat) result.getObject(0);
        Assertions.assertEquals(offset, firstElement.floatValue(), 0.001f);
        COSFloat secondElement = (COSFloat) result.getObject(1);
        Assertions.assertEquals(0.0f, secondElement.floatValue(), 0.001f);
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> result.getObject(2));
    }

    @Test
    void setCaptionHorizontalOffset_updatesExistingArray() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray initialArray = new COSArray();
        initialArray.add(new COSFloat(10.0f));
        initialArray.add(new COSFloat(20.0f));
        dictionary.setItem(COSName.CO, initialArray);
        FDFAnnotationLine instance = new FDFAnnotationLine(dictionary);
        float offset = 543.21f;

        // Method calls:
        instance.setCaptionHorizontalOffset(offset);

        // Assertions:
        COSArray result = (COSArray) instance.getCOSObject().getCOSArray(COSName.CO);
        Assertions.assertSame(initialArray, result);
        COSFloat firstElement = (COSFloat) result.getObject(0);
        Assertions.assertEquals(offset, firstElement.floatValue(), 0.001f);
        COSFloat secondElement = (COSFloat) result.getObject(1);
        Assertions.assertEquals(20.0f, secondElement.floatValue(), 0.001f);
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> result.getObject(2));
    }
}