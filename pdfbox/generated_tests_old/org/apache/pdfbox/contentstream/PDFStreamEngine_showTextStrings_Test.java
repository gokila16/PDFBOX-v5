package org.apache.pdfbox.contentstream;

import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.graphics.state.PDTextState;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.ICOSVisitor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.mockito.Mockito.*;

class PDFStreamEngine_showTextStrings_Test {

    private PDFStreamEngine pdfStreamEngine;
    private PDTextState mockTextState;
    private PDFont mockFont;

    // Concrete subclass of PDFStreamEngine for testing
    private class TestPDFStreamEngine extends PDFStreamEngine {
        @Override
        protected void showText(String string) throws IOException {
            // Mock implementation for testing
        }
    }

    @BeforeEach
    void setUp() {
        pdfStreamEngine = new TestPDFStreamEngine();
        mockTextState = mock(PDTextState.class);
        mockFont = mock(PDFont.class);
        
        // Set up the mock text state
        when(mockTextState.getFontSize()).thenReturn(12f);
        when(mockTextState.getHorizontalScaling()).thenReturn(100f);
        when(mockTextState.getFont()).thenReturn(mockFont);
        when(pdfStreamEngine.getGraphicsState().getTextState()).thenReturn(mockTextState);
    }

    @Test
    void testShowTextStrings_withCOSArrayContainingCOSNumberAndCOSString() throws IOException {
        // Arrange
        COSArray cosArray = new COSArray();
        cosArray.add(new COSNumber(100) {
            @Override
            public void accept(ICOSVisitor visitor) {
                // No-op for testing
            }

            @Override
            public long longValue() {
                return 100; // Provide a valid implementation for longValue
            }
        }); // Represents a text adjustment
        cosArray.add(new COSString("Hello")); // Represents the text to show

        when(mockFont.isVertical()).thenReturn(false); // Horizontal text

        // Act
        pdfStreamEngine.showTextStrings(cosArray);

        // Assert
        // Verify that the text adjustment was applied correctly
        verify(pdfStreamEngine, times(1)).applyTextAdjustment(-100 / 1000 * 12 * 1.0f, 0); // tx calculation
        verify(pdfStreamEngine, times(1)).showText("Hello".getBytes()); // Verify showText was called
    }

    @Test
    void testShowTextStrings_withNestedCOSArray_logsError() throws IOException {
        // Arrange
        COSArray nestedArray = new COSArray();
        COSArray cosArray = new COSArray();
        cosArray.add(nestedArray); // Adding a nested array

        // Act
        pdfStreamEngine.showTextStrings(cosArray);

        // Assert
        // Ensure no exceptions are thrown
    }

    @Test
    void testShowTextStrings_withUnknownType_logsError() throws IOException {
        // Arrange
        COSArray cosArray = new COSArray();
        cosArray.add(new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) {
                // No-op for testing
            }
        }); // Adding an unknown type

        // Act
        pdfStreamEngine.showTextStrings(cosArray);

        // Assert
        // Ensure no exceptions are thrown
    }
}