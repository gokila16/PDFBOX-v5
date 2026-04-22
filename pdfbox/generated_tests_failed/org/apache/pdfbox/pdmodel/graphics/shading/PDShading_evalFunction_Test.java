package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;

// Necessary imports for the anonymous inner classes to compile
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.function.PDFunction;
import java.awt.Paint;
import org.apache.pdfbox.util.Matrix;

public class PDShading_evalFunction_Test {

    // Helper method to create a dummy PDFunction for testing
    private PDFunction createMockPDFunction(float[] evalResult) {
        return new PDFunction(new COSDictionary()) {
            @Override
            public float[] eval(float[] input) throws IOException {
                return evalResult;
            }

            @Override
            public int getFunctionType() {
                return 0; // Dummy value, not under test
            }

            @Override
            public int getNumberOfInputParameters() {
                return 0; // Dummy value, not under test
            }

            @Override
            public int getNumberOfOutputParameters() {
                return 0; // Dummy value, not under test
            }
        };
    }

    // Helper method to create a PDFunction that throws IOException
    private PDFunction createThrowingMockPDFunction() {
        return new PDFunction(new COSDictionary()) {
            @Override
            public float[] eval(float[] input) throws IOException {
                throw new IOException("Test IOException from PDFunction.eval");
            }

            @Override
            public int getFunctionType() {
                return 0; // Dummy value, not under test
            }

            @Override
            public int getNumberOfInputParameters() {
                return 0; // Dummy value, not under test
            }

            @Override
            public int getNumberOfOutputParameters() {
                return 0; // Dummy value, not under test
            }
        };
    }

    @Test
    public void evalFunction_singleFunction_valuesWithinRange() throws IOException {
        // Setup: PDShading instance configured to return an array containing one PDFunction instance from getFunctionsArray().
        // This PDFunction instance's eval(float[]) method is configured to return new float[] {0.5f, 0.2f}.
        PDFunction mockFunction = createMockPDFunction(new float[] {0.5f, 0.2f});
        PDShading instance = new PDShading(new COSDictionary()) {
            @Override
            public PDFunction[] getFunctionsArray() {
                return new PDFunction[] {mockFunction};
            }
            @Override
            public Paint toPaint(Matrix matrix) {
                return null; // Not relevant for this test
            }
            @Override // Added missing implementation for abstract method
            public int getShadingType() {
                return 0; // Dummy value, not relevant for this test
            }
        };

        // Method calls:
        float[] input = new float[] {0.1f, 0.2f};
        float[] result = instance.evalFunction(input);

        // Assertions:
        Assertions.assertArrayEquals(new float[] {0.5f, 0.2f}, result, 0.001f);
    }

    @Test
    public void evalFunction_singleFunction_valuesBelowZero() throws IOException {
        // Setup: PDShading instance configured to return an array containing one PDFunction instance from getFunctionsArray().
        // This PDFunction instance's eval(float[]) method is configured to return new float[] {-0.5f, -0.2f}.
        PDFunction mockFunction = createMockPDFunction(new float[] {-0.5f, -0.2f});
        PDShading instance = new PDShading(new COSDictionary()) {
            @Override
            public PDFunction[] getFunctionsArray() {
                return new PDFunction[] {mockFunction};
            }
            @Override
            public Paint toPaint(Matrix matrix) {
                return null; // Not relevant for this test
            }
            @Override // Added missing implementation for abstract method
            public int getShadingType() {
                return 0; // Dummy value, not relevant for this test
            }
        };

        // Method calls:
        float[] input = new float[] {0.1f, 0.2f};
        float[] result = instance.evalFunction(input);

        // Assertions:
        Assertions.assertArrayEquals(new float[] {0.0f, 0.0f}, result, 0.001f);
    }

    @Test
    public void evalFunction_singleFunction_valuesAboveOne() throws IOException {
        // Setup: PDShading instance configured to return an array containing one PDFunction instance from getFunctionsArray().
        // This PDFunction instance's eval(float[]) method is configured to return new float[] {1.5f, 1.2f}.
        PDFunction mockFunction = createMockPDFunction(new float[] {1.5f, 1.2f});
        PDShading instance = new PDShading(new COSDictionary()) {
            @Override
            public PDFunction[] getFunctionsArray() {
                return new PDFunction[] {mockFunction};
            }
            @Override
            public Paint toPaint(Matrix matrix) {
                return null; // Not relevant for this test
            }
            @Override // Added missing implementation for abstract method
            public int getShadingType() {
                return 0; // Dummy value, not relevant for this test
            }
        };

        // Method calls:
        float[] input = new float[] {0.1f, 0.2f};
        float[] result = instance.evalFunction(input);

        // Assertions:
        Assertions.assertArrayEquals(new float[] {1.0f, 1.0f}, result, 0.001f);
    }

