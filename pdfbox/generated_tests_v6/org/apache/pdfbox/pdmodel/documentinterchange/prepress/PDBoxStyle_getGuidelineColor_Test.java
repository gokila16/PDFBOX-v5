package org.apache.pdfbox.pdmodel.documentinterchange.prepress;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDBoxStyle_getGuidelineColor_Test {

    @Test
    public void getGuidelineColorReturnsDefaultColor() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        PDBoxStyle instance = new PDBoxStyle(); // Assuming PDBoxStyle is a valid class
        instance.setDictionary(dictionary); // Assuming a method to set the dictionary
        PDColor result = instance.getGuidelineColor();
        Assertions.assertArrayEquals(new float[]{0.0f, 0.0f, 0.0f}, result.getComponents());
    }

    @Test
    public void getGuidelineColorReturnsSetColor() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        COSArray colorValues = new COSArray();
        colorValues.add(new COSInteger(255L, false)); // Added boolean parameter
        colorValues.add(new COSInteger(0L, false));   // Added boolean parameter
        colorValues.add(new COSInteger(0L, false));   // Added boolean parameter
        dictionary.setItem(COSName.C, colorValues);
        PDBoxStyle instance = new PDBoxStyle(); // Assuming PDBoxStyle is a valid class
        instance.setDictionary(dictionary); // Assuming a method to set the dictionary
        PDColor result = instance.getGuidelineColor();
        Assertions.assertArrayEquals(new float[]{1.0f, 0.0f, 0.0f}, result.getComponents());
    }

    @Test
    public void getGuidelineColorHandlesNullColorArray() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        PDBoxStyle instance = new PDBoxStyle(); // Assuming PDBoxStyle is a valid class
        instance.setDictionary(dictionary); // Assuming a method to set the dictionary
        PDColor result = instance.getGuidelineColor();
        Assertions.assertArrayEquals(new float[]{0.0f, 0.0f, 0.0f}, result.getComponents());
    }
}