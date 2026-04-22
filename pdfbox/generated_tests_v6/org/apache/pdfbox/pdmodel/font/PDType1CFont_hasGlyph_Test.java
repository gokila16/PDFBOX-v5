package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;

public class PDType1CFont_hasGlyph_Test {

    @Test
    public void hasGlyphHappyPath() throws IOException {
        COSDictionary dict = new COSDictionary(); // Create a valid COSDictionary
        PDType1CFont instance = new PDType1CFont(dict);
        int code = 0; // Assuming 0 corresponds to a valid glyph
        Assertions.assertTrue(instance.hasGlyph(code));
    }

    @Test
    public void hasGlyphEdgeCase() throws IOException {
        COSDictionary dict = new COSDictionary(); // Create a valid COSDictionary
        PDType1CFont instance = new PDType1CFont(dict);
        int code = -1; // Assuming -1 is an invalid glyph code
        Assertions.assertFalse(instance.hasGlyph(code));
    }

    @Test
    public void hasGlyphIOException() throws IOException {
        COSDictionary dict = new COSDictionary(); // Create a valid COSDictionary
        PDType1CFont instance = new PDType1CFont(dict);
        int code = 9999; // Assuming 9999 triggers an IOException
        Assertions.assertThrows(IOException.class, () -> instance.hasGlyph(code));
    }
}