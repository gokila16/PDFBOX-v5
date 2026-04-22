package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.fontbox.ttf.GlyphData;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDTrueTypeFont_getHeight_Test {

    @Test
    public void happyPathGetHeightTest() throws IOException {
        PDTrueTypeFont instance = new PDTrueTypeFont((COSDictionary) null);
        int code = 0; // Assuming 0 is a valid code that maps to a glyph with a known height
        int gid = instance.codeToGID(code);
        GlyphData glyph = instance.ttf.getGlyph().getGlyph(gid);
        float height = glyph.getBoundingBox().getHeight();
        float expectedHeight = 10.0f; // Replace with the actual expected height
        Assertions.assertEquals(expectedHeight, height);
    }

    @Test
    public void edgeCaseGetHeightTest() throws IOException {
        PDTrueTypeFont instance = new PDTrueTypeFont((COSDictionary) null);
        int code = -1; // Assuming -1 is an invalid code
        float height = instance.getHeight(code);
        Assertions.assertEquals(0, height);
    }

    @Test
    public void exceptionGetHeightTest() throws IOException {
        PDTrueTypeFont instance = new PDTrueTypeFont((COSDictionary) null);
        int code = 1; // Assuming 1 is a code that will trigger an IOException
        Assertions.assertThrows(IOException.class, () -> instance.getHeight(code));
    }
}