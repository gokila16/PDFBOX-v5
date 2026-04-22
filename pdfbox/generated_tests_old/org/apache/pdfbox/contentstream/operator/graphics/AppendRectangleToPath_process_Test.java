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

class AppendRectangleToPath_process_Test {

    private AppendRectangleToPath operator;
    private PDFGraphicsStreamEngine graphicsStreamEngine;

    @BeforeEach
    void setUp() {
        graphicsStreamEngine = mock(PDFGraphicsStreamEngine.class);
        operator = new AppendRectangleToPath(graphicsStreamEngine); // Pass the mock to the constructor
    }

    @Test
    void testProcess_withValidOperands_shouldAppendRectangle() throws IOException {
        // Arrange
        Operator testOperator = new Operator("AppendRectangle");
        List<COSBase> operands = Arrays.asList(
                new COSNumber(10), // x
                new COSNumber(20), // y
                new COSNumber(30), // width
                new COSNumber(40)  // height
        );

        Point2D transformedPoint1 = new Point2D.Float(10, 20);
        Point2D transformedPoint2 = new Point2D.Float(40, 20);
        Point2D transformedPoint3 = new Point2D.Float(40, 60);
        Point2D transformedPoint4 = new Point2D.Float(10, 60);

        when(graphicsStreamEngine.transformedPoint(10, 20)).thenReturn(transformedPoint1);
        when(graphicsStreamEngine.transformedPoint(40, 20)).thenReturn(transformedPoint2);
        when(graphicsStreamEngine.transformedPoint(40, 60)).thenReturn(transformedPoint3);
        when(graphicsStreamEngine.transformedPoint(10, 60)).thenReturn(transformedPoint4);

        // Act
        operator.process(testOperator, operands);

        // Assert
        verify(graphicsStreamEngine).appendRectangle(transformedPoint1, transformedPoint2, transformedPoint3, transformedPoint4);
    }

    @Test
    void testProcess_withInsufficientOperands_shouldThrowIOException() {
        // Arrange
        Operator testOperator = new Operator("AppendRectangle");
        List<COSBase> insufficientOperands = Arrays.asList(
                new COSNumber(10), // x
                new COSNumber(20)  // y
                // Missing width and height
        );

        // Act & Assert
        Exception exception = org.junit.jupiter.api.Assertions.assertThrows(IOException.class, () -> {
            operator.process(testOperator, insufficientOperands);
        });

        String expectedMessage = "Missing operands for operator: " + testOperator.getName();
        String actualMessage = exception.getMessage();

        org.junit.jupiter.api.Assertions.assertTrue(actualMessage.contains(expectedMessage));
    }

    @Test
    void testProcess_withInvalidOperandTypes_shouldNotAppendRectangle() throws IOException {
        // Arrange
        Operator testOperator = new Operator("AppendRectangle");
        List<COSBase> invalidOperands = Arrays.asList(
                new COSNumber(10), // x
                new COSNumber(20), // y
                new COSNumber(30), // width
                new COSBase() { // Invalid type for height (using an anonymous class)
                    @Override
                    public void accept(org.apache.pdfbox.cos.ICOSVisitor visitor) {
                        // No implementation needed for this test
                    }
                }
        );

        // Act
        operator.process(testOperator, invalidOperands);

        // Assert
        verify(graphicsStreamEngine, never()).appendRectangle(any(), any(), any(), any());
    }
}