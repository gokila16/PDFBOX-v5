package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;

class PDColor_toRGB_Test {

    @Test
    void testToRGB_ValidColorComponents_ReturnsCorrectRGB() throws IOException {
        // Arrange
        COSArray cosArray = new COSArray();
        cosArray.add(new org.apache.pdfbox.cos.COSNumber(0.5f));
        cosArray.add(new org.apache.pdfbox.cos.COSNumber(0.25f));
        cosArray.add(new org.apache.pdfbox.cos.COSNumber(0.75f));
        PDColor color = new PDColor(cosArray, PDColorSpace.createRGB());

        // Act
        int rgbValue = color.toRGB();

        // Assert
        assertEquals(0x7F3FBF, rgbValue, "The RGB value should be correctly calculated from the color components.");
    }

    @Test
    void testToRGB_ZeroComponents_ReturnsBlack() throws IOException {
        // Arrange
        COSArray cosArray = new COSArray();
        cosArray.add(new org.apache.pdfbox.cos.COSNumber(0.0f));
        cosArray.add(new org.apache.pdfbox.cos.COSNumber(0.0f));
        cosArray.add(new org.apache.pdfbox.cos.COSNumber(0.0f));
        PDColor color = new PDColor(cosArray, PDColorSpace.createRGB());

        // Act
        int rgbValue = color.toRGB();

        // Assert
        assertEquals(0x000000, rgbValue, "The RGB value for zero components should be black.");
    }

    @Test
    void testToRGB_OneComponents_ReturnsWhite() throws IOException {
        // Arrange
        COSArray cosArray = new COSArray();
        cosArray.add(new org.apache.pdfbox.cos.COSNumber(1.0f));
        cosArray.add(new org.apache.pdfbox.cos.COSNumber(1.0f));
        cosArray.add(new org.apache.pdfbox.cos.COSNumber(1.0f));
        PDColor color = new PDColor(cosArray, PDColorSpace.createRGB());

        // Act
        int rgbValue = color.toRGB();

        // Assert
        assertEquals(0xFFFFFF, rgbValue, "The RGB value for full components should be white.");
    }

    @Test
    void testToRGB_InvalidColorComponents_ThrowsIOException() {
        // Arrange
        COSArray cosArray = new COSArray();
        cosArray.add(new org.apache.pdfbox.cos.COSNumber(1.5f));
        cosArray.add(new org.apache.pdfbox.cos.COSNumber(-0.5f));
        cosArray.add(new org.apache.pdfbox.cos.COSNumber(0.5f));
        PDColor color = new PDColor(cosArray, PDColorSpace.createRGB());

        // Act & Assert
        assertThrows(IOException.class, color::toRGB, "Expected to throw IOException for invalid color components.");
    }

    @Test
    void testToRGB_PatternColor_ThrowsUnsupportedOperationException() {
        // Arrange
        COSArray cosArray = new COSArray();
        cosArray.add(new org.apache.pdfbox.cos.COSNumber(0.5f));
        cosArray.add(new org.apache.pdfbox.cos.COSNumber(0.5f));
        cosArray.add(new org.apache.pdfbox.cos.COSNumber(0.5f));
        PDColor color = new PDColor(cosArray, PDColorSpace.createPattern());

        // Act & Assert
        assertThrows(UnsupportedOperationException.class, color::toRGB, "Expected to throw UnsupportedOperationException for pattern color.");
    }
}