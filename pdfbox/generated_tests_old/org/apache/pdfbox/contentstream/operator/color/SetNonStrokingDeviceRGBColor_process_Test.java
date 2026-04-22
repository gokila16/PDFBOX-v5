package org.apache.pdfbox.contentstream.operator.color;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.state.GraphicsState; // Ensure this class is available in your project
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

class SetNonStrokingDeviceRGBColor_process_Test {

    private SetNonStrokingDeviceRGBColor operator;
    private PDFStreamEngine mockContext;
    private GraphicsState mockGraphicsState;
    private PDColorSpace mockColorSpace;

    @BeforeEach
    void setUp() {
        mockContext = mock(PDFStreamEngine.class);
        operator = new SetNonStrokingDeviceRGBColor(); // Adjusted to use default constructor
        mockGraphicsState = mock(GraphicsState.class);
        mockColorSpace = mock(PDColorSpace.class);
        
        // Set up the mock context to return the mock graphics state and color space
        when(mockContext.isShouldProcessColorOperators()).thenReturn(true);
        when(mockContext.getResources().getColorSpace(COSName.DEVICERGB)).thenReturn(mockColorSpace);
        when(mockContext.getGraphicsState()).thenReturn(mockGraphicsState);
        
        // Inject the mock context into the operator
        operator.setContext(mockContext);
    }

    @Test
    void testProcessSetsNonStrokingColorSpace() throws IOException {
        // Arrange
        Operator mockOperator = mock(Operator.class);
        List<COSBase> mockArguments = Collections.emptyList();

        // Act
        operator.process(mockOperator, mockArguments);

        // Assert
        verify(mockGraphicsState).setNonStrokingColorSpace(mockColorSpace);
    }

    @Test
    void testProcessDoesNotSetColorSpaceWhenNotProcessingColorOperators() throws IOException {
        // Arrange
        when(mockContext.isShouldProcessColorOperators()).thenReturn(false);
        Operator mockOperator = mock(Operator.class);
        List<COSBase> mockArguments = Collections.emptyList();

        // Act
        operator.process(mockOperator, mockArguments);

        // Assert
        verify(mockGraphicsState, never()).setNonStrokingColorSpace(any());
    }
}