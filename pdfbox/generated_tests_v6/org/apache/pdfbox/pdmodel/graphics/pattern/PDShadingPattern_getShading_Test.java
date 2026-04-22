package org.apache.pdfbox.pdmodel.graphics.pattern;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShadingPattern;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDShadingPattern_getShading_Test {

    @Test
    void getShading_happyPath() throws IOException {
        COSDictionary base = new COSDictionary();
        PDShadingPattern instance = new PDShadingPattern(base);
        instance.getCOSObject().setItem(COSName.SHADING, base);
        PDShading shading = instance.getShading();
        Assertions.assertNotNull(shading);
    }

    @Test
    void getShading_noShading() throws IOException {
        PDShadingPattern instance = new PDShadingPattern(new COSDictionary());
        PDShading shading = instance.getShading();
        Assertions.assertNull(shading);
    }

    @Test
    void getShading_ioException() throws IOException {
        PDShadingPattern instance = new PDShadingPattern(new COSDictionary());
        Assertions.assertThrows(IOException.class, () -> instance.getShading());
    }
}