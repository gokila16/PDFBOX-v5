package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

class PDType3Font_getWidthFromFont_Test {

    private PDType3Font pdType3Font;
    private TestPDType3CharProc testCharProc;

    @BeforeEach
    void setUp() {
        pdType3Font = new PDType3Font(); // Assuming a default constructor is available
        testCharProc = new TestPDType3CharProc();
    }

    @Test
    void testGetWidthFromFont_ReturnsZero_WhenCharProcIsNull() throws IOException {
        // Arrange
        int code = 100; // Example character code
        pdType3Font.setCharProc(code, null); // Assuming a method to set CharProc for testing

        // Act
        float width = pdType3Font.getWidthFromFont(code);

        // Assert
        assertEquals(0, width, "Expected width to be 0 when CharProc is null");
    }

    @Test
    void testGetWidthFromFont_ReturnsZero_WhenCharProcHasNoLength() throws IOException {
        // Arrange
        int code = 101; // Example character code
        pdType3Font.setCharProc(code, testCharProc); // Set the test CharProc
        testCharProc.setLength(0); // Set length to 0

        // Act
        float width = pdType3Font.getWidthFromFont(code);

        // Assert
        assertEquals(0, width, "Expected width to be 0 when CharProc has no length");
    }

    @Test
    void testGetWidthFromFont_ReturnsCorrectWidth_WhenCharProcIsValid() throws IOException {
        // Arrange
        int code = 102; // Example character code
        float expectedWidth = 12.5f;
        pdType3Font.setCharProc(code, testCharProc); // Set the test CharProc
        testCharProc.setWidth(expectedWidth); // Set the expected width

        // Act
        float width = pdType3Font.getWidthFromFont(code);

        // Assert
        assertEquals(expectedWidth, width, "Expected width to match the width returned by CharProc");
    }

    // Test subclass of PDType3CharProc for testing purposes
    private static class TestPDType3CharProc extends PDType3CharProc {
        private float width;
        private long length;

        public void setWidth(float width) {
            this.width = width;
        }

        public void setLength(long length) {
            this.length = length;
        }

        @Override
        public float getWidth() {
            return width;
        }

        @Override
        public COSObject getCOSObject() {
            return new COSObject() {
                @Override
                public long getLength() {
                    return length;
                }
            };
        }
    }
}