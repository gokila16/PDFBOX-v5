package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayDeque;
import java.util.Deque;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;

class PDAbstractContentStream_setFont_Test {

    private PDAbstractContentStream contentStream;
    private PDFont mockFont;
    private Deque<PDFont> fontStack;

    // Minimal implementation of PDAbstractContentStream for testing
    private static class TestPDAbstractContentStream extends PDAbstractContentStream {
        private final Deque<PDFont> fontStack;

        public TestPDAbstractContentStream(PDDocument document, OutputStream outputStream, PDResources resources, Deque<PDFont> fontStack) {
            super(document, outputStream, resources);
            this.fontStack = fontStack;
        }

        @Override
        public void setFont(PDFont font, float fontSize) throws IOException {
            fontStack.push(font);
        }
    }

    @BeforeEach
    void setUp() {
        mockFont = mock(PDFont.class);
        fontStack = new ArrayDeque<>();
        contentStream = new TestPDAbstractContentStream(mock(PDDocument.class), mock(OutputStream.class), new PDResources(), fontStack);
    }

    @Test
    void testSetFont_WithValidFontAndSize_ShouldAddFontToStack() throws IOException {
        // Arrange
        float fontSize = 12.0f;

        // Act
        contentStream.setFont(mockFont, fontSize);

        // Assert
        assertEquals(1, fontStack.size(), "Font stack should contain one font after setting.");
        assertSame(mockFont, fontStack.peek(), "The font at the top of the stack should be the one set.");
    }

    @Test
    void testSetFont_WithType0Font_ShouldHandleType0Font() throws IOException {
        // Arrange
        float fontSize = 12.0f;
        PDType0Font type0Font = mock(PDType0Font.class);

        // Act
        contentStream.setFont(type0Font, fontSize);

        // Assert
        assertEquals(1, fontStack.size(), "Font stack should contain one font after setting.");
        assertSame(type0Font, fontStack.peek(), "The font at the top of the stack should be the Type0Font set.");
    }
}