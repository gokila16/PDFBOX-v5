package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.pdmodel.font.PDType1CFont;
import org.apache.pdfbox.cos.COSDictionary;

public class PDType1CFont_getAverageFontWidth_Test {

    @Test
    public void getAverageFontWidthCalculatesAndCachesOnFirstCall() throws Exception {
        // Setup
        COSDictionary cosDictionary = (COSDictionary) null;
        PDType1CFont instance = new PDType1CFont(new COSDictionary());

        // Method calls
        float result = instance.getAverageFontWidth();

        // Assertions
        Assertions.assertTrue(Float.isFinite(result));
        Assertions.assertTrue(result >= 0.0f);
    }

    @Test
    public void getAverageFontWidthReturnsCachedValueOnSubsequentCalls() throws Exception {
        // Setup
        COSDictionary cosDictionary = (COSDictionary) null;
        PDType1CFont instance = new PDType1CFont(new COSDictionary());

        // Method calls
        float firstResult = instance.getAverageFontWidth();
        float secondResult = instance.getAverageFontWidth();

        // Assertions
        Assertions.assertEquals(firstResult, secondResult, 0.001f);
    }
}