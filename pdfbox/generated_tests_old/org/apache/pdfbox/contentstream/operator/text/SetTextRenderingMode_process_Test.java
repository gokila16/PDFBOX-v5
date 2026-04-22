package org.apache.pdfbox.contentstream.operator.text;

import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.graphics.state.RenderingMode;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SetTextRenderingMode_process_Test {

    @Test
    void testProcess_ValidRenderingMode() throws IOException {
        // Arrange
        SetTextRenderingMode setTextRenderingMode = new SetTextRenderingMode();
        Operator operator = new Operator("Tf");
        COSNumber validMode = new COSNumber(1) {
            @Override
            public String toString() {
                return "1";
            }
        }; // Create a valid COSNumber
        List<COSBase> arguments = List.of(validMode);

        // Act
        setTextRenderingMode.process(operator, arguments);

        // Assert
        RenderingMode expectedRenderingMode = RenderingMode.fromInt(1);
        assertEquals(expectedRenderingMode, setTextRenderingMode.getContext().getGraphicsState().getTextState().getRenderingMode());
    }

    @Test
    void testProcess_EmptyArguments_ShouldThrowIOException() {
        // Arrange
        SetTextRenderingMode setTextRenderingMode = new SetTextRenderingMode();
        Operator operator = new Operator("Tf");
        List<COSBase> arguments = Collections.emptyList();

        // Act & Assert
        assertThrows(IOException.class, () -> {
            setTextRenderingMode.process(operator, arguments);
        });
    }

    @Test
    void testProcess_InvalidRenderingMode_ShouldNotChangeState() throws IOException {
        // Arrange
        SetTextRenderingMode setTextRenderingMode = new SetTextRenderingMode();
        Operator operator = new Operator("Tf");
        COSNumber invalidMode = new COSNumber(10) {
            @Override
            public String toString() {
                return "10";
            }
        }; // Create an invalid COSNumber
        List<COSBase> arguments = List.of(invalidMode);
        
        // Act
        setTextRenderingMode.process(operator, arguments);

        // Assert
        RenderingMode currentRenderingMode = setTextRenderingMode.getContext().getGraphicsState().getTextState().getRenderingMode();
        assertNotEquals(RenderingMode.fromInt(10), currentRenderingMode);
    }

    @Test
    void testProcess_NonNumberArgument_ShouldNotChangeState() throws IOException {
        // Arrange
        SetTextRenderingMode setTextRenderingMode = new SetTextRenderingMode();
        Operator operator = new Operator("Tf");
        COSBase nonNumberArgument = new COSBase() {
            @Override
            public String toString() {
                return "nonNumber";
            }
        }; // Create a non-COSNumber argument
        List<COSBase> arguments = List.of(nonNumberArgument);

        // Act
        setTextRenderingMode.process(operator, arguments);

        // Assert
        RenderingMode currentRenderingMode = setTextRenderingMode.getContext().getGraphicsState().getTextState().getRenderingMode();
        assertNotNull(currentRenderingMode); // Ensure the state is not null, but we can't assert a specific value
    }
}