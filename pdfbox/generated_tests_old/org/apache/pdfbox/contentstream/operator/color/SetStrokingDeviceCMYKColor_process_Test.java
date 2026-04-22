package org.apache.pdfbox.contentstream.operator.color;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceCMYK;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

class SetStrokingDeviceCMYKColor_process_Test {

    private PDFStreamEngine mockContext;
    private PDGraphicsState mockGraphicsState;
    private SetStrokingDeviceCMYKColor operator;

    @BeforeEach
    void setUp() {
        mockContext = mock(PDFStreamEngine.class);
        mockGraphicsState = mock(PDGraphicsState.class);
        
        // Create the operator with the required PDFStreamEngine
        operator = new SetStrokingDeviceCMYKColor(mockContext);

        // Mocking the behavior of the context
        when(mockContext.isShouldProcessColorOperators()).thenReturn(true);
        when(mockContext.getGraphicsState()).thenReturn(mockGraphicsState);
        
        // Mocking the color space to return a mock PDDeviceCMYK
        PDDeviceCMYK mockColorSpace = mock(PDDeviceCMYK.class);
        when(mockContext.getResources().getColorSpace(COSName.DEVICECMYK)).thenReturn(mockColorSpace);
    }

    @Test
    void testProcessSetsStrokingColorSpace() throws IOException {
        // Arrange
        Operator mockOperator = mock(Operator.class);
        List<COSBase> mockArguments = Collections.emptyList();

        // Act
        operator.process(mockOperator, mockArguments);

        // Assert
        verify(mockGraphicsState).setStrokingColorSpace(any(PDColorSpace.class));
        assertEquals(PDDeviceCMYK.class, mockGraphicsState.getStrokingColorSpace().getClass(), 
                     "The stroking color space should be set to DEVICECMYK.");
    }

    @Test
    void testProcessDoesNotSetColorSpaceWhenNotProcessing() throws IOException {
        // Arrange
        when(mockContext.isShouldProcessColorOperators()).thenReturn(false);
        Operator mockOperator = mock(Operator.class);
        List<COSBase> mockArguments = Collections.emptyList();

        // Act
        operator.process(mockOperator, mockArguments);

        // Assert
        verify(mockGraphicsState, never()).setStrokingColorSpace(any(PDColorSpace.class));
    }
}