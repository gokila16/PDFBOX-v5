package org.apache.pdfbox.pdmodel.font;

import java.awt.geom.GeneralPath;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDCIDFontType2_getPath_Test {

    @Test
    public void happyPathTest() throws IOException {
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        GeneralPath path = instance.getPath(0);
        Assertions.assertNotNull(path);
    }

    @Test
    public void edgeCaseTest() throws IOException {
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        GeneralPath path = instance.getPath(-1);
        Assertions.assertEquals(new GeneralPath(), path);
    }

    @Test
    public void exceptionTest() throws IOException {
        PDCIDFontType2 instance = new PDCIDFontType2(new COSDictionary(), (PDType0Font) null);
        Assertions.assertThrows(IOException.class, () -> instance.getPath(0));
    }
}