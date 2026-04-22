package org.apache.pdfbox.pdmodel.common.function;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class PDFunctionType2_eval_Test {

    private PDFunctionType2 pdfFunctionType2;

    @BeforeEach
    void setUp() {
        // Create a COSArray for c0 and c1
        COSArray c0 = new COSArray();
        c0.add(new COSNumber(1.0f));
        c0.add(new COSNumber(2.0f));

        COSArray c1 = new COSArray();
        c1.add(new COSNumber(3.0f));
        c1.add(new COSNumber(4.0f));

        float exponent = 2.0f; // Example exponent

        // Initialize the PDFunctionType2 object with a COSBase
        pdfFunctionType2 = new PDFunctionType2(c0); // Assuming the constructor takes a COSBase
    }

    @Test
    void testEval_withValidInput_shouldReturnExpectedResult() throws IOException {
        // Given an input array
        float[] input = {2.0f}; // Example input value

        // When eval is called
        float[] result = pdfFunctionType2.eval(input);

        // Then the result should match the expected output
        float[] expectedOutput = {2.0f + (float) Math.pow(2.0f, 2.0f) * (3.0f - 2.0f)};
        assertArrayEquals(expectedOutput, result, 0.001f); // Allowing a small delta for floating point comparison
    }

    @Test
    void testEval_withZeroInput_shouldReturnLowerBound() throws IOException {
        // Given an input array with zero
        float[] input = {0.0f}; // Example input value

        // When eval is called
        float[] result = pdfFunctionType2.eval(input);

        // Then the result should match the expected output
        float[] expectedOutput = {1.0f}; // Since x^exponent = 0^2 = 0, result should be c0[0]
        assertArrayEquals(expectedOutput, result, 0.001f); // Allowing a small delta for floating point comparison
    }

    @Test
    void testEval_withNegativeInput_shouldReturnExpectedResult() throws IOException {
        // Given an input array with a negative value
        float[] input = {-1.0f}; // Example input value

        // When eval is called
        float[] result = pdfFunctionType2.eval(input);

        // Then the result should match the expected output
        float[] expectedOutput = {1.0f + (float) Math.pow(-1.0f, 2.0f) * (3.0f - 1.0f)};
        assertArrayEquals(expectedOutput, result, 0.001f); // Allowing a small delta for floating point comparison
    }
}