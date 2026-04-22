package org.apache.pdfbox.contentstream.operator.graphics;

import static org.mockito.Mockito.*;

import org.apache.pdfbox.contentstream.PDFGraphicsStreamEngine;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

class CloseAndStrokePath_process_Test {

    private PDFGraphicsStreamEngine mockContext;
    private CloseAndStrokePath closeAndStrokePath;

    @BeforeEach
    void setUp() {
        mockContext = mock(PDFGraphicsStreamEngine.class);
        closeAndStrokePath = new CloseAndStrokePath(mockContext);
    }

    @Test
    void testProcessCallsCloseAndStrokePath() throws IOException {
        // Arrange
        // Create a real Operator instance with a valid name
        Operator operator = new Operator(OperatorName.CLOSE_PATH.getName());
        List<COSBase> mockArguments = Arrays.asList(mock(COSBase.class), mock(COSBase.class));

        // Act
        closeAndStrokePath.process(operator, mockArguments);

        // Assert
        verify(mockContext, times(1)).processOperator(OperatorName.CLOSE_PATH, mockArguments);
        verify(mockContext, times(1)).processOperator(OperatorName.STROKE_PATH, mockArguments);
    }
}