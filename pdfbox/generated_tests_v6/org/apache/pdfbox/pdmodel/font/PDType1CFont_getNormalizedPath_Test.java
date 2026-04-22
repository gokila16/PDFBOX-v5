package org.apache.pdfbox.pdmodel.font;

import java.awt.geom.GeneralPath;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType1CFont_getNormalizedPath_Test {

    @Test
    public void happyPathTest() throws IOException {
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        int code = 0;
        GeneralPath path = instance.getNormalizedPath(code);
        Assertions.assertNotNull(path);
    }

    @Test
    public void notDefPathTest() throws IOException {
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        int code = 999; // Assuming 999 is an invalid code
        GeneralPath path = instance.getNormalizedPath(code);
        Assertions.assertEquals(new GeneralPath(), path);
    }

    @Test
    public void ioExceptionTest() throws Exception {
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        int code = -1; // Assuming -1 triggers an IOException
        Assertions.assertThrows(IOException.class, () -> instance.getNormalizedPath(code));
    }
}