package org.apache.pdfbox.pdmodel.font;

import java.awt.geom.GeneralPath;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.apache.fontbox.FontBoxFont;
import org.apache.fontbox.afm.AFMParser;
import org.apache.fontbox.afm.FontMetrics;
import org.apache.pdfbox.pdmodel.font.encoding.GlyphList;
import org.apache.pdfbox.pdmodel.font.encoding.SymbolEncoding;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Standard14Fonts_getAFM_Test {

    @Test
    public void testGetAFMValidFontName() throws Exception {
        FontMetrics metrics = Standard14Fonts.getAFM("Helvetica");
        Assertions.assertNotNull(metrics);
    }

    @Test
    public void testGetAFMInvalidFontName() throws Exception {
        FontMetrics metrics = Standard14Fonts.getAFM("InvalidFontName");
        Assertions.assertNull(metrics);
    }

    @Test
    public void testGetAFMThrowsIllegalArgumentException() throws Exception {
        Assertions.assertThrows(IllegalArgumentException.class, () -> Standard14Fonts.getAFM((String) null));
    }
}