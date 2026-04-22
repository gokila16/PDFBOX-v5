package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
// import org.apache.pdfbox.pdmodel.font.PDType1CFont; // Already in the same package, no explicit import needed

public class PDType1CFont_getAverageFontWidth_Test {

    @Test
    public void getAverageFontWidth_firstCall_calculatesAndReturnsWidth() throws Exception {
        COSDictionary cosDictionary = new COSDictionary(); // Fix: Provide a non-null COSDictionary
        PDType1CFont instance = new PDType1CFont(cosDictionary);
        float result = instance.getAverageFontWidth();
        Assertions.assertNotEquals(Float.NaN, result);
        Assertions.assertNotEquals(Float.POSITIVE_INFINITY, result);
        Assertions.assertNotEquals(Float.NEGATIVE_INFINITY, result);
    }

    @Test
    public void getAverageFontWidth_subsequentCall_returnsCachedWidth() throws Exception {
        COSDictionary cosDictionary = new COSDictionary(); // Fix: Provide a non-null COSDictionary
        PDType1CFont instance = new PDType1CFont(cosDictionary);
        float firstCallResult = instance.getAverageFontWidth();
        float secondCallResult = instance.getAverageFontWidth();
        Assertions.assertEquals(firstCallResult, secondCallResult, 0.0f);
    }
}