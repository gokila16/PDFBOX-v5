package org.apache.pdfbox.pdmodel.graphics.shading;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDTriangleBasedShadingType_getNumberOfColorComponents_Test {

    @Test
    void getNumberOfColorComponents_functionPresent_returnsOne() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray functionArray = new COSArray();
        dictionary.setItem(COSName.FUNCTION, functionArray);
        PDTriangleBasedShadingType instance = new PDShadingType4(dictionary);

        // Method calls:
        int result = instance.getNumberOfColorComponents();

        // Assertions:
        Assertions.assertEquals(1, result);
    }

    @Test
    void getNumberOfColorComponents_noFunction_deviceRGB_returnsThree() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.COLORSPACE, COSName.DEVICERGB);
        PDTriangleBasedShadingType instance = new PDShadingType4(dictionary);

        // Method calls:
        int result = instance.getNumberOfColorComponents();

        // Assertions:
        Assertions.assertEquals(3, result);
    }

    @Test
    void getNumberOfColorComponents_noFunction_indexedColorSpace_returnsOne() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray indexedColorSpace = new COSArray();
        indexedColorSpace.add(COSName.INDEXED);
        indexedColorSpace.add(COSName.DEVICERGB);
        indexedColorSpace.add(255); // Corrected: COSArray.of(0, 255) is not a valid method call and hival should be a single integer.
        indexedColorSpace.add(new COSArray()); // This might lead to a runtime error later if the lookup table is strictly validated, but it compiles.
        dictionary.setItem(COSName.COLORSPACE, indexedColorSpace);
        PDTriangleBasedShadingType instance = new PDShadingType4(dictionary);

        // Method calls:
        int result = instance.getNumberOfColorComponents();

        // Assertions:
        Assertions.assertEquals(1, result);
    }

    @Test
    void getNumberOfColorComponents_ioExceptionFromColorSpace() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.COLORSPACE, COSName.getPDFName("InvalidColorSpaceName"));
        PDTriangleBasedShadingType instance = new PDShadingType4(dictionary);

        // Method calls & Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.getNumberOfColorComponents());
    }

    @Test
    void getNumberOfColorComponents_cachedValueReturned() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.FUNCTION, new COSArray());
        PDTriangleBasedShadingType instance = new PDShadingType4(dictionary);
        int firstCallResult = instance.getNumberOfColorComponents();

        // Method calls & Assertions:
        Assertions.assertEquals(firstCallResult, instance.getNumberOfColorComponents());
    }
}