package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.awt.geom.GeneralPath;
import java.io.IOException;

class Standard14Fonts_getGlyphPath_Test {

    @Test
    void testGetGlyphPath_ValidGlyphName_ReturnsCorrectPath() throws IOException {
        // Arrange
        Standard14Fonts.FontName fontName = Standard14Fonts.FontName.HELVETICA; // Use FontName enum
        String glyphName = "A"; // Example glyph name

        // Act
        GeneralPath resultPath = Standard14Fonts.getGlyphPath(fontName, glyphName);

        // Assert
        Assertions.assertNotNull(resultPath, "The result path should not be null.");
        Assertions.assertTrue(resultPath.getBounds2D().getWidth() > 0, "The path should have a non-zero width.");
        Assertions.assertTrue(resultPath.getBounds2D().getHeight() > 0, "The path should have a non-zero height.");
    }

    @Test
    void testGetGlyphPath_NotDefGlyph_ReturnsEmptyPath() throws IOException {
        // Arrange
        Standard14Fonts.FontName fontName = Standard14Fonts.FontName.HELVETICA; // Use FontName enum
        String glyphName = ".notdef"; // Special case for not defined glyph

        // Act
        GeneralPath resultPath = Standard14Fonts.getGlyphPath(fontName, glyphName);

        // Assert
        Assertions.assertNotNull(resultPath, "The result path should not be null.");
        Assertions.assertEquals(0, resultPath.getBounds2D().getWidth(), "The path should have zero width for .notdef glyph.");
        Assertions.assertEquals(0, resultPath.getBounds2D().getHeight(), "The path should have zero height for .notdef glyph.");
    }

    @Test
    void testGetGlyphPath_UnknownGlyph_ReturnsEmptyPath() throws IOException {
        // Arrange
        Standard14Fonts.FontName fontName = Standard14Fonts.FontName.HELVETICA; // Use FontName enum
        String glyphName = "UnknownGlyph"; // Example unknown glyph name

        // Act
        GeneralPath resultPath = Standard14Fonts.getGlyphPath(fontName, glyphName);

        // Assert
        Assertions.assertNotNull(resultPath, "The result path should not be null.");
        Assertions.assertEquals(0, resultPath.getBounds2D().getWidth(), "The path should have zero width for unknown glyph.");
        Assertions.assertEquals(0, resultPath.getBounds2D().getHeight(), "The path should have zero height for unknown glyph.");
    }
}