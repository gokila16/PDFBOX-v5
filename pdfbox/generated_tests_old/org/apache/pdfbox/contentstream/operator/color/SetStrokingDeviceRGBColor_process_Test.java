package org.apache.pdfbox.contentstream.operator.color;

import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.apache.pdfbox.pdmodel.graphics.state.GraphicsState;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class SetStrokingDeviceRGBColor_process_Test {

    private SetStrokingDeviceRGBColor operator;
    private PDFStreamEngine mockContext;
    private GraphicsState mockGraphicsState;

    @BeforeEach
    void setUp() {
        // Assuming the constructor of SetStrokingDeviceRGBColor requires a PDFStreamEngine
        mockContext = Mockito.mock(PDFStreamEngine.class);
        operator = new SetStrokingDeviceRGBColor(mockContext);
        mockGraphicsState = Mockito.mock(GraphicsState.class);
        
        // Set up the mock context to return the mock graphics state
        when(mockContext.getGraphicsState()).thenReturn(mockGraphicsState);
        when(mockContext.isShouldProcessColorOperators()).thenReturn(true);
        
        // Use a mock for PDDeviceRGB since we cannot instantiate it directly
        PDDeviceRGB mockPDDeviceRGB = Mockito.mock(PDDeviceRGB.class);
        when(mockContext.getResources().getColorSpace(COSName.DEVICERGB)).thenReturn(mockPDDeviceRGB);
    }

    @Test
    void testProcessSetsStrokingColorSpaceToDeviceRGB() throws IOException {
        // Arrange
        Operator mockOperator = Mockito.mock(Operator.class);
        List<COSBase> arguments = Collections.emptyList();

        // Act
        operator.process(mockOperator, arguments);

        // Assert
        verify(mockGraphicsState).setStrokingColorSpace(any(PDColorSpace.class));
        // Since we are using a mock, we cannot check the class directly, but we can verify the interaction
        verify(mockGraphicsState).setStrokingColorSpace(Mockito.any(PDDeviceRGB.class));
    }

    @Test
    void testProcessDoesNotSetColorSpaceWhenNotProcessingColorOperators() throws IOException {
        // Arrange
        when(mockContext.isShouldProcessColorOperators()).thenReturn(false);
        Operator mockOperator = Mockito.mock(Operator.class);
        List<COSBase> arguments = Collections.emptyList();

        // Act
        operator.process(mockOperator, arguments);

        // Assert
        verify(mockGraphicsState, never()).setStrokingColorSpace(any(PDColorSpace.class));
    }
}