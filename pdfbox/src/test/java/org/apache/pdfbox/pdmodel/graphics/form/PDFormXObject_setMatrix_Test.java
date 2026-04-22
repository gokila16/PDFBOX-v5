package org.apache.pdfbox.pdmodel.graphics.form;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDStream;

public class PDFormXObject_setMatrix_Test {

    @Test
    void setMatrixWithIdentityTransform() throws Exception {
        PDFormXObject instance = new PDFormXObject(/* PDStream */null);
        AffineTransform transform = new AffineTransform();
        Assertions.assertDoesNotThrow(() -> instance.setMatrix(transform));
    }

    @Test
    void setMatrixWithTranslateTransform() throws Exception {
        PDFormXObject instance = new PDFormXObject(/* PDStream */null);
        AffineTransform transform = AffineTransform.getTranslateInstance(10.0, 20.0);
        Assertions.assertDoesNotThrow(() -> instance.setMatrix(transform));
    }

    @Test
    void setMatrixWithNullTransform() throws Exception {
        PDFormXObject instance = new PDFormXObject(/* PDStream */null);
        AffineTransform transform = null;
        Assertions.assertThrows(NullPointerException.class, () -> instance.setMatrix(transform));
    }
}