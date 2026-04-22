package org.apache.pdfbox.pdmodel.font;

import java.awt.geom.AffineTransform;
import java.awt.geom.GeneralPath;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDCIDFontType2_getNormalizedPath_Test {

    @Test
    public void getNormalizedPath_happyPath() throws IOException {
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        GeneralPath path = instance.getNormalizedPath(1);
        Assertions.assertNotNull(path);
    }

    @Test
    public void getNormalizedPath_emptyGlyph() throws IOException {
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        GeneralPath path = instance.getNormalizedPath(0);
        Assertions.assertEquals(new GeneralPath(), path);
    }

    @Test
    public void getNormalizedPath_invalidCode() throws Exception {
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        Assertions.assertThrows(IOException.class, () -> instance.getNormalizedPath(-1));
    }
}