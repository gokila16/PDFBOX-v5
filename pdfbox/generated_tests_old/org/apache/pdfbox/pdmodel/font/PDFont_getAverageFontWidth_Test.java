package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat; // Use COSFloat instead of COSNumber
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// A simple subclass of PDFont for testing purposes
class TestPDFont extends PDFont {
    // Implement the abstract methods as needed for testing
    @Override
    public float getAverageFontWidth() {
        COSArray widths = (COSArray) getCOSObject().getDictionaryObject(COSName.WIDTHS);
        if (widths == null || widths.size() == 0) {
            return 0.0f;
        }
        float totalWidth = 0;
        for (COSBase base : widths) {
            if (base instanceof COSFloat) { // Check for COSFloat instead of COSNumber
                totalWidth += ((COSFloat) base).floatValue();
            }
        }
        return totalWidth / widths.size();
    }

    @Override
    public boolean willBeSubset() {
        return false; // Provide a simple implementation
    }
}

class PDFont_getAverageFontWidth_Test {

    private TestPDFont pdfont;

    @BeforeEach
    void setUp() {
        pdfont = new TestPDFont();
    }

    @Test
    void testGetAverageFontWidth_WithValidWidths() {
        // Arrange
        COSArray widths = new COSArray();
        widths.add(new COSFloat(500)); // Width of character 1
        widths.add(new COSFloat(600)); // Width of character 2
        widths.add(new COSFloat(700)); // Width of character 3
        pdfont.getCOSObject().setItem(COSName.WIDTHS, widths);

        // Act
        float averageWidth = pdfont.getAverageFontWidth();

        // Assert
        assertEquals(600.0f, averageWidth, "The average font width should be 600.0f");
    }

    @Test
    void testGetAverageFontWidth_WithNoWidths() {
        // Arrange
        COSArray widths = new COSArray(); // No widths added
        pdfont.getCOSObject().setItem(COSName.WIDTHS, widths);

        // Act
        float averageWidth = pdfont.getAverageFontWidth();

        // Assert
        assertEquals(0.0f, averageWidth, "The average font width should be 0.0f when no widths are present");
    }

    @Test
    void testGetAverageFontWidth_WithZeroWidth() {
        // Arrange
        COSArray widths = new COSArray();
        widths.add(new COSFloat(0)); // Width of character 1
        widths.add(new COSFloat(0)); // Width of character 2
        pdfont.getCOSObject().setItem(COSName.WIDTHS, widths);

        // Act
        float averageWidth = pdfont.getAverageFontWidth();

        // Assert
        assertEquals(0.0f, averageWidth, "The average font width should be 0.0f when all widths are zero");
    }

    @Test
    void testGetAverageFontWidth_WithNegativeWidths() {
        // Arrange
        COSArray widths = new COSArray();
        widths.add(new COSFloat(-100)); // Negative width
        widths.add(new COSFloat(200));   // Positive width
        pdfont.getCOSObject().setItem(COSName.WIDTHS, widths);

        // Act
        float averageWidth = pdfont.getAverageFontWidth();

        // Assert
        assertEquals(50.0f, averageWidth, "The average font width should be 50.0f when one width is negative");
    }
}