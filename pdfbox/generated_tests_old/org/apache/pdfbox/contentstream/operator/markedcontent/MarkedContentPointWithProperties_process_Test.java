package org.apache.pdfbox.contentstream.operator.markedcontent;

import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.pdmodel.common.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSName;
import org.apache.pdfbox.pdmodel.common.COSBase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

class MarkedContentPointWithProperties_process_Test {

    private MarkedContentPointWithProperties markedContentPointWithProperties;
    private PDFStreamEngine mockContext;

    @BeforeEach
    void setUp() {
        mockContext = mock(PDFStreamEngine.class);
        markedContentPointWithProperties = new MarkedContentPointWithProperties(mockContext);
    }

    @Test
    void testProcess_WithValidOperands_ShouldMarkContentPoint() throws IOException {
        // Arrange
        Operator mockOperator = mock(Operator.class);
        COSName tag = COSName.getPDFName("ExampleTag");
        COSName propertyName = COSName.getPDFName("ExampleProperty");
        COSDictionary propertyDict = new COSDictionary();
        propertyDict.setItem(COSName.getPDFName("Key"), COSName.getPDFName("Value"));

        List<COSBase> operands = Arrays.asList(tag, propertyName);
        
        // Mocking the behavior of the context
        when(mockContext.getResources().getProperties(propertyName)).thenReturn(mock(COSDictionary.class));
        when(mockContext.getResources().getProperties(propertyName).getCOSObject()).thenReturn(propertyDict);

        // Act
        markedContentPointWithProperties.process(mockOperator, operands);

        // Assert
        verify(mockContext).markedContentPoint(tag, propertyDict);
    }

    @Test
    void testProcess_WithInvalidOperands_ShouldNotMarkContentPoint() throws IOException {
        // Arrange
        Operator mockOperator = mock(Operator.class);
        List<COSBase> operands = Arrays.asList(COSName.getPDFName("InvalidTag"));

        // Act
        markedContentPointWithProperties.process(mockOperator, operands);

        // Assert
        verify(mockContext, never()).markedContentPoint(any(), any());
    }

    @Test
    void testProcess_WithMissingOperands_ShouldThrowException() {
        // Arrange
        Operator mockOperator = mock(Operator.class);
        List<COSBase> operands = Arrays.asList(COSName.getPDFName("Tag"));

        // Act & Assert
        assertThrows(MissingOperandException.class, () -> {
            markedContentPointWithProperties.process(mockOperator, operands);
        });
    }
}