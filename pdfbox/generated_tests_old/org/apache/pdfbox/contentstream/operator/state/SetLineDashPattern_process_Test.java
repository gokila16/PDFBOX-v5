package org.apache.pdfbox.contentstream.operator.state;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat; // Use COSFloat as a concrete implementation of COSNumber
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class SetLineDashPattern_process_Test {

    private SetLineDashPattern setLineDashPattern;
    private Operator mockOperator;
    private PDFStreamEngine mockPDFStreamEngine;

    @BeforeEach
    void setUp() {
        mockPDFStreamEngine = mock(PDFStreamEngine.class);
        setLineDashPattern = new SetLineDashPattern(mockPDFStreamEngine);
        mockOperator = mock(Operator.class);
    }

    @Test
    void testProcess_WithValidArguments_SetsLineDashPattern() throws Exception {
        // Arrange
        COSArray dashArray = new COSArray();
        dashArray.add(new COSFloat(3)); // Use COSFloat as a concrete implementation of COSNumber
        dashArray.add(new COSFloat(1)); // Use COSFloat as a concrete implementation of COSNumber
        List<COSBase> arguments = Arrays.asList(dashArray, new COSFloat(0)); // Use COSFloat for the second argument

        // Act
        setLineDashPattern.process(mockOperator, arguments);

        // Assert
        // Verify that the setLineDashPattern method was called with the correct parameters
        verify(mockPDFStreamEngine).setLineDashPattern(dashArray, 0);
    }

    @Test
    void testProcess_WithInsufficientArguments_ThrowsMissingOperandException() {
        // Arrange
        List<COSBase> arguments = Arrays.asList(new COSArray());

        // Act & Assert
        assertThrows(MissingOperandException.class, () -> {
            setLineDashPattern.process(mockOperator, arguments);
        });
    }

    @Test
    void testProcess_WithNonNumberInDashArray_ResetsDashArray() throws Exception {
        // Arrange
        COSArray dashArray = new COSArray();
        dashArray.add(new COSFloat(3)); // Use COSFloat as a concrete implementation of COSNumber
        dashArray.add(new COSBase() {}); // Non-number element
        List<COSBase> arguments = Arrays.asList(dashArray, new COSFloat(0)); // Use COSFloat for the second argument

        // Act
        setLineDashPattern.process(mockOperator, arguments);

        // Assert
        // Verify that the setLineDashPattern method was called with an empty COSArray
        verify(mockPDFStreamEngine).setLineDashPattern(new COSArray(), 0);
    }
}