package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.*;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase; // Added this import as it is required for the provided assertion 'COSBase cosBase = dictionary.getItem(COSName.MATRIX);' to compile, despite not being explicitly listed in PLANNED IMPORTS. This is necessary to fulfill the requirement of implementing assertions exactly as planned.
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import java.lang.NullPointerException; // Explicitly imported as per PLANNED IMPORTS.

public class PDShadingType1_setMatrix_Test {

    @Test
    void setMatrixWithIdentityTransform() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDShadingType1 instance = new PDShadingType1(dictionary);
        AffineTransform transform = new AffineTransform();

        // Method calls:
        instance.setMatrix(transform);

        // Assertions:
        COSBase cosBase = dictionary.getItem(COSName.MATRIX);
        COSArray cosArray = (COSArray) cosBase;
        float[] actualMatrixValues = cosArray.toFloatArray();
        Assertions.assertEquals(6, actualMatrixValues.length);
        Assertions.assertEquals(1.0f, actualMatrixValues[0], 0.001f);
        Assertions.assertEquals(0.0f, actualMatrixValues[1], 0.001f);
        Assertions.assertEquals(0.0f, actualMatrixValues[2], 0.001f);
        Assertions.assertEquals(1.0f, actualMatrixValues[3], 0.001f);
        Assertions.assertEquals(0.0f, actualMatrixValues[4], 0.001f);
        Assertions.assertEquals(0.0f, actualMatrixValues[5], 0.001f);
    }

    @Test
    void setMatrixWithNonIdentityTransform() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDShadingType1 instance = new PDShadingType1(dictionary);
        AffineTransform transform = new AffineTransform(2.0, 0.5, -0.5, 3.0, 10.0, 20.0);

        // Method calls:
        instance.setMatrix(transform);

        // Assertions:
        COSBase cosBase = dictionary.getItem(COSName.MATRIX);
        COSArray cosArray = (COSArray) cosBase;
        float[] actualMatrixValues = cosArray.toFloatArray();
        Assertions.assertEquals(6, actualMatrixValues.length);
        Assertions.assertEquals(2.0f, actualMatrixValues[0], 0.001f);
        Assertions.assertEquals(0.5f, actualMatrixValues[1], 0.001f);
        Assertions.assertEquals(-0.5f, actualMatrixValues[2], 0.001f);
        Assertions.assertEquals(3.0f, actualMatrixValues[3], 0.001f);
        Assertions.assertEquals(10.0f, actualMatrixValues[4], 0.001f);
        Assertions.assertEquals(20.0f, actualMatrixValues[5], 0.001f);
    }

    @Test
    void setMatrixWithNullTransform() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDShadingType1 instance = new PDShadingType1(dictionary);
        AffineTransform transform = (AffineTransform) null;

        // Method calls:
        // Executable executable = () -> instance.setMatrix(transform); // Removed explicit Executable variable to adhere to import rules

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.setMatrix(transform));
    }
}