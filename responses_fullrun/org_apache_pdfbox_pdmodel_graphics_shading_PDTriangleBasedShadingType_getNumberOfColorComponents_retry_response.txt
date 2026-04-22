package org.apache.pdfbox.pdmodel.graphics.shading;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShadingType4;
import org.apache.pdfbox.pdmodel.graphics.shading.PDTriangleBasedShadingType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDTriangleBasedShadingType_getNumberOfColorComponents_Test {

    @Test
    public void getNumberOfColorComponents_functionPresentReturnsOne() throws IOException {
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.FUNCTION, new COSDictionary()); // Corrected line
        PDTriangleBasedShadingType instance = new PDShadingType4(cosDictionary);
        int result = instance.getNumberOfColorComponents();
        Assertions.assertEquals(1, result);
    }

    @Test
    public void getNumberOfColorComponents_noFunctionDeviceRGBReturnsThree() throws IOException {
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.COLORSPACE, COSName.DEVICERGB); // Corrected line
        PDTriangleBasedShadingType instance = new PDShadingType4(cosDictionary);
        int result = instance.getNumberOfColorComponents();
        Assertions.assertEquals(3, result);
    }

    @Test
    public void getNumberOfColorComponents_noFunctionDeviceGrayReturnsOne() throws IOException {
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.COLORSPACE, COSName.DEVICEGRAY); // Corrected line
        PDTriangleBasedShadingType instance = new PDShadingType4(cosDictionary);
        int result = instance.getNumberOfColorComponents();
        Assertions.assertEquals(1, result);
    }

    @Test
    public void getNumberOfColorComponents_cachedValueReturnedOnSecondCall() throws IOException {
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.FUNCTION, new COSDictionary()); // Corrected line
        PDTriangleBasedShadingType instance = new PDShadingType4(cosDictionary);
        int firstResult = instance.getNumberOfColorComponents();
        int secondResult = instance.getNumberOfColorComponents();
        Assertions.assertEquals(1, firstResult);
        Assertions.assertEquals(firstResult, secondResult);
    }
}