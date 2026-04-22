package org.apache.pdfbox.pdmodel.font;

import java.awt.geom.Point2D;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName;

public class PDType1Font_getWidthFromFont_Test {

    @Test
    public void testGetWidthFromFontHappyPath() throws IOException {
        PDType1Font instance = new PDType1Font(FontName.HELVETICA); // Use a valid FontName
        int code = 65; // Assuming 65 corresponds to 'A'
        float width = instance.getWidthFromFont(code);
        float expectedWidth = 600; // Replace with the actual expected width for 'A' from the font
        Assertions.assertEquals(expectedWidth, width);
    }

    @Test
    public void testGetWidthFromFontNotDef() throws IOException {
        PDType1Font instance = new PDType1Font(FontName.HELVETICA); // Use a valid FontName
        int code = 0; // Assuming 0 corresponds to ".notdef"
        float width = instance.getWidthFromFont(code);
        Assertions.assertEquals(250, width);
    }

    @Test
    public void testGetWidthFromFontIOException() throws Exception {
        PDType1Font instance = new PDType1Font(FontName.HELVETICA); // Use a valid FontName
        int code = -1; // Assuming -1 is an invalid code
        Assertions.assertThrows(IOException.class, () -> instance.getWidthFromFont(code));
    }
}