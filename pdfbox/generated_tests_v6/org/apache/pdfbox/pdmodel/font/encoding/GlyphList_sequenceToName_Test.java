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
import java.net.URISyntaxException;
import org.apache.pdfbox.pdmodel.font.encoding.GlyphList; // Added import for GlyphList

public class GlyphList_sequenceToName_Test {

    @Test
    public void testValidUnicodeSequence() throws Exception {
        GlyphList instance = GlyphList.getAdobeGlyphList();
        String unicodeSequence = "test";
        String result = instance.sequenceToName(unicodeSequence);
        Assertions.assertEquals("expectedGlyphName", result);
    }

    @Test
    public void testUnknownUnicodeSequence() throws Exception {
        GlyphList instance = GlyphList.getAdobeGlyphList();
        String unicodeSequence = "unknownSequence";
        String result = instance.sequenceToName(unicodeSequence);
        Assertions.assertEquals(".notdef", result);
    }

    @Test
    public void testNullUnicodeSequence() throws Exception {
        GlyphList instance = GlyphList.getAdobeGlyphList();
        String unicodeSequence = (String) null;
        Assertions.assertThrows(NullPointerException.class, () -> instance.sequenceToName(unicodeSequence));
    }
}