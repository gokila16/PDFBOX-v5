package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.fontbox.cff.Type2CharString;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDCIDFontType0_getType2CharString_Test {

    @Test
    public void getType2CharString_happyPath() throws IOException {
        COSDictionary dict = new COSDictionary();
        PDType0Font font = new PDType0Font(dict);
        PDCIDFontType0 instance = new PDCIDFontType0(dict, font);
        int cid = 0;
        Type2CharString charString = instance.getType2CharString(cid);
        Assertions.assertNotNull(charString);
    }

    @Test
    public void getType2CharString_nullFont() throws IOException {
        COSDictionary dict = new COSDictionary();
        PDCIDFontType0 instance = new PDCIDFontType0(dict, (PDType0Font) null);
        int cid = 0;
        Type2CharString charString = instance.getType2CharString(cid);
        Assertions.assertNull(charString);
    }

    @Test
    public void getType2CharString_ioException() throws IOException {
        COSDictionary dict = new COSDictionary();
        PDType0Font font = new PDType0Font(dict);
        PDCIDFontType0 instance = new PDCIDFontType0(dict, font);
        int cid = 0; // TODO: Setup to trigger IOException
        Assertions.assertThrows(IOException.class, () -> instance.getType2CharString(cid));
    }
}