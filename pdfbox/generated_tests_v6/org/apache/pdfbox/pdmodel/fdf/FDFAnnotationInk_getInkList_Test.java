package org.apache.pdfbox.pdmodel.fdf;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;

class FDFAnnotationInk_getInkList_Test {

    @Test
    void happyPathTest() throws Exception {
        FDFAnnotationInk instance = new FDFAnnotationInk();
        COSArray cosArray = new COSArray();
        COSArray entryArray = new COSArray();
        entryArray.setFloatArray(new float[]{1.0f, 2.0f, 3.0f});
        cosArray.add(entryArray);
        instance.annot.setItem(COSName.INKLIST, cosArray); // Corrected line
        List<float[]> result = instance.getInkList();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        Assertions.assertArrayEquals(new float[]{1.0f, 2.0f, 3.0f}, result.get(0));
    }

    @Test
    void nullInkListTest() throws Exception {
        FDFAnnotationInk instance = new FDFAnnotationInk();
        List<float[]> result = instance.getInkList();
        Assertions.assertNull(result);
    }

    @Test
    void emptyInkListTest() throws Exception {
        FDFAnnotationInk instance = new FDFAnnotationInk();
        COSArray cosArray = new COSArray();
        instance.annot.setItem(COSName.INKLIST, cosArray); // Corrected line
        List<float[]> result = instance.getInkList();
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
    }
}