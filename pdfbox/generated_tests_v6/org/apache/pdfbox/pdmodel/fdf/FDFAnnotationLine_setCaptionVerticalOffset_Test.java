package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFAnnotationLine_setCaptionVerticalOffset_Test {

    @Test
    public void setCaptionVerticalOffset_happyPath() throws Exception {
        FDFAnnotationLine instance = new FDFAnnotationLine();
        float offset = 10.0f;
        COSArray array = new COSArray();
        array.setFloatArray(new float[] { 0.f, offset });
        instance.setItem(COSName.CO, array);
        Assertions.assertEquals(offset, array.toFloatArray()[1]);
    }

    @Test
    public void setCaptionVerticalOffset_existingArray() throws Exception {
        FDFAnnotationLine instance = new FDFAnnotationLine();
        float offset = 15.0f;
        COSArray array = new COSArray();
        array.setFloatArray(new float[] { 0.f, 5.0f });
        instance.setItem(COSName.CO, array);
        array.set(1, new COSFloat(offset));
        Assertions.assertEquals(offset, array.toFloatArray()[1]);
    }

    @Test
    public void setCaptionVerticalOffset_nullArray() throws Exception {
        FDFAnnotationLine instance = new FDFAnnotationLine();
        float offset = 0.0f; 
        COSArray array = new COSArray(); 
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> array.set(1, new COSFloat(offset)));
    }
}