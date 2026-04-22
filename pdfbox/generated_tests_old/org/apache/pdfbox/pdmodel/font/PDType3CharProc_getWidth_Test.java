package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdfparser.PDFStreamParser;
import org.apache.pdfbox.pdmodel.font.PDType3CharProc;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDType3CharProc_getWidth_Test {

    @Test
    public void testGetWidth_ValidOperator_ReturnsCorrectWidth() throws IOException {
        // Arrange
        PDType3CharProc charProc = Mockito.mock(PDType3CharProc.class);
        PDFStreamParser parser = Mockito.mock(PDFStreamParser.class);
        COSBase operator = Mockito.mock(COSBase.class); // Mocking a COSBase operator
        COSNumber width = new COSNumber(500); // Using a concrete COSNumber

        // Simulate the behavior of the parser to return a valid operator with a width
        Mockito.when(parser.parseNextToken())
                .thenReturn(operator, width, null); // Simulating the operator and width argument

        Mockito.when(charProc.getParser()).thenReturn(parser);

        // Act
        float widthValue = charProc.getWidth();

        // Assert
        assertEquals(500.0f, widthValue, "The width should match the expected value of 500.0f");
    }

    @Test
    public void testGetWidth_InvalidOperator_ThrowsIOException() {
        // Arrange
        PDType3CharProc charProc = Mockito.mock(PDType3CharProc.class);
        PDFStreamParser parser = Mockito.mock(PDFStreamParser.class);
        COSBase invalidOperator = Mockito.mock(COSBase.class); // Mocking an invalid operator

        // Simulate the behavior of the parser to return an invalid operator
        Mockito.when(parser.parseNextToken())
                .thenReturn(invalidOperator, null); // Simulating an invalid operator

        Mockito.when(charProc.getParser()).thenReturn(parser);

        // Act & Assert
        IOException exception = assertThrows(IOException.class, charProc::getWidth);
        assertEquals("Unexpected end of stream", exception.getMessage());
    }

    @Test
    public void testGetWidth_NoWidthArgument_ThrowsIOException() {
        // Arrange
        PDType3CharProc charProc = Mockito.mock(PDType3CharProc.class);
        PDFStreamParser parser = Mockito.mock(PDFStreamParser.class);
        COSBase operator = Mockito.mock(COSBase.class); // Mocking a valid operator

        // Simulate the behavior of the parser to return a valid operator but no width argument
        Mockito.when(parser.parseNextToken())
                .thenReturn(operator, null); // Simulating the first operator but no width

        Mockito.when(charProc.getParser()).thenReturn(parser);

        // Act & Assert
        IOException exception = assertThrows(IOException.class, charProc::getWidth);
        assertEquals("Unexpected end of stream", exception.getMessage());
    }
}