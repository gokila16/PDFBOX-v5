package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;

public class PDType1CFont_getStringWidth_Test {

    @Test
    public void testGetStringWidthHappyPath() throws IOException {
        COSDictionary dict = new COSDictionary(); // Create a new COSDictionary instance
        PDType1CFont instance = new PDType1CFont(dict);
        float expectedWidth = 50.0f; // Replace with the actual expected width for "test"
        Assertions.assertEquals(expectedWidth, instance.getStringWidth("test"));
    }

    @Test
    public void testGetStringWidthNoCffFont() throws IOException {
        COSDictionary dict = new COSDictionary(); // Create a new COSDictionary instance
        PDType1CFont instance = new PDType1CFont(dict);
        Assertions.assertEquals(0, instance.getStringWidth("test"));
    }

    @Test
    public void testGetStringWidthGlyphNotAvailable() throws Exception {
        COSDictionary dict = new COSDictionary(); // Create a new COSDictionary instance
        PDType1CFont instance = new PDType1CFont(dict);
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.getStringWidth("invalidGlyph"));
    }
}