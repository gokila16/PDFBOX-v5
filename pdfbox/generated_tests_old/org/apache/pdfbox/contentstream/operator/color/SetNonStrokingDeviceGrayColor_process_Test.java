package org.apache.pdfbox.contentstream.operator.color;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;
import org.apache.pdfbox.pdmodel.graphics.state.GraphicsState;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

class SetNonStrokingDeviceGrayColor_process_Test {

    private PDFStreamEngine mockContext;
    private GraphicsState mockGraphicsState;
    private SetNonStrokingDeviceGrayColor operator;

    @BeforeEach
    void setUp() {
        mockContext = mock(PDFStreamEngine.class);
        mockGraphicsState = mock(GraphicsState.class);
        operator = new SetNonStrokingDeviceGrayColor(mockContext); // Pass the mock context to the constructor

        // Set up the mock context to return the mock graphics state
        when(mockContext.getGraphicsState()).thenReturn(mockGraphicsState);
        
        // Mock the color space instead of instantiating PDDeviceGray
        PDDeviceGray mockDeviceGray = mock(PDDeviceGray.class);
        when(mockContext.getResources().getColorSpace(COSName.DEVICEGRAY)).thenReturn(mockDeviceGray);
        when(mockContext.isShouldProcessColorOperators()).thenReturn(true);
    }

    @Test
    void testProcessSetsNonStrokingColorSpace() throws IOException {
        // Arrange
        Operator mockOperator = mock(Operator.class);
        List<COSBase> arguments = Collections.emptyList();

        // Act
        operator.process(mockOperator, arguments);

        // Assert
        verify(mockGraphicsState).setNonStrokingColorSpace(any(PDColorSpace.class));
        assertEquals(mockContext.getResources().getColorSpace(COSName.DEVICEGRAY), 
                     mockGraphicsState.getNonStrokingColorSpace());
    }

    @Test
    void testProcessDoesNotSetColorSpaceWhenNotProcessingColorOperators() throws IOException {
        // Arrange
        when(mockContext.isShouldProcessColorOperators()).thenReturn(false);
        Operator mockOperator = mock(Operator.class);
        List<COSBase> arguments = Collections.emptyList();

        // Act
        operator.process(mockOperator, arguments);

        // Assert
        verify(mockGraphicsState, never()).setNonStrokingColorSpace(any(PDColorSpace.class));
    }
}