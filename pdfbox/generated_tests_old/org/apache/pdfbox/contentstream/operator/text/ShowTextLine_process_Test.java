package org.apache.pdfbox.contentstream.operator.text;

import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

class ShowTextLine_process_Test {

    private ShowTextLine showTextLine;
    private PDFStreamEngine mockContext;

    @BeforeEach
    void setUp() {
        mockContext = Mockito.mock(PDFStreamEngine.class);
        showTextLine = new ShowTextLine(mockContext); // Pass the mock context to the constructor
    }

    @Test
    void testProcess_withValidOperatorAndArguments() throws IOException {
        // Arrange
        // Create a mock Operator using a valid name
        Operator mockOperator = new Operator(OperatorName.SHOW_TEXT.getName());
        List<COSBase> mockArguments = Arrays.asList(mock(COSBase.class), mock(COSBase.class));

        // Act
        showTextLine.process(mockOperator, mockArguments);

        // Assert
        verify(mockContext, times(1)).processOperator(OperatorName.NEXT_LINE, null);
        verify(mockContext, times(1)).processOperator(OperatorName.SHOW_TEXT, mockArguments);
    }
}