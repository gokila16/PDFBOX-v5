package org.apache.pdfbox.pdmodel.graphics.pattern;

import java.awt.geom.AffineTransform;
import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractPattern_setMatrix_Test {

    @Test
    public void setMatrix_happyPath() throws IOException {
        PDAbstractPattern instance = new PDShadingPattern();
        AffineTransform transform = new AffineTransform();
        // Populate expectedMatrix with expected values based on the transform
        COSArray expectedMatrix = new COSArray();
        expectedMatrix.add(new COSFloat(1.0f));
        expectedMatrix.add(new COSFloat(0.0f));
        expectedMatrix.add(new COSFloat(0.0f));
        expectedMatrix.add(new COSFloat(1.0f));
        expectedMatrix.add(new COSFloat(0.0f));
        expectedMatrix.add(new COSFloat(0.0f));
        
        instance.setMatrix(transform);
        Assertions.assertEquals(expectedMatrix, instance.getCOSObject().getItem(COSName.MATRIX));
    }

    @Test
    public void setMatrix_emptyTransform() throws IOException {
        PDAbstractPattern instance = new PDShadingPattern();
        AffineTransform transform = new AffineTransform();
        // Populate defaultMatrix with default values
        COSArray defaultMatrix = new COSArray();
        defaultMatrix.add(new COSFloat(1.0f));
        defaultMatrix.add(new COSFloat(0.0f));
        defaultMatrix.add(new COSFloat(0.0f));
        defaultMatrix.add(new COSFloat(1.0f));
        defaultMatrix.add(new COSFloat(0.0f));
        defaultMatrix.add(new COSFloat(0.0f));
        
        instance.setMatrix(transform);
        Assertions.assertEquals(defaultMatrix, instance.getCOSObject().getItem(COSName.MATRIX));
    }

    @Test
    public void setMatrix_nullTransform() throws Exception {
        PDAbstractPattern instance = new PDShadingPattern();
        Assertions.assertThrows(NullPointerException.class, () -> instance.setMatrix(null));
    }
}