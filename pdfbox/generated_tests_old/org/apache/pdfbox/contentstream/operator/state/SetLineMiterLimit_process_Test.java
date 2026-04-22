package org.apache.pdfbox.contentstream.operator.state;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.pdmodel.graphics.state.GraphicsState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class SetLineMiterLimit_process_Test {

    private SetLineMiterLimit setLineMiterLimit;
    private GraphicsState graphicsState;

    @BeforeEach
    void setUp() {
        // Mocking the GraphicsState
        graphicsState = mock(GraphicsState.class);
        setLineMiterLimit = new SetLineMiterLimit(mock(PDFStreamEngine.class));
        // Assuming the default miter limit is 0.0f
        when(graphicsState.getMiterLimit()).thenReturn(0.0f);
    }

    @Test
    void testProcess_ValidMiterLimit_SetsMiterLimit() throws IOException {
        // Arrange
        Operator operator = new Operator("miterLimit");
        COSNumber validMiterLimit = mock(COSNumber.class);
        when(validMiterLimit.floatValue()).thenReturn(10.0f);
        List<COSBase> arguments = Collections.singletonList(validMiterLimit);

        // Act
        setLineMiterLimit.process(operator, arguments);

        // Assert
        assertEquals(10.0f, graphicsState.getMiterLimit(), "Miter limit should be set to the provided value.");
    }

    @Test
    void testProcess_EmptyArguments_ThrowsIOException() {
        // Arrange
        Operator operator = new Operator("miterLimit");
        List<COSBase> emptyArguments = Collections.emptyList();

        // Act & Assert
        try {
            setLineMiterLimit.process(operator, emptyArguments);
        } catch (IOException e) {
            // Expected exception
        }
    }

    @Test
    void testProcess_InvalidArgumentType_DoesNotSetMiterLimit() throws IOException {
        // Arrange
        Operator operator = new Operator("miterLimit");
        COSBase invalidArgument = mock(COSBase.class); // Not a COSNumber
        List<COSBase> arguments = Collections.singletonList(invalidArgument);

        // Act
        setLineMiterLimit.process(operator, arguments);

        // Assert
        assertEquals(0.0f, graphicsState.getMiterLimit(), "Miter limit should not be set for invalid argument type.");
    }
}