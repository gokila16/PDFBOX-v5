package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDGamma;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDCalRGB_setGamma_Test {

    @Test
    public void setGamma_happyPath() throws Exception {
        PDCalRGB instance = new PDCalRGB();
        PDGamma gamma = new PDGamma();
        COSArray gammaArray = gamma.getCOSArray();
        instance.setGamma(gamma);
        Assertions.assertEquals(gammaArray, instance.getGamma());
    }

    @Test
    public void setGamma_nullInput() throws Exception {
        PDCalRGB instance = new PDCalRGB();
        Assertions.assertThrows(NullPointerException.class, () -> instance.setGamma((PDGamma) null));
    }

    @Test
    public void setGamma_edgeCase() throws Exception {
        PDCalRGB instance = new PDCalRGB();
        PDGamma gamma = new PDGamma();
        instance.setGamma(gamma);
        Assertions.assertEquals(new COSArray(), instance.getGamma());
    }
}