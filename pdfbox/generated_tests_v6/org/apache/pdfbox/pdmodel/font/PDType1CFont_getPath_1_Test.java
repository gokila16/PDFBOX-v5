package org.apache.pdfbox.pdmodel.font;

import java.awt.geom.GeneralPath;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType1CFont_getPath_1_Test {

    @Test
    public void testGetPathWithHyphen() throws IOException {
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        GeneralPath path = instance.getPath(0);
        Assertions.assertNotNull(path);
    }

    @Test
    public void testGetPathWithNoGlyphSpace() throws IOException {
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        GeneralPath path = instance.getPath(0);
        Assertions.assertEquals(new GeneralPath(), path);
    }

    @Test
    public void testGetPathWithIOException() throws Exception {
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        Assertions.assertThrows(IOException.class, () -> instance.getPath(-1));
    }
}