package org.apache.pdfbox.contentstream.operator.markedcontent;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

class BeginMarkedContentSequence_process_Test {

    private BeginMarkedContentSequence beginMarkedContentSequence;
    private Operator mockOperator;
    private List<COSBase> arguments;

    @BeforeEach
    void setUp() {
        PDFStreamEngine mockStreamEngine = mock(PDFStreamEngine.class);
        beginMarkedContentSequence = new BeginMarkedContentSequence(mockStreamEngine) {
            @Override
            protected OperatorProcessor.Context getContext() {
                return mock(OperatorProcessor.Context.class);
            }
        };
        mockOperator = mock(Operator.class);
    }

    @Test
    void testProcess_withValidCOSNameArgument_shouldBeginMarkedContentSequence() throws IOException {
        // Arrange
        COSName expectedTag = COSName.getPDFName("ExampleTag");
        arguments = Arrays.asList(expectedTag);

        // Act
        beginMarkedContentSequence.process(mockOperator, arguments);

        // Assert
        OperatorProcessor.Context mockContext = beginMarkedContentSequence.getContext();
        verify(mockContext).beginMarkedContentSequence(expectedTag, null);
    }

    @Test
    void testProcess_withNoCOSNameArgument_shouldBeginMarkedContentSequenceWithNullTag() throws IOException {
        // Arrange
        arguments = Arrays.asList(); // No COSName provided

        // Act
        beginMarkedContentSequence.process(mockOperator, arguments);

        // Assert
        OperatorProcessor.Context mockContext = beginMarkedContentSequence.getContext();
        verify(mockContext).beginMarkedContentSequence(null, null);
    }
}