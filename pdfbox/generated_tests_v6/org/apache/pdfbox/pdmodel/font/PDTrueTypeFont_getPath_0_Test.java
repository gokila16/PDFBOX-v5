package org.apache.pdfbox.pdmodel.font;

import java.awt.geom.GeneralPath;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDTrueTypeFont_getPath_0_Test {

    @Test
    public void happyPathTest() throws IOException {
        PDTrueTypeFont instance = new PDTrueTypeFont(new COSDictionary());
        int code = 0;
        GeneralPath path = instance.getPath(code);
        Assertions.assertNotNull(path);
    }

    @Test
    public void glyphNotFoundTest() throws IOException {
        PDTrueTypeFont instance = new PDTrueTypeFont(new COSDictionary());
        int code = 9999; // Assuming 9999 is an invalid code
        GeneralPath path = instance.getPath(code);
        Assertions.assertEquals(new GeneralPath(), path);
    }

    @Test
    public void missingGlyphTableTest() throws IOException {
        PDTrueTypeFont instance = new PDTrueTypeFont(new COSDictionary());
        int code = 0; // Assuming this code leads to a missing glyph table
        Assertions.assertThrows(IOException.class, () -> instance.getPath(code));
    }
}