package org.apache.pdfbox.pdmodel.font;

import java.awt.geom.GeneralPath;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName;

public class PDType1Font_getPath_Test {

    @Test
    public void happyPathTest() throws IOException {
        PDType1Font instance = new PDType1Font(FontName.HELVETICA); // Use a valid FontName
        String name = "test";
        GeneralPath path = instance.getPath(name);
        Assertions.assertNotNull(path);
    }

    @Test
    public void notDefPathTest() throws IOException {
        PDType1Font instance = new PDType1Font(FontName.HELVETICA); // Use a valid FontName
        String name = ".notdef";
        GeneralPath path = instance.getPath(name);
        Assertions.assertEquals(new GeneralPath(), path);
    }

    @Test
    public void exceptionOnInvalidInputTest() throws Exception {
        PDType1Font instance = new PDType1Font(FontName.HELVETICA); // Use a valid FontName
        String name = "invalidFontName";
        Assertions.assertThrows(IOException.class, () -> instance.getPath(name));
    }
}