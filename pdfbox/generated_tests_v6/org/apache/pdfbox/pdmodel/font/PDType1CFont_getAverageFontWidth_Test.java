package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType1CFont_getAverageFontWidth_Test {

    @Test
    public void getAverageFontWidthReturnsCalculatedValue() throws IOException {
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        float avgWidth = instance.getAverageFontWidth();
        float expectedAvgWidth = 0.0f; // Replace with the expected value
        Assertions.assertEquals(expectedAvgWidth, avgWidth, 0.01);
    }

    @Test
    public void getAverageFontWidthCachesValue() throws IOException {
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        float firstCall = instance.getAverageFontWidth();
        float secondCall = instance.getAverageFontWidth();
        Assertions.assertSame(firstCall, secondCall);
    }

    @Test
    public void getAverageFontWidthHandlesNullAvgWidth() throws Exception {
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        Assertions.assertThrows(NullPointerException.class, () -> instance.getAverageFontWidth());
    }
}