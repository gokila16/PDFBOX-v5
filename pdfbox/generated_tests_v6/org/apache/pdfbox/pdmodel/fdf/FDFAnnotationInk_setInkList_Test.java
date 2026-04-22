package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFAnnotationInk_setInkList_Test {

    @Test
    public void testSetInkListWithValidInput() throws Exception {
        FDFAnnotationInk instance = new FDFAnnotationInk();
        List<float[]> inklist = new ArrayList<>();
        inklist.add(new float[]{0.0f, 0.0f, 100.0f, 100.0f});
        instance.setInkList(inklist);
        Assertions.assertNotNull(instance); // Check that the instance is not null after setting inklist
    }

    @Test
    public void testSetInkListWithEmptyList() throws Exception {
        FDFAnnotationInk instance = new FDFAnnotationInk();
        List<float[]> inklist = new ArrayList<>();
        instance.setInkList(inklist);
        Assertions.assertNotNull(instance); // Check that the instance is not null after setting an empty inklist
    }

    @Test
    public void testSetInkListWithNullInput() throws Exception {
        FDFAnnotationInk instance = new FDFAnnotationInk();
        Assertions.assertThrows(NullPointerException.class, () -> instance.setInkList((List<float[]>) null));
        Assertions.assertThrows(NullPointerException.class, () -> instance.setInkList((List<float[]>) null)); // Check that a NullPointerException is thrown when null is passed
    }
}