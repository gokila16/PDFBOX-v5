package org.apache.pdfbox.contentstream.operator.graphics;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;

class ShadingFill_process_Test {

    @Test
    void testProcess_WithValidCOSName_ShouldCallShadingFill() throws IOException {
        // Arrange
        Operator operator = new Operator("shadingFill"); // Assuming this is accessible
        COSName validCOSName = COSName.getPDFName("shadingName");
        List<COSBase> operands = Collections.singletonList(validCOSName);
        
        // Mocking GraphicsContext
        GraphicsContext mockGraphicsContext = Mockito.mock(GraphicsContext.class);
        ShadingFill shadingFill = new ShadingFill(mockGraphicsContext);

        // Act
        shadingFill.process(operator, operands);

        // Assert
        verify(mockGraphicsContext).shadingFill(validCOSName);
    }

    @Test
    void testProcess_WithEmptyOperands_ShouldThrowIOException() {
        // Arrange
        Operator operator = new Operator("shadingFill"); // Assuming this is accessible
        List<COSBase> emptyOperands = Collections.emptyList();
        ShadingFill shadingFill = new ShadingFill(Mockito.mock(GraphicsContext.class));

        // Act & Assert
        assertThrows(IOException.class, () -> {
            shadingFill.process(operator, emptyOperands);
        });
    }

    @Test
    void testProcess_WithInvalidCOSBase_ShouldThrowIOException() {
        // Arrange
        Operator operator = new Operator("shadingFill"); // Assuming this is accessible
        COSBase invalidCOSBase = new COSBase() {}; // Anonymous class to create a COSBase instance
        List<COSBase> operands = Collections.singletonList(invalidCOSBase);
        ShadingFill shadingFill = new ShadingFill(Mockito.mock(GraphicsContext.class));

        // Act & Assert
        assertThrows(IOException.class, () -> {
            shadingFill.process(operator, operands);
        });
    }
}