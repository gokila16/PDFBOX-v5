package org.apache.pdfbox.contentstream.operator.graphics;

import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat; // Use COSFloat instead of COSNumber
import org.apache.pdfbox.pdmodel.graphics.PDFGraphicsStreamEngine;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.geom.Point2D;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue; // Import assertTrue from JUnit
import static org.mockito.Mockito.*;

class CurveTo_process_Test {

    private PDFGraphicsStreamEngine mockGraphicsStreamEngine;
    private CurveTo curveToOperator;

    @BeforeEach
    void setUp() {
        mockGraphicsStreamEngine = mock(PDFGraphicsStreamEngine.class);
        curveToOperator = new CurveTo(mockGraphicsStreamEngine); // Pass the mock to the constructor
    }

    @Test
    void testProcess_WithValidOperands_CallsCurveTo() throws IOException {
        // Arrange
        Operator mockOperator = mock(Operator.class);
        List<COSBase> operands = Arrays.asList(
                new COSFloat(10), new COSFloat(20),
                new COSFloat(30), new COSFloat(40),
                new COSFloat(50), new COSFloat(60)
        );

        when(mockGraphicsStreamEngine.transformedPoint(10, 20)).thenReturn(new Point2D.Float(10, 20));
        when(mockGraphicsStreamEngine.transformedPoint(30, 40)).thenReturn(new Point2D.Float(30, 40));
        when(mockGraphicsStreamEngine.transformedPoint(50, 60)).thenReturn(new Point2D.Float(50, 60));
        when(mockGraphicsStreamEngine.getCurrentPoint()).thenReturn(new Point2D.Float(0, 0));

        // Act
        curveToOperator.process(mockOperator, operands);

        // Assert
        verify(mockGraphicsStreamEngine).curveTo(10, 20, 30, 40, 50, 60);
    }

    @Test
    void testProcess_WithInsufficientOperands_ThrowsIOException() {
        // Arrange
        Operator mockOperator = mock(Operator.class);
        List<COSBase> operands = Arrays.asList(new COSFloat(10), new COSFloat(20));

        // Act & Assert
        Exception exception = org.junit.jupiter.api.Assertions.assertThrows(IOException.class, () -> {
            curveToOperator.process(mockOperator, operands);
        });

        String expectedMessage = "Missing operands for operator";
        String actualMessage = exception.getMessage();

        // Assert
        assertTrue(actualMessage.contains(expectedMessage));
    }

    @Test
    void testProcess_WithInvalidOperandTypes_DoesNotCallCurveTo() throws IOException {
        // Arrange
        Operator mockOperator = mock(Operator.class);
        List<COSBase> operands = Arrays.asList(
                new COSFloat(10), new COSFloat(20),
                new COSFloat(30), new COSFloat(40),
                new COSFloat(50) // Missing the sixth operand
        );

        // Act
        curveToOperator.process(mockOperator, operands);

        // Assert
        verify(mockGraphicsStreamEngine, never()).curveTo(anyFloat(), anyFloat(), anyFloat(), anyFloat(), anyFloat(), anyFloat());
    }
}