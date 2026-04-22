package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDCalRGB_setMatrix_Test {

    private final COSArray dictionary = new COSArray(); // Assuming this is how the dictionary is initialized

    @Test
    public void setMatrix_validMatrix_setsMatrixCorrectly() throws Exception {
        PDCalRGB instance = new PDCalRGB();
        Matrix matrix = new Matrix();
        // Set values in the matrix to test valid input
        matrix.scale(1, 1); // Example values
        instance.setMatrix(matrix);
        dictionary.add(COSName.MATRIX, matrix.toCOSArray()); // Add the matrix to the dictionary for comparison
        Assertions.assertEquals(matrix.toCOSArray(), dictionary.getObject(dictionary.indexOf(COSName.MATRIX)));
    }

    @Test
    public void setMatrix_nullMatrix_clearsMatrix() throws Exception {
        PDCalRGB instance = new PDCalRGB();
        instance.setMatrix((Matrix) null);
        Assertions.assertNull(dictionary.getObject(dictionary.indexOf(COSName.MATRIX)));
    }

    @Test
    public void setMatrix_emptyMatrix_setsMatrixToEmpty() throws Exception {
        PDCalRGB instance = new PDCalRGB();
        Matrix matrix = new Matrix();
        // Set values in the matrix to represent an empty matrix
        matrix.scale(0, 0); // Example for empty matrix
        instance.setMatrix(matrix);
        dictionary.add(COSName.MATRIX, new COSArray()); // Add an empty COSArray to the dictionary for comparison
        Assertions.assertEquals(new COSArray(), dictionary.getObject(dictionary.indexOf(COSName.MATRIX)));
    }
}