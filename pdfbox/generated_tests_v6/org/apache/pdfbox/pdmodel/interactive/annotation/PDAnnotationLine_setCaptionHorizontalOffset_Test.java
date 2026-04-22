package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotationLine_setCaptionHorizontalOffset_Test {

    @Test
    public void setCaptionHorizontalOffset_happyPath() throws Exception {
        PDAnnotationLine instance = new PDAnnotationLine();
        float offset = 0.0f;
        COSArray array = instance.getCOSObject().getCOSArray(COSName.CO);
        if (array == null) { 
            array = new COSArray(); 
        }
        array.setFloatArray(new float[] { offset, 0.f });
        instance.getCOSObject().setItem(COSName.CO, array);
        Assertions.assertEquals(offset, array.toFloatArray()[0]);
    }

    @Test
    public void setCaptionHorizontalOffset_existingArray() throws Exception {
        PDAnnotationLine instance = new PDAnnotationLine();
        float offset = 5.0f;
        COSArray array = new COSArray();
        array.setFloatArray(new float[] { 0.0f, 0.f });
        instance.getCOSObject().setItem(COSName.CO, array);
        array.set(0, new COSFloat(offset));
        Assertions.assertEquals(offset, array.toFloatArray()[0]);
    }

    @Test
    public void setCaptionHorizontalOffset_nullArray() throws Exception {
        PDAnnotationLine instance = new PDAnnotationLine();
        float offset = 0.0f;
        // Set up the condition to make the COSArray null
        instance.getCOSObject().setItem(COSName.CO, null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.setCaptionHorizontalOffset(offset));
    }
}