    @Test
    public void evalFunction_singleFunction_mixedValues() throws IOException {
        // Setup: PDShading instance configured to return an array containing one PDFunction instance from getFunctionsArray().
        // This PDFunction instance's eval(float[]) method is configured to return new float[] {-0.5f, 0.5f, 1.5f}.
        PDFunction mockFunction = createMockPDFunction(new float[] {-0.5f, 0.5f, 1.5f});
        PDShading instance = new PDShading(new COSDictionary()) {
            @Override
            public PDFunction[] getFunctionsArray() {
                return new PDFunction[] {mockFunction};
            }
            @Override
            public Paint toPaint(Matrix matrix) {
                return null; // Not relevant for this test
            }
            @Override // Added missing implementation for abstract method
            public int getShadingType() {
                return 0; // Dummy value, not relevant for this test
            }
        };

        // Method calls:
        float[] input = new float[] {0.1f, 0.2f};
        float[] result = instance.evalFunction(input);

        // Assertions:
        Assertions.assertArrayEquals(new float[] {0.0f, 0.5f, 1.0f}, result, 0.001f);
    }

    @Test
    public void evalFunction_multipleFunctions_valuesWithinRange() throws IOException {
        // Setup: PDShading instance configured to return an array containing two PDFunction instances from getFunctionsArray().
        // The first PDFunction's eval(float[]) is configured to return new float[] {0.5f, 0.9f}.
        // The second PDFunction's eval(float[]) is configured to return new float[] {0.2f, 0.1f}.
        PDFunction mockFunction1 = createMockPDFunction(new float[] {0.5f, 0.9f});
        PDFunction mockFunction2 = createMockPDFunction(new float[] {0.2f, 0.1f});
        PDShading instance = new PDShading(new COSDictionary()) {
            @Override
            public PDFunction[] getFunctionsArray() {
                return new PDFunction[] {mockFunction1, mockFunction2};
            }
            @Override
            public Paint toPaint(Matrix matrix) {
                return null; // Not relevant for this test
            }
            @Override // Added missing implementation for abstract method
            public int getShadingType() {
                return 0; // Dummy value, not relevant for this test
            }
        };

        // Method calls:
        float[] input = new float[] {0.1f, 0.2f};
        float[] result = instance.evalFunction(input);

        // Assertions:
        Assertions.assertArrayEquals(new float[] {0.5f, 0.2f}, result, 0.001f);
    }

    @Test
    public void evalFunction_multipleFunctions_valuesBelowZero() throws IOException {
        // Setup: PDShading instance configured to return an array containing two PDFunction instances from getFunctionsArray().
        // The first PDFunction's eval(float[]) is configured to return new float[] {-0.5f, 0.9f}.
        // The second PDFunction's eval(float[]) is configured to return new float[] {-0.2f, 0.1f}.
        PDFunction mockFunction1 = createMockPDFunction(new float[] {-0.5f, 0.9f});
        PDFunction mockFunction2 = createMockPDFunction(new float[] {-0.2f, 0.1f});
        PDShading instance = new PDShading(new COSDictionary()) {
            @Override
            public PDFunction[] getFunctionsArray() {
                return new PDFunction[] {mockFunction1, mockFunction2};
            }
            @Override
            public Paint toPaint(Matrix matrix) {
                return null; // Not relevant for this test
            }
            @Override // Added missing implementation for abstract method
            public int getShadingType() {
                return 0; // Dummy value, not relevant for this test
            }
        };

        // Method calls:
        float[] input = new float[] {0.1f, 0.2f};
        float[] result = instance.evalFunction(input);

        // Assertions:
        Assertions.assertArrayEquals(new float[] {0.0f, 0.0f}, result, 0.001f);
    }

