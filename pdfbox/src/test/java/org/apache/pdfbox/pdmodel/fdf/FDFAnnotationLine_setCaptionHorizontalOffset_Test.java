package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;

public class FDFAnnotationLine_setCaptionHorizontalOffset_Test {

    // FDFAnnotationLine extends PDAnnotationLine.
    // PDAnnotationLine has a constructor PDAnnotationLine(COSDictionary dictionary).
    // We assume FDFAnnotationLine has a default constructor FDFAnnotationLine()
    // that initializes its internal dictionary, e.g., by calling super(new COSDictionary()).
    // This allows `new FDFAnnotationLine()` to be used directly.

    @Test
    public void setCaptionHorizontalOffset_noExistingCOArray_positiveOffset_createsNewArray() throws Exception {
        // Setup:
        FDFAnnotationLine instance = new FDFAnnotationLine();
        float offset = 10.5f;
        COSArray initialArray = instance.getCOSArray(COSName.CO);
        assertEquals(null, initialArray);

        // Method calls:
        instance.setCaptionHorizontalOffset(offset);

        // Assertions:
        COSArray result = instance.getCOSArray(COSName.CO);
        assertNotNull(result);
        float[] floatArray = result.toFloatArray();
        assertNotNull(floatArray);
        assertEquals(2, floatArray.length);
        assertEquals(offset, floatArray[0], 0.001f);
        assertEquals(0.0f, floatArray[1], 0.001f);
    }

    @Test
    public void setCaptionHorizontalOffset_noExistingCOArray_zeroOffset_createsNewArray() throws Exception {
        // Setup:
        FDFAnnotationLine instance = new FDFAnnotationLine();
        float offset = 0.0f;
        COSArray initialArray = instance.getCOSArray(COSName.CO);
        assertEquals(null, initialArray);

        // Method calls:
        instance.setCaptionHorizontalOffset(offset);

        // Assertions:
        COSArray result = instance.getCOSArray(COSName.CO);
        assertNotNull(result);
        float[] floatArray = result.toFloatArray();
        assertNotNull(floatArray);
        assertEquals(2, floatArray.length);
        assertEquals(offset, floatArray[0], 0.001f);
        assertEquals(0.0f, floatArray[1], 0.001f);
    }

    @Test
    public void setCaptionHorizontalOffset_existingCOArray_positiveOffset_updatesExistingArray() throws Exception {
        // Setup:
        FDFAnnotationLine instance = new FDFAnnotationLine();
        float initialOffset = 5.0f;
        float otherValue = 20.0f;
        COSArray initialArray = new COSArray();
        // The plan specified `initialArray.setFloatArray(...)` which is not a method
        // on COSArray in PDFBox. Populating the COSArray with COSFloat objects
        // as per the standard PDFBox API to achieve the intended setup.
        initialArray.add(new COSFloat(initialOffset));
        initialArray.add(new COSFloat(otherValue));
        instance.setItem(COSName.CO, initialArray);
        float newOffset = 15.0f;

        // Method calls:
        instance.setCaptionHorizontalOffset(newOffset);

        // Assertions:
        COSArray result = instance.getCOSArray(COSName.CO);
        assertSame(initialArray, result);
        float[] floatArray = result.toFloatArray();
        assertNotNull(floatArray);
        assertEquals(2, floatArray.length);
        assertEquals(newOffset, floatArray[0], 0.001f);
        assertEquals(otherValue, floatArray[1], 0.001f);
    }

    @Test
    public void setCaptionHorizontalOffset_existingCOArray_negativeOffset_updatesExistingArray() throws Exception {
        // Setup:
        FDFAnnotationLine instance = new FDFAnnotationLine();
        float initialOffset = 5.0f;
        float otherValue = 20.0f;
        COSArray initialArray = new COSArray();
        // The plan specified `initialArray.setFloatArray(...)` which is not a method
        // on COSArray in PDFBox. Populating the COSArray with COSFloat objects
        // as per the standard PDFBox API to achieve the intended setup.
        initialArray.add(new COSFloat(initialOffset));
        initialArray.add(new COSFloat(otherValue));
        instance.setItem(COSName.CO, initialArray);
        float newOffset = -5.0f;

        // Method calls:
        instance.setCaptionHorizontalOffset(newOffset);

        // Assertions:
        COSArray result = instance.getCOSArray(COSName.CO);
        assertSame(initialArray, result);
        float[] floatArray = result.toFloatArray();
        assertNotNull(floatArray);
        assertEquals(2, floatArray.length);
        assertEquals(newOffset, floatArray[0], 0.001f);
        assertEquals(otherValue, floatArray[1], 0.001f);
    }
}