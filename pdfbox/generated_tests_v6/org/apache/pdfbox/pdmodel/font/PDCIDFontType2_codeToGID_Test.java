package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.font.PDType0Font;

public class PDCIDFontType2_codeToGID_Test {

    @Test
    public void testCodeToGID_HappyPath() throws IOException {
        COSDictionary dict = new COSDictionary(); // Create a new COSDictionary
        PDCIDFontType2 instance = new PDCIDFontType2(dict, (PDType0Font) null);
        int code = 65; // Example character code
        int expectedGID = 1; // Expected GID for the character code
        int gid = instance.codeToGID(code);
        Assertions.assertEquals(expectedGID, gid);
    }

    @Test
    public void testCodeToGID_EmbeddedFont() throws IOException {
        COSDictionary dict = new COSDictionary(); // Create a new COSDictionary
        PDCIDFontType2 instance = new PDCIDFontType2(dict, (PDType0Font) null);
        int code = 66; // Example character code
        int expectedGID = 2; // Expected GID for the character code
        int gid = instance.codeToGID(code);
        Assertions.assertEquals(expectedGID, gid);
    }

    @Test
    public void testCodeToGID_NoMapping() throws IOException {
        COSDictionary dict = new COSDictionary(); // Create a new COSDictionary
        PDCIDFontType2 instance = new PDCIDFontType2(dict, (PDType0Font) null);
        int invalidCode = 999; // Example invalid character code
        Assertions.assertThrows(IOException.class, () -> instance.codeToGID(invalidCode));
    }
}