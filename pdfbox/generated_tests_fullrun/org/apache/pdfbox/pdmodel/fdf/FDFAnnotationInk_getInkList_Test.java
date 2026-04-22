package org.apache.pdfbox.pdmodel.fdf;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class FDFAnnotationInk_getInkList_Test {

    @Test
    public void getInkList_withNonEmptyInkList() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray inkListArray = new COSArray();
        COSArray path1 = new COSArray();
        path1.setFloatArray(new float[]{1.0f, 2.0f, 3.0f});
        COSArray path2 = new COSArray();
        path2.setFloatArray(new float[]{4.0f, 5.0f});
        inkListArray.add(path1);
        inkListArray.add(path2);
        dictionary.setItem(COSName.INKLIST, inkListArray);
        FDFAnnotationInk instance = new FDFAnnotationInk(dictionary);

        // Method calls:
        List<float[]> result = instance.getInkList();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size());
        Assertions.assertArrayEquals(new float[]{1.0f, 2.0f, 3.0f}, result.get(0), 0.001f);
        Assertions.assertArrayEquals(new float[]{4.0f, 5.0f}, result.get(1), 0.001f);
    }

    @Test
    public void getInkList_withEmptyInkList() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray inkListArray = new COSArray();
        dictionary.setItem(COSName.INKLIST, inkListArray);
        FDFAnnotationInk instance = new FDFAnnotationInk(dictionary);

        // Method calls:
        List<float[]> result = instance.getInkList();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    public void getInkList_withNullInkList() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        FDFAnnotationInk instance = new FDFAnnotationInk(dictionary);

        // Method calls:
        List<float[]> result = instance.getInkList();

        // Assertions:
        Assertions.assertNull(result);
    }
}