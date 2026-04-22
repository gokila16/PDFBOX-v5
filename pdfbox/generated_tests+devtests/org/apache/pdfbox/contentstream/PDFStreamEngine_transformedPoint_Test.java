package org.apache.pdfbox.contentstream;

import java.awt.geom.Point2D;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDFStreamEngine_transformedPoint_Test {

    private PDFStreamEngine pdfStreamEngine;

    @BeforeEach
    public void setUp() {
        pdfStreamEngine = new PDFStreamEngine() {
            // Provide an implementation of the abstract methods here
        };
    }

    @Test
    public void testTransformedPoint_normalCase() {
        Point2D.Float result = pdfStreamEngine.transformedPoint(10.0f, 20.0f);
        assertNotNull(result);
        assertEquals(10.0f, result.x);
        assertEquals(20.0f, result.y);
    }

    @Test
    public void testTransformedPoint_edgeCase() {
        Point2D.Float result = pdfStreamEngine.transformedPoint(0.0f, 0.0f);
        assertNotNull(result);
        assertEquals(0.0f, result.x);
        assertEquals(0.0f, result.y);
    }

    @Test
    public void testTransformedPoint_negativeCoordinates() {
        Point2D.Float result = pdfStreamEngine.transformedPoint(-5.0f, -10.0f);
        assertNotNull(result);
        assertEquals(-5.0f, result.x);
        assertEquals(-10.0f, result.y);
    }
}