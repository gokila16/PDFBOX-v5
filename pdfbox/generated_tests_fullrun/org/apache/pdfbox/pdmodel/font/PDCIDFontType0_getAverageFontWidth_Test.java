package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.font.PDType0Font;

public class PDCIDFontType0_getAverageFontWidth_Test {

    @Test
    public void getAverageFontWidthCalculatesAndCachesOnFirstCall() throws Exception {
        PDCIDFontType0 instance = new PDCIDFontType0(new COSDictionary(), (PDType0Font) null);
        float firstResult = instance.getAverageFontWidth();
        assertTrue(Float.isFinite(firstResult));
    }

    @Test
    public void getAverageFontWidthReturnsCachedValueOnSubsequentCalls() throws Exception {
        PDCIDFontType0 instance = new PDCIDFontType0(new COSDictionary(), (PDType0Font) null);
        float firstResult = instance.getAverageFontWidth();
        float secondResult = instance.getAverageFontWidth();
        assertEquals(firstResult, secondResult, 0.001f);
    }
}