    @Test
    public void evalFunction_multipleFunctions_valuesAboveOne() throws IOException {
        // Setup: PDShading instance configured to return an array containing two PDFunction instances from getFunctionsArray().
        // The first PDFunction's eval(float[]) is configured to return new float[] {1.5f, 0.9f}.
        // The second PDFunction's eval(float[]) is configured to return new float[] {1.2f, 0.1f}.
        PDFunction mockFunction1 = createMockPDFunction(new float[] {1.5f, 0.9f});
        PDFunction mockFunction2 = createMockPDFunction(new float[] {1.2f, 0.1f});
        PDShading instance = new PDShading(new COSDictionary()) {
            @Override
            public PDFunction[] getFunctionsArray() {
                return new PDFunction[] {mockFunction1, mockFunction2};
            }
            @Override
            public Paint toPaint(Matrix matrix) {
                return null; // Not relevant for this test
            }
            @Override // Added missing implementation for abstract method
            public int getShadingType() {
                return 0; // Dummy value, not relevant for this test
            }
        };

        // Method calls:
        float[] input = new float[] {0.1f, 0.2f};
        float[] result = instance.evalFunction(input);

        // Assertions:
        Assertions.assertArrayEquals(new float[] {1.0f, 1.0f}, result, 0.001f);
    }

    @Test
    public void evalFunction_multipleFunctions_mixedValues() throws IOException {
        // Setup: PDShading instance configured to return an array containing three PDFunction instances from getFunctionsArray().
        // Their eval(float[]) methods are configured to return new float[] {-0.5f, X}, new float[] {0.5f, Y}, and new float[] {1.5f, Z} respectively.
        PDFunction mockFunction1 = createMockPDFunction(new float[] {-0.5f, 0.9f});
        PDFunction mockFunction2 = createMockPDFunction(new float[] {0.5f, 0.8f});
        PDFunction mockFunction3 = createMockPDFunction(new float[] {1.5f, 0.7f});
        PDShading instance = new PDShading(new COSDictionary()) {
            @Override
            public PDFunction[] getFunctionsArray() {
                return new PDFunction[] {mockFunction1, mockFunction2, mockFunction3};
            }
            @Override
            public Paint toPaint(Matrix matrix) {
                return null; // Not relevant for this test
            }
            @Override // Added missing implementation for abstract method
            public int getShadingType() {
                return 0; // Dummy value, not relevant for this test
            }
        };

        // Method calls:
        float[] input = new float[] {0.1f, 0.2f};
        float[] result = instance.evalFunction(input);

        // Assertions:
        Assertions.assertArrayEquals(new float[] {0.0f, 0.5f, 1.0f}, result, 0.001f);
    }

    @Test
    public void evalFunction_zeroFunctions() throws IOException {
        // Setup: PDShading instance configured to return an empty array of PDFunction instances from getFunctionsArray().
        PDShading instance = new PDShading(new COSDictionary()) {
            @Override
            public PDFunction[] getFunctionsArray() {
                return new PDFunction[] {};
            }
            @Override
            public Paint toPaint(Matrix matrix) {
                return null; // Not relevant for this test
            }
            @Override // Added missing implementation for abstract method
            public int getShadingType() {
                return 0; // Dummy value, not relevant for this test
            }
        };

        // Method calls:
        float[] input = new float[] {0.1f, 0.2f};
        float[] result = instance.evalFunction(input);

        // Assertions:
        Assertions.assertArrayEquals(new float[] {}, result);
    }

    @Test
    public void evalFunction_ioExceptionFromFunctionEval() throws Exception {
        // Setup: PDShading instance configured to return an array containing one PDFunction instance from getFunctionsArray().
        // This PDFunction instance's eval(float[]) method is configured to throw an IOException.
        PDFunction mockFunction = createThrowingMockPDFunction();
        PDShading instance = new PDShading(new COSDictionary()) {
            @Override
            public PDFunction[] getFunctionsArray() {
                return new PDFunction[] {mockFunction};
            }
            @Override
            public Paint toPaint(Matrix matrix) {
                return null; // Not relevant for this test
            }
            @Override // Added missing implementation for abstract method
            public int getShadingType() {
                return 0; // Dummy value, not relevant for this test
            }
        };

        // Method calls:
        float[] input = new float[] {0.1f, 0.2f};

        // Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.evalFunction(input));
    }
}