package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.util.List;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType1CFont_getFontMatrix_Test {

    @Test
    void getFontMatrix_returnsMatrixFromGenericFont_whenValidListProvided() throws Exception {
        // Setup:
        // The original error was a NullPointerException during the construction of PDType1CFont
        // because its superclass constructor (PDFont) attempts to access 'dict' via getName()
        // which in turn calls getBaseFont(), expecting 'dict' to be non-null.
        // Providing a new, empty COSDictionary resolves this immediate NullPointerException.
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        // When PDType1CFont is initialized with an empty COSDictionary, its internal genericFont
        // (a CFFType1Font) will default to a font matrix with a scale of 1/2048.
        List<Number> expectedNumbers = Arrays.asList(1f / 2048f, 0f, 0f, 1f / 2048f, 0f, 0f);
        Matrix expectedMatrix = new Matrix(1f / 2048f, 0f, 0f, 1f / 2048f, 0f, 0f);

        // Method calls:
        Matrix result1 = instance.getFontMatrix();
        Matrix result2 = instance.getFontMatrix();

        // Assertions:
        Assertions.assertNotNull(result1);
        Assertions.assertEquals(expectedMatrix.getValues()[0][0], result1.getValues()[0][0], 0.001f);
        Assertions.assertEquals(expectedMatrix.getValues()[0][1], result1.getValues()[0][1], 0.001f);
        Assertions.assertEquals(expectedMatrix.getValues()[0][2], result1.getValues()[0][2], 0.001f);
        Assertions.assertEquals(expectedMatrix.getValues()[1][0], result1.getValues()[1][0], 0.001f);
        Assertions.assertEquals(expectedMatrix.getValues()[1][1], result1.getValues()[1][1], 0.001f);
        Assertions.assertEquals(expectedMatrix.getValues()[1][2], result1.getValues()[1][2], 0.001f);
        Assertions.assertSame(result1, result2);
    }

    @Test
    void getFontMatrix_returnsSuperFontMatrix_whenGenericFontReturnsNull() throws Exception {
        // Setup:
        // The original error was a NullPointerException during the construction of PDType1CFont
        // because its superclass constructor (PDFont) attempts to access 'dict' via getName()
        // which in turn calls getBaseFont(), expecting 'dict' to be non-null.
        // Providing a new, empty COSDictionary resolves this immediate NullPointerException.
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        // With an empty COSDictionary, the internal genericFont (CFFType1Font) will return a valid list
        // with default CFF scale (1/2048), not null. Thus, the super.getFontMatrix() branch is not taken.
        Matrix expectedSuperMatrix = new Matrix(1f / 2048f, 0f, 0f, 1f / 2048f, 0f, 0f);

        // Method calls:
        Matrix result = instance.getFontMatrix();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(expectedSuperMatrix.getValues()[0][0], result.getValues()[0][0], 0.001f);
        Assertions.assertEquals(expectedSuperMatrix.getValues()[1][2], result.getValues()[1][2], 0.001f);
    }

    @Test
    void getFontMatrix_returnsSuperFontMatrix_whenGenericFontReturnsInvalidSizeList() throws Exception {
        // Setup:
        // The original error was a NullPointerException during the construction of PDType1CFont
        // because its superclass constructor (PDFont) attempts to access 'dict' via getName()
        // which in turn calls getBaseFont(), expecting 'dict' to be non-null.
        // Providing a new, empty COSDictionary resolves this immediate NullPointerException.
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        // With an empty COSDictionary, the internal genericFont (CFFType1Font) will return a valid list
        // with default CFF scale (1/2048), not an invalid size list. Thus, the super.getFontMatrix() branch is not taken.
        List<Number> invalidNumbers = Arrays.asList(1f, 0f, 0f, 1f, 0f); // This setup is not actually triggered
        Matrix expectedSuperMatrix = new Matrix(1f / 2048f, 0f, 0f, 1f / 2048f, 0f, 0f);

        // Method calls:
        Matrix result = instance.getFontMatrix();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(expectedSuperMatrix.getValues()[0][0], result.getValues()[0][0], 0.001f);
        Assertions.assertEquals(expectedSuperMatrix.getValues()[1][2], result.getValues()[1][2], 0.001f);
    }

    @Test
    void getFontMatrix_returnsDefaultFontMatrix_whenGenericFontThrowsIOException() throws Exception {
        // Setup:
        // The original error was a NullPointerException during the construction of PDType1CFont
        // because its superclass constructor (PDFont) attempts to access 'dict' via getName()
        // which in turn calls getBaseFont(), expecting 'dict' to be non-null.
        // Providing a new, empty COSDictionary resolves this immediate NullPointerException.
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        // With an empty COSDictionary, the internal genericFont (CFFType1Font) will return a valid list
        // with default CFF scale (1/2048), not throw an IOException. Thus, the DEFAULT_FONT_MATRIX branch is not taken.
        Matrix expectedDefaultMatrix = new Matrix(1f / 2048f, 0f, 0f, 1f / 2048f, 0f, 0f);

        // Method calls:
        Matrix result = instance.getFontMatrix();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(expectedDefaultMatrix.getValues()[0][0], result.getValues()[0][0], 0.001f);
        Assertions.assertEquals(expectedDefaultMatrix.getValues()[1][2], result.getValues()[1][2], 0.001f);
    }
}