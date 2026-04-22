package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.net.URISyntaxException;
import org.apache.pdfbox.pdmodel.font.PDFontDescriptor;
import org.apache.pdfbox.pdmodel.font.PDCIDSystemInfo;
import org.apache.pdfbox.pdmodel.font.CIDFontMapping;
import org.apache.pdfbox.pdmodel.font.FontMapperImpl;
import org.apache.fontbox.ttf.OpenTypeFont;
import org.apache.fontbox.ttf.TrueTypeFont;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FontMapperImpl_getCIDFont_Test {

    @Test
    public void testGetCIDFontWithOTF() throws IOException, URISyntaxException {
        FontMapperImpl instance = new FontMapperImpl();
        String baseFont = "test";
        PDFontDescriptor fontDescriptor = new PDFontDescriptor((COSDictionary) null);
        PDCIDSystemInfo cidSystemInfo = null; // TODO: parameter could not be resolved
        CIDFontMapping result = instance.getCIDFont(baseFont, fontDescriptor, cidSystemInfo);
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.getOtfFont() != null);
    }

    @Test
    public void testGetCIDFontWithTTF() throws IOException, URISyntaxException {
        FontMapperImpl instance = new FontMapperImpl();
        String baseFont = "test";
        PDFontDescriptor fontDescriptor = new PDFontDescriptor((COSDictionary) null);
        PDCIDSystemInfo cidSystemInfo = null; // TODO: parameter could not be resolved
        CIDFontMapping result = instance.getCIDFont(baseFont, fontDescriptor, cidSystemInfo);
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.getTtfFont() != null);
    }

    @Test
    public void testGetCIDFontWithNullBaseFont() throws Exception {
        FontMapperImpl instance = new FontMapperImpl();
        String baseFont = null;
        PDFontDescriptor fontDescriptor = new PDFontDescriptor((COSDictionary) null);
        PDCIDSystemInfo cidSystemInfo = null; // TODO: parameter could not be resolved
        Assertions.assertThrows(NullPointerException.class, () -> instance.getCIDFont(baseFont, fontDescriptor, cidSystemInfo));
    }
}