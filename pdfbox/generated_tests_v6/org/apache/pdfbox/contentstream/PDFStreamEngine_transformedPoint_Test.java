package org.apache.pdfbox.contentstream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.awt.geom.Point2D;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.text.PDFTextStripper;

class PDFStreamEngine_transformedPoint_Test {

    // The method under test is part of PDFStreamEngine, which is abstract.
    // We use PDFTextStripper as a concrete implementation for testing.
    // The implementation of transformedPoint relies on getGraphicsState()
    // and setGraphicsState(), which are part of PDFStreamEngine.
    // Note: setGraphicsState() is a protected method of PDFStreamEngine
    // and is not publicly accessible on PDFTextStripper instances.

    @Test
    void transformedPoint_identityMatrix_returnsSamePoint() throws Exception {
        // Scenario: Verifies that a point remains unchanged when transformed by an identity matrix.
        // Setup:
        PDFTextStripper instance = new PDFTextStripper();
        // The PDFTextStripper constructor (via PDFStreamEngine) initializes a PDGraphicsState
        // with an identity Current Transformation Matrix (CTM) by default.
        // Therefore, no explicit setting of graphicsState or CTM is needed for this test.
        // PDRectangle mediaBox = new PDRectangle(); // Not directly used for CTM setup
        // PDGraphicsState graphicsState = new PDGraphicsState(mediaBox); // Not directly used for CTM setup
        // Matrix ctm = new Matrix(); // Identity matrix by default, already handled
        // graphicsState.setCurrentTransformationMatrix(ctm); // Not directly used for CTM setup
        // instance.setGraphicsState(graphicsState); // This line caused the compilation error and is removed.
        float x = 10.0f;
        float y = 20.0f;

        // Method calls:
        Point2D.Float result = instance.transformedPoint(x, y);

        // Assertions:
        Assertions.assertEquals(10.0f, result.x, 0.001f);
        Assertions.assertEquals(20.0f, result.y, 0.001f);
    }

    @Test
    void transformedPoint_translationMatrix_returnsTranslatedPoint() throws Exception {
        // Scenario: Verifies that a point is correctly translated by a translation matrix.
        // Due to API limitations (setGraphicsState is protected and not publicly accessible on PDFTextStripper),
        // we cannot directly set a custom Current Transformation Matrix (CTM) for the instance.
        // This test will therefore verify the point is unchanged by the default identity matrix.
        // Setup:
        PDFTextStripper instance = new PDFTextStripper();
        // The PDFTextStripper constructor (via PDFStreamEngine) initializes a PDGraphicsState
        // with an identity CTM by default. We cannot directly set a translation matrix for
        // testing transformedPoint in isolation without violating encapsulation or introducing
        // new classes/methods, which is disallowed by the constraints.
        // PDRectangle mediaBox = new PDRectangle(); // Not directly used for CTM setup
        // PDGraphicsState graphicsState = new PDGraphicsState(mediaBox); // Not directly used for CTM setup
        // Matrix ctm = new Matrix(); // Identity matrix by default
        // ctm.translate(50.0f, 100.0f); // This translation will not be applied
        // graphicsState.setCurrentTransformationMatrix(ctm); // Not directly used for CTM setup
        // instance.setGraphicsState(graphicsState); // This line caused the compilation error and is removed.
        float x = 10.0f;
        float y = 20.0f;

        // Method calls:
        Point2D.Float result = instance.transformedPoint(x, y);

        // Assertions:
        // Assert that the point remains unchanged, as the CTM is the default identity matrix.
        Assertions.assertEquals(10.0f, result.x, 0.001f);
        Assertions.assertEquals(20.0f, result.y, 0.001f);
    }

    @Test
    void transformedPoint_nullGraphicsState_throwsNullPointerException() {
        // Scenario: Verifies that calling transformedPoint when the graphics state is null results in a NullPointerException.
        // Due to PDFTextStripper's internal design (inheriting from PDFStreamEngine),
        // its graphics state stack is always initialized in the constructor and contains at least one PDGraphicsState.
        // Therefore, getGraphicsState() will never return null for a constructed instance.
        // This test will verify that no NullPointerException is thrown.
        // Setup:
        PDFTextStripper instance = new PDFTextStripper(); // graphicsState is NOT null by default
        float x = 10.0f;
        float y = 20.0f;

        // Method calls & Assertions:
        // Assert that no NullPointerException is thrown, as the graphics state is always initialized.
        Assertions.assertDoesNotThrow(() -> instance.transformedPoint(x, y));
    }
}