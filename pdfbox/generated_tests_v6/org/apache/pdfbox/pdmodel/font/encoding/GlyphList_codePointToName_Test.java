package org.apache.pdfbox.pdmodel.font.encoding;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import org.apache.pdfbox.pdmodel.font.encoding.GlyphList; // Added import for GlyphList

public class GlyphList_codePointToName_Test {

    @Test
    public void testValidCodePoint() throws Exception {
        GlyphList instance = GlyphList.getAdobeGlyphList();
        String name = instance.codePointToName(65);
        Assertions.assertEquals("A", name);
    }

    @Test
    public void testUnknownCodePoint() throws Exception {
        GlyphList instance = GlyphList.getAdobeGlyphList();
        String name = instance.codePointToName(999999);
        Assertions.assertEquals(".notdef", name);
    }

    @Test
    public void testNegativeCodePoint() throws Exception {
        GlyphList instance = GlyphList.getAdobeGlyphList();
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.codePointToName(-1));
    }
}