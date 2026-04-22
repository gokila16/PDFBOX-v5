package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;

public class PDType1CFont_getHeight_Test {

    @Test
    public void testGetHeightHappyPath() throws IOException {
        PDType1CFont instance = new PDType1CFont((COSDictionary) null);
        int code = 0;
        String name = instance.codeToName(code);
        float height = (float) instance.cffFont.getType1CharString(name).getBounds().getHeight();
        instance.glyphHeights.put(name, height);
        Assertions.assertEquals(height, instance.getHeight(code));
    }

    @Test
    public void testGetHeightCachedValue() throws IOException {
        PDType1CFont instance = new PDType1CFont((COSDictionary) null);
        int code = 0;
        String name = instance.codeToName(code);
        float expectedHeight = 12.0f;
        instance.glyphHeights.put(name, expectedHeight);
        float height = instance.getHeight(code);
        Assertions.assertEquals(expectedHeight, height);
    }

    @Test
    public void testGetHeightNoEmbeddedCFFont() throws IOException {
        PDType1CFont instance = new PDType1CFont((COSDictionary) null);
        int code = 0;
        instance.cffFont = null;
        float height = instance.getHeight(code);
        Assertions.assertEquals(0, height);
    }
}