package org.apache.pdfbox.contentstream.operator.state;

import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.apache.pdfbox.pdmodel.graphics.state.PDFGraphicsState; // Assuming this is the correct class to use
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.exceptions.MissingOperandException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SetGraphicsStateParameters_process_Test {

    private SetGraphicsStateParameters setGraphicsStateParameters;
    private PDFGraphicsState mockContext; // Changed to PDFGraphicsState
    private PDExtendedGraphicsState mockGraphicsState;

    @BeforeEach
    void setUp() {
        // Initialize the SetGraphicsStateParameters with a mock PDFGraphicsState
        mockContext = mock(PDFGraphicsState.class); // Changed to PDFGraphicsState
        setGraphicsStateParameters = new SetGraphicsStateParameters(mockContext);
        mockGraphicsState = mock(PDExtendedGraphicsState.class);
        when(mockContext.getGraphicsState()).thenReturn(mockGraphicsState);
    }

    @Test
    void testProcess_ValidGraphicsStateName_SetsGraphicsState() throws IOException {
        // Arrange
        COSName graphicsStateName = COSName.getPDFName("ValidGraphicsState");
        List<COSBase> arguments = Collections.singletonList(graphicsStateName);
        when(mockContext.getResources().getExtGState(graphicsStateName)).thenReturn(mockGraphicsState);

        // Act
        setGraphicsStateParameters.process(new Operator("gs"), arguments);

        // Assert
        verify(mockGraphicsState).copyIntoGraphicsState(mockContext.getGraphicsState());
    }

    @Test
    void testProcess_EmptyArguments_ThrowsMissingOperandException() {
        // Arrange
        List<COSBase> emptyArguments = Collections.emptyList();

        // Act & Assert
        MissingOperandException exception = assertThrows(MissingOperandException.class, () -> {
            setGraphicsStateParameters.process(new Operator("gs"), emptyArguments);
        });
        assertEquals("Missing operand for operator: gs", exception.getMessage());
    }

    @Test
    void testProcess_NonCOSNameArgument_DoesNotSetGraphicsState() throws IOException {
        // Arrange
        COSBase nonCOSNameArgument = mock(COSBase.class);
        List<COSBase> arguments = Collections.singletonList(nonCOSNameArgument);

        // Act
        setGraphicsStateParameters.process(new Operator("gs"), arguments);

        // Assert
        verify(mockGraphicsState, never()).copyIntoGraphicsState(any());
    }

    @Test
    void testProcess_InvalidGraphicsStateName_DoesNotSetGraphicsState() throws IOException {
        // Arrange
        COSName invalidGraphicsStateName = COSName.getPDFName("InvalidGraphicsState");
        List<COSBase> arguments = Collections.singletonList(invalidGraphicsStateName);
        when(mockContext.getResources().getExtGState(invalidGraphicsStateName)).thenReturn(null);

        // Act
        setGraphicsStateParameters.process(new Operator("gs"), arguments);

        // Assert
        verify(mockGraphicsState, never()).copyIntoGraphicsState(any());
    }
}