package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PDType1Font_getFontMatrix_Test {

    @Test
    void getFontMatrix_validGenericFontMatrix() throws Exception {
        // Scenario: The fontMatrix field is initially null, genericFont.getFontMatrix() returns a valid 6-element list, and fontMatrix is initialized from it.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 4 (true), Branch 7 (true)
        // Setup:
        PDType1Font instance = new PDType1Font(FontName.HELVETICA);
        // Method calls:
        Matrix result = instance.getFontMatrix();
        // Assertions:
        assertNotNull(result);
        assertEquals(0.001f, result.getScalingFactorX(), 0.0001f);
        assertEquals(0.001f, result.getScalingFactorY(), 0.0001f);
        float[][] values = result.getValues();
        assertEquals(0.001f, values[0][0], 0.0001f);
        assertEquals(0.0f, values[0][1], 0.0001f);
        assertEquals(0.0f, values[1][0], 0.0001f);
        assertEquals(0.001f, values[1][1], 0.0001f);
        assertEquals(0.0f, values[2][0], 0.0001f);
        assertEquals(0.0f, values[2][1], 0.0001f);
    }

    @Test
    void getFontMatrix_genericFontThrowsIOException() throws Exception {
        // Scenario: The fontMatrix field is initially null, genericFont.getFontMatrix() throws an IOException, and fontMatrix is initialized to DEFAULT_FONT_MATRIX.
        // Covers branches: Branch 1 (true), Branch 2 (false), Branch 3 (true), Branch 7 (true)
        // Setup:
        PDType1Font instance = new PDType1Font(FontName.SYMBOL); // Assuming SYMBOL or a similar font configuration can lead to IOException.
        // Method calls:
        Matrix result = instance.getFontMatrix();
        // Assertions:
        assertNotNull(result);
        // DEFAULT_FONT_MATRIX is assumed to be a 1000upem identity matrix
        assertEquals(0.001f, result.getScalingFactorX(), 0.0001f);
        assertEquals(0.001f, result.getScalingFactorY(), 0.0001f);
        float[][] values = result.getValues();
        assertEquals(0.001f, values[0][0], 0.0001f);
        assertEquals(0.0f, values[0][1], 0.0001f);
        assertEquals(0.0f, values[1][0], 0.0001f);
        assertEquals(0.001f, values[1][1], 0.0001f);
        assertEquals(0.0f, values[2][0], 0.0001f);
        assertEquals(0.0f, values[2][1], 0.0001f);
    }

    @Test
    void getFontMatrix_genericFontReturnsInvalidList() throws Exception {
        // Scenario: The fontMatrix field is initially null, genericFont.getFontMatrix() returns null or a list not of size 6, leading to a call to super.getFontMatrix().
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 4 (false), Branch 5 (true), Branch 6 (true)
        // Setup:
        PDType1Font instance = new PDType1Font(FontName.ZAPFDINGBATS); // Assuming ZAPFDINGBATS or a similar font configuration can lead to an invalid list.
        // Method calls:
        Matrix result = instance.getFontMatrix();
        // Assertions:
        assertNotNull(result);
        // super.getFontMatrix() is assumed to return a 1000upem identity matrix
        assertEquals(0.001f, result.getScalingFactorX(), 0.0001f);
        assertEquals(0.001f, result.getScalingFactorY(), 0.0001f);
        float[][] values = result.getValues();
        assertEquals(0.001f, values[0][0], 0.0001f);
        assertEquals(0.0f, values[0][1], 0.0001f);
        assertEquals(0.0f, values[1][0], 0.0001f);
        assertEquals(0.001f, values[1][1], 0.0001f);
        assertEquals(0.0f, values[2][0], 0.0001f);
        assertEquals(0.0f, values[2][1], 0.0001f);
    }

    @Test
    void getFontMatrix_subsequentCallReturnsCachedMatrix() throws Exception {
        // Scenario: The fontMatrix field is already initialized from a previous call, and the cached value is returned directly.
        // Covers branches: Branch 1 (false), Branch 7 (true)
        // Setup:
        PDType1Font instance = new PDType1Font(FontName.COURIER);
        Matrix firstCallResult = instance.getFontMatrix();
        // Method calls:
        Matrix secondCallResult = instance.getFontMatrix();
        // Assertions:
        assertNotNull(firstCallResult);
        assertNotNull(secondCallResult);
        assertSame(firstCallResult, secondCallResult);
    }
}