package org.apache.pdfbox.contentstream.operator.text;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;
import org.apache.pdfbox.pdmodel.graphics.state.PDTextState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SetCharSpacing_process_Test {

    private SetCharSpacing setCharSpacingOperator;
    private MockGraphicsContext mockGraphicsContext;

    @BeforeEach
    void setUp() {
        // Create a mock graphics context
        mockGraphicsContext = new MockGraphicsContext();
        // Initialize the SetCharSpacing operator with the mock context
        setCharSpacingOperator = new SetCharSpacing(mockGraphicsContext);
    }

    @Test
    void testProcess_ValidCharacterSpacing() throws IOException {
        // Arrange
        Operator operator = new Operator("Tc");
        COSNumber characterSpacing = new COSNumber(5.0f);
        List<COSBase> arguments = Collections.singletonList(characterSpacing);

        // Act
        setCharSpacingOperator.process(operator, arguments);

        // Assert
        assertEquals(5.0f, mockGraphicsContext.getTextState().getCharacterSpacing(), 0.001f, 
                     "Character spacing should be set to the value of the COSNumber.");
    }

    @Test
    void testProcess_EmptyArguments_ShouldThrowException() {
        // Arrange
        Operator operator = new Operator("Tc");
        List<COSBase> arguments = Collections.emptyList();

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            setCharSpacingOperator.process(operator, arguments);
        }, "Expected IllegalArgumentException to be thrown for empty arguments.");
    }

    @Test
    void testProcess_InvalidArgumentType_ShouldNotChangeCharacterSpacing() throws IOException {
        // Arrange
        Operator operator = new Operator("Tc");
        List<COSBase> arguments = Collections.singletonList(new COSBase() {}); // Invalid type

        // Act
        setCharSpacingOperator.process(operator, arguments);

        // Assert
        assertEquals(0.0f, mockGraphicsContext.getTextState().getCharacterSpacing(), 0.001f, 
                     "Character spacing should remain unchanged for invalid argument type.");
    }

    // Mock class to simulate the graphics context
    private static class MockGraphicsContext {
        private final PDGraphicsState graphicsState;

        MockGraphicsContext() {
            graphicsState = new PDGraphicsState();
            graphicsState.setTextState(new PDTextState());
        }

        PDTextState getTextState() {
            return graphicsState.getTextState();
        }
    }
}