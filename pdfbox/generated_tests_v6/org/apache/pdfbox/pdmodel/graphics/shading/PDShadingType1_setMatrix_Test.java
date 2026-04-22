package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.geom.AffineTransform;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDShadingType1_setMatrix_Test {

    @Test
    public void testSetMatrixWithValidTransform() throws Exception {
        COSDictionary cosDictionary = new COSDictionary();
        PDShadingType1 instance = new PDShadingType1(cosDictionary);
        AffineTransform transform = new AffineTransform();
        instance.setMatrix(transform);
        Assertions.assertNotNull(instance.getCOSObject().getItem(COSName.MATRIX));
    }

    @Test
    public void testSetMatrixWithZeroTransform() throws Exception {
        COSDictionary cosDictionary = new COSDictionary();
        PDShadingType1 instance = new PDShadingType1(cosDictionary);
        AffineTransform transform = new AffineTransform(0, 0, 0, 0, 0, 0);
        instance.setMatrix(transform);
        Assertions.assertNotNull(instance.getCOSObject().getItem(COSName.MATRIX));
    }

    @Test
    public void testSetMatrixWithNullTransform() throws Exception {
        COSDictionary cosDictionary = new COSDictionary();
        PDShadingType1 instance = new PDShadingType1(cosDictionary);
        Assertions.assertThrows(NullPointerException.class, () -> instance.setMatrix(null));
    }
}