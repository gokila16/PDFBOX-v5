package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.font.PDType3CharProc;
import org.apache.pdfbox.pdmodel.font.PDType3Font;

public class PDType3Font_getWidthFromFont_Test {

    @Test
    public void testGetWidthFromFontHappyPath() throws IOException {
        PDType3Font instance = new PDType3Font(new COSDictionary());
        int code = 0;
        PDType3CharProc charProc = instance.getCharProc(code);
        float width = charProc.getWidth();
        float expectedWidth = 0; // Set an expected width value here
        Assertions.assertEquals(expectedWidth, width);
    }

    @Test
    public void testGetWidthFromFontNullCharProc() throws IOException {
        PDType3Font instance = new PDType3Font(new COSDictionary());
        int code = 0;
        PDType3CharProc charProc = instance.getCharProc(code);
        float width = instance.getWidthFromFont(code);
        Assertions.assertEquals(0, width);
    }

    @Test
    public void testGetWidthFromFontEmptyCharProc() throws IOException {
        PDType3Font instance = new PDType3Font(new COSDictionary());
        int code = 0;
        PDType3CharProc charProc = instance.getCharProc(code);
        float width = instance.getWidthFromFont(code);
        Assertions.assertEquals(0, width);
    }
}