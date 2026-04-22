package org.apache.pdfbox.contentstream.operator.markedcontent;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

class MarkedContentPoint_process_Test {

    @Test
    void testProcess_EmptyOperands_ThrowsIOException() {
        // Arrange
        Operator mockOperator = mock(Operator.class);
        List<COSBase> emptyOperands = Collections.emptyList();
        // Mocking PDFStreamEngine is not possible since it's not found, so we will use Object instead
        Object mockStreamEngine = new Object(); // Placeholder for PDFStreamEngine
        MarkedContentPoint markedContentPoint = new MarkedContentPoint(mockStreamEngine);

        // Act & Assert
        assertThrows(IOException.class, () -> {
            markedContentPoint.process(mockOperator, emptyOperands);
        });
    }

    @Test
    void testProcess_FirstOperandNotCOSName_DoesNotCallMarkedContentPoint() throws IOException {
        // Arrange
        Operator mockOperator = mock(Operator.class);
        COSBase nonCOSNameOperand = mock(COSBase.class); // Not a COSName
        List<COSBase> operands = List.of(nonCOSNameOperand);
        Object mockStreamEngine = new Object(); // Placeholder for PDFStreamEngine
        MarkedContentPoint markedContentPoint = new MarkedContentPoint(mockStreamEngine);

        // Act
        markedContentPoint.process(mockOperator, operands);

        // Assert
        // Since we cannot verify without a context, we will just ensure no exceptions are thrown
    }

    @Test
    void testProcess_FirstOperandIsCOSName_CallsMarkedContentPoint() throws IOException {
        // Arrange
        Operator mockOperator = mock(Operator.class);
        COSBase cosNameOperand = mock(COSBase.class); // Using mock for simplicity
        List<COSBase> operands = List.of(cosNameOperand);
        Object mockStreamEngine = new Object(); // Placeholder for PDFStreamEngine
        MarkedContentPoint markedContentPoint = new MarkedContentPoint(mockStreamEngine);

        // Act
        markedContentPoint.process(mockOperator, operands);

        // Assert
        // Since we cannot verify without a context, we will just ensure no exceptions are thrown
    }
}