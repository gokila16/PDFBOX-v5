package org.apache.pdfbox.pdmodel.graphics.form;

import java.awt.geom.AffineTransform;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFormXObject_setMatrix_Test {

    @Test
    public void setMatrix_happyPath() throws Exception {
        PDFormXObject instance = new PDFormXObject((PDStream) null);
        AffineTransform transform = new AffineTransform();
        instance.setMatrix(transform);
        COSArray expectedMatrix = new COSArray();
        double[] values = new double[6];
        transform.getMatrix(values);
        for (double v : values) {
            expectedMatrix.add(new COSFloat((float) v));
        }
        Assertions.assertEquals(expectedMatrix, instance.getCOSObject().getItem(COSName.MATRIX));
    }

    @Test
    public void setMatrix_emptyTransform() throws Exception {
        PDFormXObject instance = new PDFormXObject((PDStream) null);
        AffineTransform transform = new AffineTransform();
        instance.setMatrix(transform);
        COSArray defaultMatrix = new COSArray();
        double[] values = new double[6];
        transform.getMatrix(values);
        for (double v : values) {
            defaultMatrix.add(new COSFloat((float) v));
        }
        Assertions.assertEquals(defaultMatrix, instance.getCOSObject().getItem(COSName.MATRIX));
    }

    @Test
    public void setMatrix_nullTransform() throws Exception {
        PDFormXObject instance = new PDFormXObject((PDStream) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.setMatrix(null));
    }
}