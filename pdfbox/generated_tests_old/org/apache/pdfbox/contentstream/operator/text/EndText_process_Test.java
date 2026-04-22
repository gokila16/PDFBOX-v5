package org.apache.pdfbox.contentstream.operator.text;

import static org.mockito.Mockito.*;

import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

class EndText_process_Test {

    private PDFStreamEngine mockContext;
    private EndText endTextOperator;

    @BeforeEach
    void setUp() {
        mockContext = mock(PDFStreamEngine.class);
        endTextOperator = new EndText(mockContext); // Pass the mockContext to the constructor
    }

    @Test
    void testProcessCallsEndText() throws IOException {
        // Arrange
        Operator operator = new Operator("ET"); // Create a real instance of Operator
        List<COSBase> mockArguments = Collections.emptyList();

        // Act
        endTextOperator.process(operator, mockArguments);

        // Assert
        verify(mockContext, times(1)).endText();
    }
}