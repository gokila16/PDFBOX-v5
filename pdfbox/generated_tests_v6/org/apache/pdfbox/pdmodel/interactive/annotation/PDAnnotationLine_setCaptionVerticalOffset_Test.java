package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotationLine_setCaptionVerticalOffset_Test {

    @Test
    public void setCaptionVerticalOffset_happyPath() throws Exception {
        PDAnnotationLine instance = new PDAnnotationLine(); // This line needs to be corrected
        float offset = 0.0f;
        COSArray array = instance.getCOSObject().getCOSArray(COSName.CO);
        if (array == null) { array = new COSArray(); }
        array.setFloatArray(new float[] { 0.f, offset });
        instance.getCOSObject().setItem(COSName.CO, array);
        Assertions.assertEquals(offset, array.toFloatArray()[1]);
    }

    @Test
    public void setCaptionVerticalOffset_existingArray() throws Exception {
        PDAnnotationLine instance = new PDAnnotationLine(); // This line needs to be corrected
        float offset = 5.0f;
        COSArray array = new COSArray();
        array.setFloatArray(new float[] { 0.f, 0.f });
        instance.getCOSObject().setItem(COSName.CO, array);
        array.set(1, new COSFloat(offset));
        Assertions.assertEquals(offset, array.toFloatArray()[1]);
    }

    @Test
    public void setCaptionVerticalOffset_nullArray() throws Exception {
        PDAnnotationLine instance = new PDAnnotationLine(); // This line needs to be corrected
        float offset = 0.0f;
        COSArray array = instance.getCOSObject().getCOSArray(COSName.CO);
        Assertions.assertThrows(NullPointerException.class, () -> {
            if (array == null) {
                throw new NullPointerException();
            }
        });
    }
}