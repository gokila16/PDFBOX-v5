package org.apache.pdfbox.pdmodel.font;

import java.awt.geom.GeneralPath;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.fontbox.ttf.TrueTypeFont;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDTrueTypeFont_getPath_1_Test {

    @Test
    public void happyPathTest() throws IOException {
        PDTrueTypeFont instance = new PDTrueTypeFont((COSDictionary) null);
        String name = "validGlyphName";
        TrueTypeFont ttf = instance.ttf; // Accessing the ttf through the public API
        int gid = ttf.nameToGID(name);
        GeneralPath path = instance.getPath(name);
        Assertions.assertNotNull(path);
    }

    @Test
    public void edgeCaseTest() throws IOException {
        PDTrueTypeFont instance = new PDTrueTypeFont((COSDictionary) null);
        String name = "invalidGlyphName";
        GeneralPath path = instance.getPath(name);
        Assertions.assertEquals(new GeneralPath(), path);
    }

    @Test
    public void exceptionTest() throws IOException {
        PDTrueTypeFont instance = new PDTrueTypeFont((COSDictionary) null);
        String name = "nonNumericString";
        GeneralPath path = instance.getPath(name);
        Assertions.assertEquals(new GeneralPath(), path);
    }
}