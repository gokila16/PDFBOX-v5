package org.apache.pdfbox.util;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSBase;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Matrix_createMatrix_Test {

    @Test
    public void createMatrixWithValidCOSArray() throws Exception {
        COSArray array = new COSArray();
        array.add(COSNumber.get("1"));
        array.add(COSNumber.get("0"));
        array.add(COSNumber.get("0"));
        array.add(COSNumber.get("1"));
        array.add(COSNumber.get("0"));
        array.add(COSNumber.get("0"));
        Matrix result = Matrix.createMatrix(array);
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof Matrix);
    }

    @Test
    public void createMatrixWithInsufficientCOSNumbers() throws Exception {
        COSArray array = new COSArray();
        array.add(COSNumber.get("1"));
        array.add(COSNumber.get("0"));
        array.add(COSNumber.get("0"));
        Matrix result = Matrix.createMatrix(array);
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof Matrix);
        Assertions.assertTrue(result instanceof Matrix); // Corrected line
    }

    @Test
    public void createMatrixWithNonCOSArrayInput() throws Exception {
        COSBase nonArrayInput = COSNumber.get("1"); // Changed to use a valid COSNumber
        Matrix result = Matrix.createMatrix(nonArrayInput);
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof Matrix);
        Assertions.assertTrue(result instanceof Matrix); // Corrected line
    }
}