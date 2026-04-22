package org.apache.pdfbox.contentstream.operator.text;

import static org.mockito.Mockito.*;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BeginText_process_Test {

    private PDFStreamEngine mockContext;
    private BeginText beginTextOperator; // Assuming the class containing the process method is named BeginText

    @BeforeEach
    void setUp() {
        mockContext = mock(PDFStreamEngine.class);
        beginTextOperator = new BeginText(mockContext); // Assuming a constructor that accepts PDFStreamEngine
    }

    @Test
    void testProcessCallsBeginText() throws IOException {
        // Arrange
        Operator operator = mock(Operator.class); // Mock the Operator instead of creating a real instance
        when(operator.getName()).thenReturn("BT"); // Assuming getName() returns the command string
        List<COSBase> mockArguments = Collections.emptyList();

        // Act
        beginTextOperator.process(operator, mockArguments);

        // Assert
        verify(mockContext, times(1)).beginText();
    }
}