package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.*;
import java.awt.geom.GeneralPath;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.font.FontName;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Standard14Fonts_getGlyphPath_Test
{
    @Test
    void getGlyphPathForNotdefGlyph() throws IOException
    {
        // Setup:
        FontName baseName = FontName.HELVETICA;
        String glyphName = ".notdef";

        // Method calls:
        GeneralPath resultPath = Standard14Fonts.getGlyphPath(baseName, glyphName);

        // Assertions:
        assertTrue(resultPath.getBounds2D().isEmpty());
    }

    @Test
    void getGlyphPathForHelveticaBoldQuestion() throws IOException
    {
        // Setup:
        FontName baseName = FontName.HELVETICA_BOLD;
        String glyphName = "question";

        // Method calls:
        GeneralPath resultPath = Standard14Fonts.getGlyphPath(baseName, glyphName);

        // Assertions:
        assertFalse(resultPath.getBounds2D().isEmpty());
    }

    @Test
    void getGlyphPathForGlyphNotFoundDirectlyButViaUnicode() throws IOException
    {
        // Setup:
        FontName baseName = FontName.HELVETICA;
        String glyphName = "circleplus"; // Assuming this glyph is not directly in Helvetica but has a unicode mapping

        // Method calls:
        GeneralPath resultPath = Standard14Fonts.getGlyphPath(baseName, glyphName);

        // Assertions:
        assertFalse(resultPath.getBounds2D().isEmpty());
    }

    @Test
    void getGlyphPathForGlyphNotFoundDirectlyAndUnicodeNotFoundButSymbolMTCodeFound() throws IOException
    {
        // Setup:
        FontName baseName = FontName.SYMBOL;
        String glyphName = "Omega"; // A common glyph in Symbol font, assuming it goes through SymbolMT path

        // Method calls:
        GeneralPath resultPath = Standard14Fonts.getGlyphPath(baseName, glyphName);

        // Assertions:
        assertFalse(resultPath.getBounds2D().isEmpty());
    }

    @Test
    void getGlyphPathForGlyphNotFoundDirectlyAndUnicodeNotFoundAndSymbolMTCodeNotFound() throws IOException
    {
        // Setup:
        FontName baseName = FontName.SYMBOL;
        String glyphName = "NonExistentSymbolGlyph";

        // Method calls:
        GeneralPath resultPath = Standard14Fonts.getGlyphPath(baseName, glyphName);

        // Assertions:
        assertTrue(resultPath.getBounds2D().isEmpty());
    }

    @Test
    void getGlyphPathForGlyphNotFoundDirectlyAndUnicodeNotFoundAndSymbolMTUniNameNotFound() throws IOException
    {
        // Setup:
        FontName baseName = FontName.SYMBOL;
        String glyphName = "Alpha"; // A known Symbol glyph, but assume its uniName is not found in mappedFont

        // Method calls:
        GeneralPath resultPath = Standard14Fonts.getGlyphPath(baseName, glyphName);

        // Assertions:
        assertTrue(resultPath.getBounds2D().isEmpty());
    }

    @Test
    void getGlyphPathForGlyphNotFoundDirectlyAndUnicodeNotFoundAndNotSymbolMTFont() throws IOException
    {
        // Setup:
        FontName baseName = FontName.HELVETICA;
        String glyphName = "NonExistentGlyph";

        // Method calls:
        GeneralPath resultPath = Standard14Fonts.getGlyphPath(baseName, glyphName);

        // Assertions:
        assertTrue(resultPath.getBounds2D().isEmpty());
    }
}