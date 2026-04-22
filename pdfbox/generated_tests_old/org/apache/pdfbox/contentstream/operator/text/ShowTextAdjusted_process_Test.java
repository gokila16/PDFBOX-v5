package org.apache.pdfbox.contentstream.operator.text;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

class ShowTextAdjusted_process_Test {

    private ShowTextAdjusted showTextAdjusted;
    private PDFStreamEngine mockContext;

    @BeforeEach
    void setUp() {
        mockContext = mock(PDFStreamEngine.class);
        showTextAdjusted = new ShowTextAdjusted(mockContext); // Pass the mock context to the constructor
    }

    @Test
    void testProcess_WithEmptyArguments_ShouldReturnWithoutProcessing() throws IOException {
        // Arrange
        Operator mockOperator = mock(Operator.class);
        List<COSBase> emptyArguments = Collections.emptyList();

        // Act
        showTextAdjusted.process(mockOperator, emptyArguments);

        // Assert
        verify(mockContext, never()).showTextStrings(any(COSArray.class));
    }

    @Test
    void testProcess_WithNonArrayArgument_ShouldReturnWithoutProcessing() throws IOException {
        // Arrange
        Operator mockOperator = mock(Operator.class);
        COSBase nonArrayArgument = mock(COSBase.class);
        List<COSBase> arguments = Collections.singletonList(nonArrayArgument);

        // Act
        showTextAdjusted.process(mockOperator, arguments);

        // Assert
        verify(mockContext, never()).showTextStrings(any(COSArray.class));
    }

    @Test
    void testProcess_WithNullTextMatrix_ShouldReturnWithoutProcessing() throws IOException {
        // Arrange
        Operator mockOperator = mock(Operator.class);
        COSArray validArrayArgument = mock(COSArray.class);
        List<COSBase> arguments = Collections.singletonList(validArrayArgument);
        when(mockContext.getTextMatrix()).thenReturn(null);

        // Act
        showTextAdjusted.process(mockOperator, arguments);

        // Assert
        verify(mockContext, never()).showTextStrings(any(COSArray.class));
    }

    @Test
    void testProcess_WithValidArguments_ShouldCallShowTextStrings() throws IOException {
        // Arrange
        Operator mockOperator = mock(Operator.class);
        COSArray validArrayArgument = mock(COSArray.class);
        List<COSBase> arguments = Collections.singletonList(validArrayArgument);
        // Mocking the getTextMatrix method to return a non-null value
        when(mockContext.getTextMatrix()).thenReturn(new COSArray()); // Use a mock COSArray instead of Matrix

        // Act
        showTextAdjusted.process(mockOperator, arguments);

        // Assert
        verify(mockContext, times(1)).showTextStrings(validArrayArgument);
    }
}