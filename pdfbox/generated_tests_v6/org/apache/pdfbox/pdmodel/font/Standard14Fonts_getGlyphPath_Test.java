package org.apache.pdfbox.pdmodel.font;

import java.awt.geom.GeneralPath;
import java.io.IOException;
import org.apache.fontbox.FontBoxFont;
import org.apache.pdfbox.pdmodel.font.encoding.GlyphList;
import org.apache.pdfbox.pdmodel.font.encoding.SymbolEncoding;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Standard14Fonts_getGlyphPath_Test {

    @Test
    void testGetGlyphPathHappyPath() throws IOException {
        FontName baseName = FontName.SYMBOL;
        String glyphName = "circleplus";
        GeneralPath path = Standard14Fonts.getGlyphPath(baseName, glyphName);
        Assertions.assertNotNull(path);
        Assertions.assertTrue(path.getBounds2D().getWidth() > 0);
    }

    @Test
    void testGetGlyphPathWithUnknownGlyph() throws IOException {
        FontName baseName = FontName.HELVETICA;
        String glyphName = "unknownGlyph";
        GeneralPath path = Standard14Fonts.getGlyphPath(baseName, glyphName);
        Assertions.assertNotNull(path);
        Assertions.assertEquals(0, path.getBounds2D().getWidth());
    }

    @Test
    void testGetGlyphPathThrowsIOException() throws Exception {
        FontName baseName = FontName.values()[0];
        String glyphName = "test"; // Assuming this will trigger an IOException
        Assertions.assertThrows(IOException.class, () -> Standard14Fonts.getGlyphPath(baseName, glyphName));
    }
}