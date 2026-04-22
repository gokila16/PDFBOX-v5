package org.apache.pdfbox.pdmodel.graphics.color;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPattern_getPattern_Test {

    @Test
    public void getPattern_happyPath() throws IOException {
        PDPattern instance = new PDPattern((PDResources) null);
        COSArray array = new COSArray(); // Create a new COSArray instance
        PDColor color = new PDColor(array, (PDColorSpace) null);
        PDAbstractPattern pattern = instance.getPattern(color);
        Assertions.assertNotNull(pattern);
    }

    @Test
    public void getPattern_patternNotFound() throws IOException {
        PDPattern instance = new PDPattern((PDResources) null);
        COSArray array = new COSArray(); // Create a new COSArray instance
        PDColor color = new PDColor(array, (PDColorSpace) null);
        Assertions.assertThrows(IOException.class, () -> instance.getPattern(color));
    }

    @Test
    public void getPattern_nullColor() throws Exception {
        PDPattern instance = new PDPattern((PDResources) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getPattern(null));
    }
}