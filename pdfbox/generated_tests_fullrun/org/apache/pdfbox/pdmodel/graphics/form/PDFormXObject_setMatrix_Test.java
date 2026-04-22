package org.apache.pdfbox.pdmodel.graphics.form;

import java.awt.geom.AffineTransform;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFormXObject_setMatrix_Test
{
    @Test
    void setMatrixWithIdentityTransform() throws Exception
    {
        // Setup:
        COSStream cosStream = new COSStream();
        // Fix: The constructor for PDFormXObject is ambiguous with 'null'.
        // It should be initialized with a COSStream, and there is no setCOSObject method.
        PDFormXObject instance = new PDFormXObject(cosStream);
        // The following line is removed as setCOSObject does not exist and is redundant after fixing the constructor.
        // instance.setCOSObject(cosStream); 
        AffineTransform transform = new AffineTransform();

        // Method calls:
        instance.setMatrix(transform);

        // Assertions:
        COSDictionary cosObject = instance.getCOSObject();
        COSBase matrixBase = cosObject.getItem(COSName.MATRIX);
        Assertions.assertNotNull(matrixBase, "Matrix should be set");
        Assertions.assertTrue(matrixBase instanceof COSArray, "Matrix should be a COSArray");
        COSArray actualMatrix = (COSArray) matrixBase;
        // Assert that there are exactly 6 elements.
        // The loop below checks elements 0-5. We need to ensure no element exists at index 6.
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> actualMatrix.getObject(6), 
                                "Accessing index 6 should throw IndexOutOfBoundsException, indicating exactly 6 elements.");
        
        double[] expectedValues = {1.0, 0.0, 0.0, 1.0, 0.0, 0.0};
        for (int i = 0; i < expectedValues.length; i++)
        {
            COSBase element = actualMatrix.getObject(i);
            Assertions.assertTrue(element instanceof COSFloat, "Element " + i + " should be a COSFloat");
            COSFloat cosFloat = (COSFloat) element;
            Assertions.assertEquals(expectedValues[i], cosFloat.floatValue(), 0.001f, "Matrix element " + i + " mismatch");
        }
    }

    @Test
    void setMatrixWithTranslateTransform() throws Exception
    {
        // Setup:
        COSStream cosStream = new COSStream();
        // Fix: The constructor for PDFormXObject is ambiguous with 'null'.
        // It should be initialized with a COSStream, and there is no setCOSObject method.
        PDFormXObject instance = new PDFormXObject(cosStream);
        // The following line is removed as setCOSObject does not exist and is redundant after fixing the constructor.
        // instance.setCOSObject(cosStream);
        double tx = 10.5;
        double ty = 20.2;
        AffineTransform transform = AffineTransform.getTranslateInstance(tx, ty);

        // Method calls:
        instance.setMatrix(transform);

        // Assertions:
        COSDictionary cosObject = instance.getCOSObject();
        COSBase matrixBase = cosObject.getItem(COSName.MATRIX);
        Assertions.assertNotNull(matrixBase, "Matrix should be set");
        Assertions.assertTrue(matrixBase instanceof COSArray, "Matrix should be a COSArray");
        COSArray actualMatrix = (COSArray) matrixBase;
        // Assert that there are exactly 6 elements.
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> actualMatrix.getObject(6), 
                                "Accessing index 6 should throw IndexOutOfBoundsException, indicating exactly 6 elements.");
        
        double[] expectedValues = {1.0, 0.0, 0.0, 1.0, tx, ty};
        for (int i = 0; i < expectedValues.length; i++)
        {
            COSBase element = actualMatrix.getObject(i);
            Assertions.assertTrue(element instanceof COSFloat, "Element " + i + " should be a COSFloat");
            COSFloat cosFloat = (COSFloat) element;
            Assertions.assertEquals(expectedValues[i], cosFloat.floatValue(), 0.001f, "Matrix element " + i + " mismatch");
        }
    }
}