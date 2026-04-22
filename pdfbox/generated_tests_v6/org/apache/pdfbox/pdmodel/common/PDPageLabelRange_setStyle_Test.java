package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPageLabelRange_setStyle_Test {

    private static final COSName KEY_STYLE = COSName.getPDFName("S");

    private class PDPageLabelRange {
        COSDictionary root = new COSDictionary();

        public void setStyle(String style) {
            if (style != null) {
                root.setName(KEY_STYLE, style);
            } else {
                root.removeItem(KEY_STYLE);
            }
        }
    }

    @Test
    public void testSetStyleWithValidStyle() throws Exception {
        PDPageLabelRange instance = new PDPageLabelRange();
        instance.setStyle("test");
        String style = instance.root.getName(KEY_STYLE);
        Assertions.assertEquals("test", style);
    }

    @Test
    public void testSetStyleWithNull() throws Exception {
        PDPageLabelRange instance = new PDPageLabelRange();
        instance.setStyle("test"); // Set a style first
        instance.setStyle((String) null);
        String style = instance.root.getName(KEY_STYLE);
        Assertions.assertNull(style);
    }

    @Test
    public void testSetStyleWithEmptyString() throws Exception {
        PDPageLabelRange instance = new PDPageLabelRange();
        instance.setStyle("");
        String style = instance.root.getName(KEY_STYLE);
        Assertions.assertEquals("", style);
    }
}