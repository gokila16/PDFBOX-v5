package org.apache.pdfbox.contentstream.operator.graphics;

import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.graphics.PDFGraphicsStreamEngine;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.geom.Point2D;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

class CurveToReplicateInitialPoint_process_Test {

    private CurveToReplicateInitialPoint curveToReplicateInitialPoint;
    private PDFGraphicsStreamEngine mockGraphicsStreamEngine;

    @BeforeEach
    void setUp() {
        mockGraphicsStreamEngine = mock(PDFGraphicsStreamEngine.class);
        curveToReplicateInitialPoint = new CurveToReplicateInitialPoint(mockGraphicsStreamEngine);
    }

    @Test
    void testProcess_WithValidOperands_CreatesCurveTo() throws IOException {
        // Arrange
        Operator mockOperator = mock(Operator.class);
        List<COSBase> operands = Arrays.asList(
                new COSNumber(100), // x2
                new COSNumber(200), // y2
                new COSNumber(300), // x3
                new COSNumber(400)  // y3
        );

        Point2D currentPoint = new Point2D.Float(50, 50);
        when(mockGraphicsStreamEngine.getCurrentPoint()).thenReturn(currentPoint);
        when(mockGraphicsStreamEngine.transformedPoint(100, 200)).thenReturn(new Point2D.Float(100, 200));
        when(mockGraphicsStreamEngine.transformedPoint(300, 400)).thenReturn(new Point2D.Float(300, 400));

        // Act
        curveToReplicateInitialPoint.process(mockOperator, operands);

        // Assert
        verify(mockGraphicsStreamEngine).curveTo(50f, 50f, 100f, 200f, 300f, 400f);
    }

    @Test
    void testProcess_WithInsufficientOperands_ThrowsIOException() {
        // Arrange
        Operator mockOperator = mock(Operator.class);
        List<COSBase> operands = Arrays.asList(new COSNumber(100)); // Only one operand

        // Act & Assert
        Exception exception = org.junit.jupiter.api.Assertions.assertThrows(IOException.class, () -> {
            curveToReplicateInitialPoint.process(mockOperator, operands);
        });

        // Verify the exception message if needed
        String expectedMessage = "Missing operands for operator";
        String actualMessage = exception.getMessage();
        org.junit.jupiter.api.Assertions.assertTrue(actualMessage.contains(expectedMessage));
    }

    @Test
    void testProcess_WithNullCurrentPoint_MovesToPoint3() throws IOException {
        // Arrange
        Operator mockOperator = mock(Operator.class);
        List<COSBase> operands = Arrays.asList(
                new COSNumber(100), // x2
                new COSNumber(200), // y2
                new COSNumber(300), // x3
                new COSNumber(400)  // y3
        );

        when(mockGraphicsStreamEngine.getCurrentPoint()).thenReturn(null);
        when(mockGraphicsStreamEngine.transformedPoint(100, 200)).thenReturn(new Point2D.Float(100, 200));
        when(mockGraphicsStreamEngine.transformedPoint(300, 400)).thenReturn(new Point2D.Float(300, 400));

        // Act
        curveToReplicateInitialPoint.process(mockOperator, operands);

        // Assert
        verify(mockGraphicsStreamEngine).moveTo(300f, 400f);
        verify(mockGraphicsStreamEngine, never()).curveTo(anyFloat(), anyFloat(), anyFloat(), anyFloat(), anyFloat(), anyFloat());
    }
}