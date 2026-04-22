package org.apache.pdfbox.contentstream.operator.color;

import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.*;

class SetNonStrokingColorSpace_process_Test {

    private SetNonStrokingColorSpace operator;
    private PDFStreamEngine mockContext;

    @BeforeEach
    void setUp() {
        // Assuming the constructor requires a PDFStreamEngine
        mockContext = Mockito.mock(PDFStreamEngine.class);
        operator = new SetNonStrokingColorSpace(mockContext); // Pass the mock context to the constructor
    }

    @Test
    void testProcess_WithEmptyArguments_ShouldNotThrowException() throws IOException {
        // Arrange
        Operator mockOperator = Mockito.mock(Operator.class);
        List<COSBase> arguments = Collections.emptyList();

        // Act & Assert
        operator.process(mockOperator, arguments); // This should not throw an exception
    }
}