package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotationInk_setInkList_Test {

    @Test
    public void setInkList_happyPath() throws Exception {
        PDAnnotationInk instance = new PDAnnotationInk();
        float[][] inkList = new float[][]{{0.0f, 0.0f, 1.0f, 1.0f}};
        COSArray array = new COSArray();
        COSArray innerArray = new COSArray();
        innerArray.setFloatArray(inkList[0]);
        array.add(innerArray);
        instance.getCOSObject().setItem(COSName.INKLIST, array);
        Assertions.assertNotNull(instance.getCOSObject().getObject(0));
    }

    @Test
    public void setInkList_nullInput() throws Exception {
        PDAnnotationInk instance = new PDAnnotationInk();
        instance.setInkList(null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getCOSObject().getObject(0));
    }

    @Test
    public void setInkList_emptyArray() throws Exception {
        PDAnnotationInk instance = new PDAnnotationInk();
        float[][] inkList = new float[0][0];
        instance.setInkList(inkList);
        Assertions.assertNotNull(instance.getCOSObject().getObject(0)); // Check that the object exists but is empty.
    }
}