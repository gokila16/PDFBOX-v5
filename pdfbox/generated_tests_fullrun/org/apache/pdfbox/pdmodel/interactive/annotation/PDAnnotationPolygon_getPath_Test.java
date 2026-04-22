package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationPolygon;

public class PDAnnotationPolygon_getPath_Test {

    @Test
    public void getPathReturnsNullWhenPathEntryIsMissing() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDAnnotationPolygon instance = new PDAnnotationPolygon(dictionary);
        // Method calls:
        // Assertions:
        Assertions.assertNull(instance.getPath());
    }

    @Test
    public void getPathReturnsEmptyArrayWhenPathEntryIsEmptyArray() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray pathCOSArray = new COSArray();
        dictionary.setItem(COSName.PATH, pathCOSArray);
        PDAnnotationPolygon instance = new PDAnnotationPolygon(dictionary);
        // Method calls:
        float[][] result = instance.getPath();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(0, result.length);
    }

    @Test
    public void getPathReturnsArrayOfEmptyFloatArraysWhenInnerElementsAreCOSArrays() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray pathCOSArray = new COSArray();
        COSArray innerArray1 = new COSArray();
        COSArray innerArray2 = new COSArray();
        pathCOSArray.add(innerArray1);
        pathCOSArray.add(innerArray2);
        dictionary.setItem(COSName.PATH, pathCOSArray);
        PDAnnotationPolygon instance = new PDAnnotationPolygon(dictionary);
        // Method calls:
        float[][] result = instance.getPath();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.length);
        Assertions.assertEquals(0, result[0].length);
        Assertions.assertEquals(0, result[1].length);
    }

    @Test
    public void getPathReturnsArrayWithEmptyFloatArraysForNonCOSArrayElements() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray pathCOSArray = new COSArray();
        COSArray innerArray1 = new COSArray();
        COSDictionary nonArrayElement = new COSDictionary(); // COSDictionary is a COSBase but not a COSArray
        COSArray innerArray2 = new COSArray();
        pathCOSArray.add(innerArray1);
        pathCOSArray.add(nonArrayElement);
        pathCOSArray.add(innerArray2);
        dictionary.setItem(COSName.PATH, pathCOSArray);
        PDAnnotationPolygon instance = new PDAnnotationPolygon(dictionary);
        // Method calls:
        float[][] result = instance.getPath();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(3, result.length);
        Assertions.assertEquals(0, result[0].length); // From innerArray1 (COSArray)
        Assertions.assertEquals(0, result[1].length); // From nonArrayElement (not COSArray)
        Assertions.assertEquals(0, result[2].length); // From innerArray2 (COSArray)
    }
}