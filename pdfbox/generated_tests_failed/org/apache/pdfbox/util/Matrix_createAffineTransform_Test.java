package org.apache.pdfbox.util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import java.awt.geom.AffineTransform;

public class Matrix_createAffineTransform_Test {

    // ASSUMPTION: The Matrix class exists in the org.apache.pdfbox.util package
    // and has a public constructor `Matrix(float[] values)` that initializes its internal `single` array.
    // It also has the method `public AffineTransform createAffineTransform()`.
    // The internal `single` array is assumed to be a float[9] representing a 3x3 matrix.
    // The `createAffineTransform()` method is assumed to map the `single` array elements
    // to the AffineTransform constructor parameters as follows:
    // new AffineTransform(single[0], single[1], single[3], single[4], single[6], single[7])
    // where:
    // single[0] = m00 (scaleX)
    // single[1] = m10 (shearY)
    // single[3] = m01 (shearX)
    // single[4] = m11 (scaleY)
    // single[6] = m02 (translateX)
    // single[7] = m12 (translateY)

    @Test
    void createAffineTransform_identityMatrix() throws Exception {
        // Scenario: Verifies that an identity `Matrix` correctly produces an identity `AffineTransform`.
        // Covers branches: Branch 1
        // Setup:
        float[] identityValues = { 1f, 0f, 0f, 0f, 1f, 0f, 0f, 0f, 1f }; // Represents an identity matrix
        Matrix matrix = new Matrix(identityValues);
        // Method calls:
        AffineTransform affineTransform = matrix.createAffineTransform();
        // Assertions:
        Assertions.assertEquals(1.0, affineTransform.getScaleX());
        Assertions.assertEquals(0.0, affineTransform.getShearY());
        Assertions.assertEquals(0.0, affineTransform.getShearX());
        Assertions.assertEquals(1.0, affineTransform.getScaleY());
        Assertions.assertEquals(0.0, affineTransform.getTranslateX());
        Assertions.assertEquals(0.0, affineTransform.getTranslateY());
    }

    @Test
    void createAffineTransform_translationMatrix() throws Exception {
        // Scenario: Verifies that a `Matrix` representing only translation correctly produces an `AffineTransform` with translation.
        // Covers branches: Branch 1
        // Setup:
        float tx = 10.5f;
        float ty = 20.25f;
        float[] translationValues = { 1f, 0f, 0f, 0f, 1f, 0f, tx, ty, 1f }; // Identity with translation
        Matrix matrix = new Matrix(translationValues);
        // Method calls:
        AffineTransform affineTransform = matrix.createAffineTransform();
        // Assertions:
        Assertions.assertEquals(1.0, affineTransform.getScaleX());
        Assertions.assertEquals(0.0, affineTransform.getShearY());
        Assertions.assertEquals(0.0, affineTransform.getShearX());
        Assertions.assertEquals(1.0, affineTransform.getScaleY());
        Assertions.assertEquals(tx, affineTransform.getTranslateX(), 0.001); // Using delta for float comparison
        Assertions.assertEquals(ty, affineTransform.getTranslateY(), 0.001);
    }

    @Test
    void createAffineTransform_scaleAndShearMatrix() throws Exception {
        // Scenario: Verifies that a `Matrix` with scaling and shearing components correctly produces an `AffineTransform`.
        // Covers branches: Branch 1
        // Setup:
        float scaleX = 2.0f;
        float shearY = 0.5f;
        float shearX = 0.3f;
        float scaleY = 3.0f;
        float tx = 5.0f;
        float ty = 7.0f;
        float[] matrixValues = { scaleX, shearY, 0f, shearX, scaleY, 0f, tx, ty, 1f }; // Combined transformation
        Matrix matrix = new Matrix(matrixValues);
        // Method calls:
        AffineTransform affineTransform = matrix.createAffineTransform();
        // Assertions:
        Assertions.assertEquals(scaleX, affineTransform.getScaleX(), 0.001);
        Assertions.assertEquals(shearY, affineTransform.getShearY(), 0.001);
        Assertions.assertEquals(shearX, affineTransform.getShearX(), 0.001);
        Assertions.assertEquals(scaleY, affineTransform.getScaleY(), 0.001);
        Assertions.assertEquals(tx, affineTransform.getTranslateX(), 0.001);
        Assertions.assertEquals(ty, affineTransform.getTranslateY(), 0.001);
    }

    @Test
    void createAffineTransform_nullSingleArray_throwsNullPointerException() {
        // Scenario: Verifies that calling the method when the internal `single` array is null throws a `NullPointerException`.
        // Covers branches: Branch 2
        // Setup:
        Matrix matrix = new Matrix((float[]) null);
        // Method calls:
        Executable executable = () -> matrix.createAffineTransform();
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, executable);
    }

    @Test
    void createAffineTransform_insufficientSingleArray_throwsArrayIndexOutOfBoundsException() {
        // Scenario: Verifies that calling the method when the internal `single` array has fewer than 8 elements throws an `ArrayIndexOutOfBoundsException`.
        // Covers branches: Branch 3
        // Setup:
        float[] shortArray = { 1f, 0f, 0f, 0f, 1f, 0f, 0f }; // 7 elements, missing index 7
        Matrix matrix = new Matrix(shortArray);
        // Method calls:
        Executable executable = () -> matrix.createAffineTransform();
        // Assertions:
        Assertions.assertThrows(ArrayIndexOutOfBoundsException.class, executable);
    }
}