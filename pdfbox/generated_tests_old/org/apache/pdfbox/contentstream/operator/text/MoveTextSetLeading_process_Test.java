package org.apache.pdfbox.contentstream.operator.text;

import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.PDDocument; // Assuming this is needed for context
import org.apache.pdfbox.contentstream.PDFStreamEngine; // Assuming this is needed for context
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;

class MoveTextSetLeading_process_Test {

    private MoveTextSetLeading moveTextSetLeading;
    private PDFStreamEngine mockContext;

    @BeforeEach
    void setUp() {
        // Assuming MoveTextSetLeading has a constructor that takes PDFStreamEngine
        mockContext = Mockito.mock(PDFStreamEngine.class);
        moveTextSetLeading = new MoveTextSetLeading(mockContext);
    }

    @Test
    void testProcess_WithValidArguments_ShouldProcessOperators() throws IOException {
        // Arrange
        Operator mockOperator = new Operator(OperatorName.MOVE_TEXT);
        COSNumber leadingValue = new COSFloat(10.0f);
        List<COSBase> arguments = Arrays.asList(mockOperator, leadingValue);

        // Act
        moveTextSetLeading.process(mockOperator, arguments);

        // Assert
        verify(mockContext).processOperator(OperatorName.SET_TEXT_LEADING, Arrays.asList(new COSFloat(10.0f)));
        verify(mockContext).processOperator(OperatorName.MOVE_TEXT, arguments);
    }

    @Test
    void testProcess_WithInsufficientArguments_ShouldThrowMissingOperandException() {
        // Arrange
        Operator mockOperator = new Operator(OperatorName.MOVE_TEXT);
        List<COSBase> arguments = Arrays.asList(mockOperator); // Only one argument

        // Act & Assert
        assertThrows(IOException.class, () -> {
            moveTextSetLeading.process(mockOperator, arguments);
        });
    }

    @Test
    void testProcess_WithNonNumberLeadingValue_ShouldNotProcessOperators() throws IOException {
        // Arrange
        Operator mockOperator = new Operator(OperatorName.MOVE_TEXT);
        COSBase nonNumberValue = Mockito.mock(COSBase.class); // Not a COSNumber
        List<COSBase> arguments = Arrays.asList(mockOperator, nonNumberValue);

        // Act
        moveTextSetLeading.process(mockOperator, arguments);

        // Assert
        verify(mockContext, Mockito.never()).processOperator(Mockito.any(), Mockito.any());
    }
}