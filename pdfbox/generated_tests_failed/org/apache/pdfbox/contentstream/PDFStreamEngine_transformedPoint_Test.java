package org.apache.pdfbox.contentstream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.awt.geom.Point2D;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;
import org.apache.pdfbox.util.Matrix;

public class PDFStreamEngine_transformedPoint_Test {

    @Test
    void transformedPointWithDefaultCTM() throws Exception {
        // Setup
        PDFStreamEngine instance = new PDFTextStripper();
        // The PDFStreamEngine's graphicsState must be initialized for transformedPoint to work.
        // By default, it's null until a page is processed or explicitly set.
        PDGraphicsState graphicsState = new PDGraphicsState();
        Matrix ctm = new Matrix(); // Default constructor creates an identity matrix
        graphicsState.setCurrentTransformationMatrix(ctm);
        instance.setGraphicsState(graphicsState); // Initialize the graphics state

        float x = 10.0f;
        float y = 20.0f;

        // Method calls
        Point2D.Float result = instance.transformedPoint(x, y);

        // Assertions
        Assertions.assertEquals(10.0f, result.x, 0.001f);
        Assertions.assertEquals(20.0f, result.y, 0.001f);
    }
}