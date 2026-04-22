package org.apache.pdfbox.pdmodel.font;

import java.awt.geom.GeneralPath;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType1CFont_getPath_0_Test {

    @Test
    public void testGetPathWithValidName() throws IOException {
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        String name = "hyphen";
        GeneralPath path = instance.getPath(name);
        Assertions.assertNotNull(path);
    }

    @Test
    public void testGetPathWithNotDef() throws IOException {
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        String name = ".notdef";
        GeneralPath path = instance.getPath(name);
        Assertions.assertEquals(new GeneralPath(), path);
    }

    @Test
    public void testGetPathWithNullName() throws Exception {
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        Assertions.assertThrows(NullPointerException.class, () -> instance.getPath(null));
    }
}