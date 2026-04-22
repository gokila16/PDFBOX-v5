package org.apache.pdfbox.pdmodel.font;

import java.awt.geom.GeneralPath;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName;

public class PDType1Font_getNormalizedPath_Test {

    @Test
    public void happyPathTest() throws IOException {
        PDType1Font instance = new PDType1Font(FontName.HELVETICA); // Use a valid FontName
        String name = instance.getEncoding().getName(0); // Assuming 0 is a valid code
        GeneralPath path = instance.getPath(name);
        Assertions.assertNotNull(path);
    }

    @Test
    public void notDefPathTest() throws IOException {
        PDType1Font instance = new PDType1Font(FontName.HELVETICA); // Use a valid FontName
        GeneralPath path = instance.getNormalizedPath(-1); // Assuming -1 is an invalid code
        Assertions.assertEquals(instance.getPath(".notdef"), path);
    }

    @Test
    public void ioExceptionTest() throws IOException {
        PDType1Font instance = new PDType1Font(FontName.HELVETICA); // Use a valid FontName
        Assertions.assertThrows(IOException.class, () -> instance.getNormalizedPath(0)); // Adjust code as necessary to trigger IOException
    }
}