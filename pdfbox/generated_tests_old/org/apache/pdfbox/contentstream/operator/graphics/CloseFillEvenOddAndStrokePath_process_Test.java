package org.apache.pdfbox.contentstream.operator.graphics;

import org.apache.pdfbox.contentstream.PDFGraphicsStreamEngine;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class CloseFillEvenOddAndStrokePath_process_Test {

    private PDFGraphicsStreamEngine mockContext;
    private CloseFillEvenOddAndStrokePath operator;
    private Operator mockOperator;
    private List<COSBase> mockOperands;

    @BeforeEach
    void setUp() {
        mockContext = Mockito.mock(PDFGraphicsStreamEngine.class);
        operator = new CloseFillEvenOddAndStrokePath(mockContext); // Pass the mock context to the constructor
        mockOperator = Mockito.mock(Operator.class); // Create a mock Operator
        mockOperands = Arrays.asList(); // Add relevant COSBase objects if needed
    }

    @Test
    void testProcessCallsClosePathAndFillEvenOddAndStroke() throws IOException {
        // Act
        operator.process(mockOperator, mockOperands);

        // Assert
        ArgumentCaptor<Operator> operatorCaptor = ArgumentCaptor.forClass(Operator.class);
        ArgumentCaptor<List<COSBase>> operandsCaptor = ArgumentCaptor.forClass(List.class);

        // Verify that CLOSE_PATH operator is called
        verify(mockContext, times(1)).processOperator(eq(OperatorName.CLOSE_PATH), operandsCaptor.capture());
        assertEquals(mockOperands, operandsCaptor.getValue(), "Operands for CLOSE_PATH should match");

        // Verify that FILL_EVEN_ODD_AND_STROKE operator is called
        verify(mockContext, times(1)).processOperator(eq(OperatorName.FILL_EVEN_ODD_AND_STROKE), operandsCaptor.capture());
        assertEquals(mockOperands, operandsCaptor.getValue(), "Operands for FILL_EVEN_ODD_AND_STROKE should match");
    }
}