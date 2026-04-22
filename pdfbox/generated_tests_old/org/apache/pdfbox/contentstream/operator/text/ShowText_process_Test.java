package org.apache.pdfbox.contentstream.operator.text;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.*;

class ShowText_process_Test {

    private ShowText showTextOperator;
    private PDFStreamEngine mockContext;

    @BeforeEach
    void setUp() {
        mockContext = mock(PDFStreamEngine.class); // Mocking PDFStreamEngine
        showTextOperator = new ShowText(mockContext); // Using the constructor that takes PDFStreamEngine
    }

    @Test
    void testProcess_WithValidCOSString_ShouldCallShowTextString() throws IOException {
        // Arrange
        Operator mockOperator = mock(Operator.class); // Mocking Operator
        COSString validString = new COSString("Hello, PDFBox!");
        List<COSBase> arguments = Collections.singletonList(validString);
        
        // Act
        showTextOperator.process(mockOperator, arguments);

        // Assert
        verify(mockContext, times(1)).showTextString(validString.getBytes());
    }

    @Test
    void testProcess_WithEmptyArguments_ShouldNotCallShowTextString() throws IOException {
        // Arrange
        Operator mockOperator = mock(Operator.class); // Mocking Operator
        List<COSBase> emptyArguments = Collections.emptyList();
        
        // Act
        showTextOperator.process(mockOperator, emptyArguments);

        // Assert
        verify(mockContext, never()).showTextString(any());
    }

    @Test
    void testProcess_WithNonCOSStringArgument_ShouldNotCallShowTextString() throws IOException {
        // Arrange
        Operator mockOperator = mock(Operator.class); // Mocking Operator
        COSBase nonStringArgument = mock(COSBase.class); // Mocking a non-COSString argument
        List<COSBase> arguments = Collections.singletonList(nonStringArgument);
        
        // Act
        showTextOperator.process(mockOperator, arguments);

        // Assert
        verify(mockContext, never()).showTextString(any());
    }

    @Test
    void testProcess_WithNullTextMatrix_ShouldNotCallShowTextString() throws IOException {
        // Arrange
        Operator mockOperator = mock(Operator.class); // Mocking Operator
        COSString validString = new COSString("Hello, PDFBox!");
        List<COSBase> arguments = Collections.singletonList(validString);
        
        // Simulating null text matrix
        when(mockContext.getTextMatrix()).thenReturn(null);

        // Act
        showTextOperator.process(mockOperator, arguments);

        // Assert
        verify(mockContext, never()).showTextString(any());
    }
}