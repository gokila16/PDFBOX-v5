package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType3Font_getHeight_Test {

    @Test
    public void getHeightReturnsHalfBoundingBoxHeight() throws IOException {
        COSDictionary dict = new COSDictionary();
        PDType3Font instance = new PDType3Font(dict);
        PDFontDescriptor desc = instance.getFontDescriptor();
        PDRectangle bbox = new PDRectangle(0, 0, 100, 50);
        desc.setFontBoundingBox(bbox);
        Assertions.assertEquals(25.0f, instance.getHeight(0));
    }

    @Test
    public void getHeightReturnsCapHeightWhenBoundingBoxIsNull() throws IOException {
        COSDictionary dict = new COSDictionary();
        PDType3Font instance = new PDType3Font(dict);
        PDFontDescriptor desc = instance.getFontDescriptor();
        float capHeight = 12.0f;
        desc.setFontBoundingBox(null);
        Assertions.assertEquals(capHeight, instance.getHeight(0));
    }

    @Test
    public void getHeightReturnsZeroWhenFontDescriptorIsNull() throws IOException {
        COSDictionary dict = new COSDictionary();
        PDType3Font instance = new PDType3Font(dict);
        Assertions.assertEquals(0.0f, instance.getHeight(0));
    }
}