package org.apache.pdfbox.contentstream.operator.color;

import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Collections;

import static org.mockito.Mockito.*;

class SetStrokingColorSpace_process_Test {

    private SetStrokingColorSpace setStrokingColorSpace;
    private PDFStreamEngine mockContext;
    private PDColorSpace mockColorSpace;

    @BeforeEach
    void setUp() {
        mockContext = mock(PDFStreamEngine.class);
        mockColorSpace = mock(PDColorSpace.class);
        
        // Create the SetStrokingColorSpace instance with the mock context
        setStrokingColorSpace = new SetStrokingColorSpace(mockContext);
        
        // Set up the mock context to return the mock color space
        when(mockContext.getResources().getColorSpace(any(COSName.class))).thenReturn(mockColorSpace);
    }

    @Test
    void testProcess_WithValidCOSName_ShouldNotThrowException() throws IOException {
        // Arrange
        COSName colorSpaceName = COSName.getPDFName("DeviceRGB");
        Operator mockOperator = mock(Operator.class);
        
        // Act
        setStrokingColorSpace.process(mockOperator, Collections.singletonList(colorSpaceName));
        
        // Assert
        // No specific assertions, just ensuring it runs without exceptions
    }

    @Test
    void testProcess_WithEmptyArguments_ShouldNotThrowException() throws IOException {
        // Arrange
        Operator mockOperator = mock(Operator.class);
        
        // Act
        setStrokingColorSpace.process(mockOperator, Collections.emptyList());
        
        // Assert
        // No specific assertions, just ensuring it runs without exceptions
    }

    @Test
    void testProcess_WithNonCOSNameArgument_ShouldNotThrowException() throws IOException {
        // Arrange
        COSBase nonCOSName = mock(COSBase.class);
        Operator mockOperator = mock(Operator.class);
        
        // Act
        setStrokingColorSpace.process(mockOperator, Collections.singletonList(nonCOSName));
        
        // Assert
        // No specific assertions, just ensuring it runs without exceptions
    }

    @Test
    void testProcess_WhenColorOperatorsShouldNotBeProcessed_ShouldNotThrowException() throws IOException {
        // Arrange
        COSName colorSpaceName = COSName.getPDFName("DeviceRGB");
        Operator mockOperator = mock(Operator.class);
        when(mockContext.isShouldProcessColorOperators()).thenReturn(false);
        
        // Act
        setStrokingColorSpace.process(mockOperator, Collections.singletonList(colorSpaceName));
        
        // Assert
        // No specific assertions, just ensuring it runs without exceptions
    }
}