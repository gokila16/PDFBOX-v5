package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;

public class PDBorderStyleDictionary_getWidth_Test {

    @Test
    public void testGetWidthWithNoBorder() throws IOException {
        PDBorderStyleDictionary instance = new PDBorderStyleDictionary(new COSDictionary());
        float width = instance.getWidth();
        Assertions.assertEquals(0.0, width);
    }

    @Test
    public void testGetWidthWithDefaultBorder() throws IOException {
        PDBorderStyleDictionary instance = new PDBorderStyleDictionary(new COSDictionary());
        float width = instance.getWidth();
        Assertions.assertEquals(1.0, width);
    }

    @Test
    public void testGetWidthWithInvalidBorder() throws IOException {
        PDBorderStyleDictionary instance = new PDBorderStyleDictionary(new COSDictionary());
        float width = instance.getWidth();
        Assertions.assertEquals(0.0, width);
    }
}