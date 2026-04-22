package org.apache.pdfbox.pdmodel.graphics.shading;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDShadingType2_getCoords_Test {

    @Test
    public void getCoordsReturnsCOSArrayWhenCalled() throws Exception {
        COSDictionary cosDictionary = new COSDictionary();
        PDShadingType2 instance = new PDShadingType2(cosDictionary);
        COSArray coords = instance.getCoords();
        Assertions.assertNotNull(coords);
    }

    @Test
    public void getCoordsReturnsSameCOSArrayOnSubsequentCalls() throws Exception {
        COSDictionary cosDictionary = new COSDictionary();
        PDShadingType2 instance = new PDShadingType2(cosDictionary);
        COSArray firstCall = instance.getCoords();
        COSArray secondCall = instance.getCoords();
        Assertions.assertSame(firstCall, secondCall);
    }

    @Test
    public void getCoordsReturnsNonNullCOSArrayAfterInitialization() throws Exception {
        COSDictionary cosDictionary = new COSDictionary();
        PDShadingType2 instance = new PDShadingType2(cosDictionary);
        COSArray coords = instance.getCoords();
        Assertions.assertNotNull(coords);
        // TODO: Add assertions to check the contents of the COSArray if applicable.
    }
}