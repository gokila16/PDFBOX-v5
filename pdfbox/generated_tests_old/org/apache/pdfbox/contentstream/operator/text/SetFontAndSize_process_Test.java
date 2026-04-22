package org.apache.pdfbox.contentstream.operator.text;

import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.graphics.state.GraphicsState;
import org.apache.pdfbox.pdmodel.graphics.state.TextState;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.COSArray;
import org.apache.pdfbox.pdmodel.common.COSBase;
import org.apache.pdfbox.pdmodel.common.COSName;
import org.apache.pdfbox.pdmodel.common.COSNumber;
import org.apache.pdfbox.pdmodel.graphics.PDFStreamEngine;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.verify;

class SetFontAndSize_process_Test {

    private SetFontAndSize operator;
    private PDFStreamEngine mockStreamEngine;
    private GraphicsState mockGraphicsState;
    private TextState mockTextState;

    @BeforeEach
    void setUp() {
        operator = new SetFontAndSize();
        mockStreamEngine = Mockito.mock(PDFStreamEngine.class);
        mockGraphicsState = Mockito.mock(GraphicsState.class);
        mockTextState = Mockito.mock(TextState.class);
        
        // Set up the mock behavior
        Mockito.when(mockStreamEngine.getGraphicsState()).thenReturn(mockGraphicsState);
        Mockito.when(mockGraphicsState.getTextState()).thenReturn(mockTextState);
        operator.setContext(mockStreamEngine);
    }

    @Test
    void testProcess_ValidFontAndSize_SetsFontAndSize() throws IOException {
        // Arrange
        COSName fontName = COSName.getPDFName("Helvetica");
        COSNumber fontSize = new COSNumber(12);
        operator.process(new Operator("Tf"), Arrays.asList(fontName, fontSize));

        // Act
        verify(mockTextState).setFontSize(12);
        verify(mockTextState).setFont(any(PDFont.class));
    }

    @Test
    void testProcess_InsufficientArguments_ThrowsException() {
        // Arrange
        assertThrows(MissingOperandException.class, () -> {
            operator.process(new Operator("Tf"), Collections.singletonList(COSName.getPDFName("Helvetica")));
        });
    }

    @Test
    void testProcess_NonCOSNameFont_DoesNotSetFont() throws IOException {
        // Arrange
        COSBase nonCOSNameFont = new COSNumber(123);
        COSBase validFontSize = new COSNumber(10);
        operator.process(new Operator("Tf"), Arrays.asList(nonCOSNameFont, validFontSize));

        // Act
        verify(mockTextState).setFontSize(10);
        verify(mockTextState, Mockito.never()).setFont(any());
    }

    @Test
    void testProcess_NonCOSNumberSize_DoesNotSetFontSize() throws IOException {
        // Arrange
        COSBase validFontName = COSName.getPDFName("Helvetica");
        COSBase nonCOSNumberSize = new COSName("InvalidSize");
        operator.process(new Operator("Tf"), Arrays.asList(validFontName, nonCOSNumberSize));

        // Act
        verify(mockTextState, Mockito.never()).setFontSize(any(Float.class));
        verify(mockTextState).setFont(any());
    }
}