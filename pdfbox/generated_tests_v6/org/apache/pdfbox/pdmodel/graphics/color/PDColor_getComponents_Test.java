package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSArray;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDColor_getComponents_Test {

    @Test
    public void happyPathTest() throws Exception {
        PDColor instance = new PDColor(new COSArray(), (PDColorSpace) null);
        float[] components = instance.getComponents();
        Assertions.assertNotNull(components);
    }

    @Test
    public void edgeCaseTest() throws Exception {
        PDColor instance = new PDColor(new COSArray(), (PDColorSpace) null);
        float[] components = instance.getComponents();
        Assertions.assertEquals(0, components.length);
    }

    @Test
    public void expectedExceptionTest() throws Exception {
        PDColor instance = new PDColor((COSArray) null, (PDColorSpace) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getComponents());
    }
}