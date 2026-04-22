package org.apache.pdfbox.contentstream.operator.text;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;
import org.apache.pdfbox.pdmodel.graphics.state.PDTextState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SetWordSpacing_process_Test {

    private SetWordSpacing setWordSpacing;
    private PDGraphicsState graphicsState;
    private PDTextState textState;

    @BeforeEach
    void setUp() {
        // Create a mock PDFStreamEngine to pass to SetWordSpacing
        PDFStreamEngine pdfStreamEngine = Mockito.mock(PDFStreamEngine.class);
        
        // Initialize SetWordSpacing with the mock PDFStreamEngine
        setWordSpacing = new SetWordSpacing(pdfStreamEngine);
        
        graphicsState = Mockito.mock(PDGraphicsState.class);
        textState = Mockito.mock(PDTextState.class);
        Mockito.when(graphicsState.getTextState()).thenReturn(textState);
        Mockito.when(pdfStreamEngine.getGraphicsState()).thenReturn(graphicsState);
    }

    @Test
    void testProcess_WithValidCOSNumber_SetsWordSpacing() {
        // Arrange
        Operator operator = new Operator("Tw"); // Use a valid operator for word spacing
        COSNumber wordSpacingValue = COSNumber.get(5.0f); // Use the static method to create COSNumber
        List<COSBase> arguments = Collections.singletonList(wordSpacingValue);

        // Act
        setWordSpacing.process(operator, arguments);

        // Assert
        Mockito.verify(textState).setWordSpacing(5.0f);
    }

    @Test
    void testProcess_WithEmptyArguments_DoesNotSetWordSpacing() {
        // Arrange
        Operator operator = new Operator("Tw");
        List<COSBase> arguments = Collections.emptyList();

        // Act
        setWordSpacing.process(operator, arguments);

        // Assert
        Mockito.verify(textState, Mockito.never()).setWordSpacing(Mockito.anyFloat());
    }

    @Test
    void testProcess_WithNonCOSNumberArgument_DoesNotSetWordSpacing() {
        // Arrange
        Operator operator = new Operator("Tw");
        COSBase nonNumberArgument = Mockito.mock(COSBase.class); // Mocking a non-COSNumber
        List<COSBase> arguments = Collections.singletonList(nonNumberArgument);

        // Act
        setWordSpacing.process(operator, arguments);

        // Assert
        Mockito.verify(textState, Mockito.never()).setWordSpacing(Mockito.anyFloat());
    }
}