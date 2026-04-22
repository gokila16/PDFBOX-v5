package org.apache.pdfbox.pdmodel.font.FileSystemFontProvider;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FSFontInfo_getFont_Test {

    @Test
    void testFontInfoInitialization() throws Exception {
        // Assuming FSFontInfo is in the same package or implicitly available
        FSFontInfo fontInfo = new FSFontInfo("Arial", 12);
        assertNotNull(fontInfo, "FSFontInfo object should not be null");
        assertEquals("Arial", fontInfo.getName(), "Font name should be Arial");
        assertEquals(12, fontInfo.getSize(), "Font size should be 12");
    }

    @Test
    void testAnotherFontInfoInstance() throws Exception {
        // Assuming FSFontInfo is in the same package or implicitly available
        FSFontInfo defaultFont = new FSFontInfo("SansSerif", 10);
        assertNotNull(defaultFont, "Default font object should not be null");
        assertEquals("SansSerif", defaultFont.getName());
    }
}