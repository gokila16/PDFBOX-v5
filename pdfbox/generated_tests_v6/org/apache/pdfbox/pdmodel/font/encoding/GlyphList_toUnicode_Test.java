package org.apache.pdfbox.pdmodel.font.encoding;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GlyphList_toUnicode_Test {

    private static final Log LOG = LogFactory.getLog(GlyphList_toUnicode_Test.class);

    @Test
    public void testToUnicodeHappyPath() throws Exception {
        GlyphList instance = GlyphList.getAdobeGlyphList();
        String name = "uni0041"; // 'A'
        String unicode = instance.toUnicode(name);
        Assertions.assertEquals("A", unicode);
    }

    @Test
    public void testToUnicodeWithSuffix() throws Exception {
        GlyphList instance = GlyphList.getAdobeGlyphList();
        String name = "uni0041.suffix"; // 'A'
        String unicode = instance.toUnicode(name);
        Assertions.assertEquals("A", unicode);
    }

    @Test
    public void testToUnicodeNullInput() throws Exception {
        GlyphList instance = GlyphList.getAdobeGlyphList();
        String name = (String) null; 
        Assertions.assertThrows(NullPointerException.class, () -> instance.toUnicode(name));
    }
}