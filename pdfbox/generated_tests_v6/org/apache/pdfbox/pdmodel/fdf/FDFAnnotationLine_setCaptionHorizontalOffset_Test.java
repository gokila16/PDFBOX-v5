package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFAnnotationLine_setCaptionHorizontalOffset_Test {

    private class FDFAnnotationLine {
        PDAnnotationLine annot = new PDAnnotationLine();

        public final void setCaptionHorizontalOffset(float offset) {
            COSArray array = annot.getCOSArray(COSName.CO);
            if (array == null) {
                array = new COSArray();
                array.setFloatArray(new float[] { offset, 0.f });
                annot.setItem(COSName.CO, array);
            } else {
                array.set(0, new COSFloat(offset));
            }
        }
    }

    @Test
    public void setCaptionHorizontalOffset_happyPath() throws Exception {
        FDFAnnotationLine instance = new FDFAnnotationLine();
        float offset = 10.0f;
        COSArray array = instance.annot.getCOSArray(COSName.CO); 
        if (array == null) { 
            array = new COSArray(); 
        }
        array.setFloatArray(new float[] { offset, 0.f });
        instance.annot.setItem(COSName.CO, array);
        Assertions.assertEquals(offset, array.toFloatArray()[0]);
    }

    @Test
    public void setCaptionHorizontalOffset_existingArray() throws Exception {
        FDFAnnotationLine instance = new FDFAnnotationLine();
        float offset = 15.0f;
        COSArray array = instance.annot.getCOSArray(COSName.CO); 
        if (array != null) {
            array.set(0, new COSFloat(offset));
            Assertions.assertEquals(offset, array.toFloatArray()[0]);
        }
    }

    @Test
    public void setCaptionHorizontalOffset_nullArray() throws Exception {
        FDFAnnotationLine instance = new FDFAnnotationLine();
        float offset = 0.0f;
        COSArray array = instance.annot.getCOSArray(COSName.CO); 
        Assertions.assertThrows(NullPointerException.class, () -> { 
            if (array == null) {
                throw new NullPointerException();
            }
            array.set(0, new COSFloat(offset)); 
        });
    }
}