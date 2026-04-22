package org.apache.pdfbox.pdmodel.graphics.shading;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.function.PDFunction;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDShading_evalFunction_Test {

    // Explicit public constructor to ensure test runner can instantiate the class
    public PDShading_evalFunction_Test() {
        // Default constructor
    }

    // Helper class for PDShading to control getFunctionsArray()
    // Must be in the same package as PDShading to access its protected constructor and methods.
    static class TestPDShading extends PDShading {
        private final PDFunction[] functionsToReturn;

        public TestPDShading(COSDictionary dictionary, PDFunction[] functions) {
            super(dictionary);
            this.functionsToReturn = functions;
        }

        @Override
        protected PDFunction[] getFunctionsArray() throws IOException {
            return functionsToReturn;
        }
    }

    // Helper class for PDFunction to control eval(float[])
    static class MockPDFunction extends PDFunction {
        private float[] returnValue;
        private IOException exceptionToThrow;

        // PDFunction has a protected constructor, so we need to call super(dictionary)
        public MockPDFunction(COSDictionary dictionary) {
            super(dictionary);
        }

        public void setReturnValue(float[] returnValue) {
            this.returnValue = returnValue;
            this.exceptionToThrow = null; // Clear any previous exception
        }

        public void setExceptionToThrow(IOException exceptionToThrow) {
            this.exceptionToThrow = exceptionToThrow;
            this.returnValue = null; // Clear any previous return value
        }

        @Override
        public float[] eval(float[] input) throws IOException {
            if (exceptionToThrow != null) {
                throw exceptionToThrow;
            }
            // Ensure a non-null array is always returned if no exception
            return returnValue != null ? returnValue : new float[0];
        }
    }

    @Test
    public void evalFunction_noFunctions() throws IOException {
        // Setup:
        PDShading instance = new TestPDShading(new COSDictionary(), new PDFunction[0]);
        float[] input = new float[0];

        // Method calls:
        float[] result = instance.evalFunction(input);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(0, result.length);
    }

    @Test
    public void evalFunction_singleFunction_valueInRange() throws IOException {
        // Setup:
        MockPDFunction mockFunction = new MockPDFunction(new COSDictionary());
        mockFunction.setReturnValue(new float[] { 0.5f });
        PDShading instance = new TestPDShading(new COSDictionary(), new PDFunction[] { mockFunction });
        float[] input = new float[0];

        // Method calls:
        float[] result = instance.evalFunction(input);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.length);
        Assertions.assertEquals(0.5f, result[0], 0.001f);
    }

    @Test
    public void evalFunction_singleFunction_valueBelowZero() throws IOException {
        // Setup:
        MockPDFunction mockFunction = new MockPDFunction(new COSDictionary());
        mockFunction.setReturnValue(new float[] { -0.5f });
        PDShading instance = new TestPDShading(new COSDictionary(), new PDFunction[] { mockFunction });
        float[] input = new float[0];

        // Method calls:
        float[] result = instance.evalFunction(input);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.length);
        Assertions.assertEquals(0.0f, result[0], 0.001f);
    }

    @Test
    public void evalFunction_singleFunction_valueAboveOne() throws IOException {
        // Setup:
        MockPDFunction mockFunction = new MockPDFunction(new COSDictionary());
        mockFunction.setReturnValue(new float[] { 1.5f });
        PDShading instance = new TestPDShading(new COSDictionary(), new PDFunction[] { mockFunction });
        float[] input = new float[0];

        // Method calls:
        float[] result = instance.evalFunction(input);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.length);
        Assertions.assertEquals(1.0f, result[0], 0.001f);
    }

    @Test
    public void evalFunction_multipleFunctions_allValuesInRange() throws IOException {
        // Setup:
        MockPDFunction mockFunction1 = new MockPDFunction(new COSDictionary());
        mockFunction1.setReturnValue(new float[] { 0.2f, 0.3f });
        MockPDFunction mockFunction2 = new MockPDFunction(new COSDictionary());
        mockFunction2.setReturnValue(new float[] { 0.7f, 0.8f });
        PDShading instance = new TestPDShading(new COSDictionary(), new PDFunction[] { mockFunction1, mockFunction2 });
        float[] input = new float[0];

        // Method calls:
        float[] result = instance.evalFunction(input);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.length);
        Assertions.assertEquals(0.2f, result[0], 0.001f);
        Assertions.assertEquals(0.7f, result[1], 0.001f);
    }

    @Test
    public void evalFunction_multipleFunctions_mixedClamping() throws IOException {
        // Setup:
        MockPDFunction mockFunction1 = new MockPDFunction(new COSDictionary());
        mockFunction1.setReturnValue(new float[] { -0.1f, 0.3f });
        MockPDFunction mockFunction2 = new MockPDFunction(new COSDictionary());
        mockFunction2.setReturnValue(new float[] { 1.9f, 0.8f });
        MockPDFunction mockFunction3 = new MockPDFunction(new COSDictionary());
        mockFunction3.setReturnValue(new float[] { 0.5f, 0.6f });
        PDShading instance = new TestPDShading(new COSDictionary(), new PDFunction[] { mockFunction1, mockFunction2, mockFunction3 });
        float[] input = new float[0];

        // Method calls:
        float[] result = instance.evalFunction(input);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(3, result.length);
        Assertions.assertEquals(0.0f, result[0], 0.001f); // Clamped from -0.1
        Assertions.assertEquals(1.0f, result[1], 0.001f); // Clamped from 1.9
        Assertions.assertEquals(0.5f, result[2], 0.001f); // Unchanged
    }

    @Test
    public void evalFunction_singleFunction_throwsIOException() {
        // Setup:
        MockPDFunction mockFunction = new MockPDFunction(new COSDictionary());
        mockFunction.setExceptionToThrow(new IOException("Test exception"));
        PDShading instance = new TestPDShading(new COSDictionary(), new PDFunction[] { mockFunction });
        float[] input = new float[0];

        // Method calls:
        Assertions.assertThrows(IOException.class, () -> instance.evalFunction(input));
    }
}