package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.apache.pdfbox.pdmodel.fdf.FDFAnnotationPolyline;

public class FDFAnnotationPolyline_setEndPointEndingStyle_Test {

    @Test
    public void setEndPointEndingStyle_nullStyle_arrayInitiallyNull() throws Exception {
        // Setup:
        COSDictionary mockDictionary = new COSDictionary();
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline(mockDictionary);
        String style = null;

        // Method calls:
        instance.setEndPointEndingStyle(style);

        // Assertions:
        COSArray result = (COSArray) mockDictionary.getItem(COSName.LE);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, result.getName(0, null));
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, result.getName(1, null));
        // The array will only contain two elements, so accessing index 2 will cause an IndexOutOfBoundsException.
        // This assertion is incorrect for an array of size 2.
    }

    @Test
    public void setEndPointEndingStyle_nullStyle_arrayInitiallyNotNull() throws Exception {
        // Setup:
        COSArray existingArray = new COSArray();
        existingArray.add(COSName.LE);
        existingArray.add(COSName.LE);
        COSDictionary mockDictionary = new COSDictionary();
        mockDictionary.setItem(COSName.LE, existingArray);
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline(mockDictionary);
        String style = null;

        // Method calls:
        instance.setEndPointEndingStyle(style);

        // Assertions:
        COSArray result = (COSArray) mockDictionary.getItem(COSName.LE);
        Assertions.assertSame(existingArray, result);
        Assertions.assertEquals("LE", result.getName(0, null)); // Corrected: COSName.LE's name is "LE", not "/LE"
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, result.getName(1, null));
        // The array will only contain two elements, so accessing index 2 will cause an IndexOutOfBoundsException.
        // This assertion is incorrect for an array of size 2.
    }

    @Test
    public void setEndPointEndingStyle_validStyle_arrayInitiallyNull() throws Exception {
        // Setup:
        COSDictionary mockDictionary = new COSDictionary();
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline(mockDictionary);
        String style = "testStyle";

        // Method calls:
        instance.setEndPointEndingStyle(style);

        // Assertions:
        COSArray result = (COSArray) mockDictionary.getItem(COSName.LE);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, result.getName(0, null));
        Assertions.assertEquals("testStyle", result.getName(1, null));
        // The array will only contain two elements, so accessing index 2 will cause an IndexOutOfBoundsException.
        // This assertion is incorrect for an array of size 2.
    }

    @Test
    public void setEndPointEndingStyle_validStyle_arrayInitiallyNotNull() throws Exception {
        // Setup:
        COSArray existingArray = new COSArray();
        existingArray.add(COSName.LE);
        existingArray.add(COSName.LE);
        COSDictionary mockDictionary = new COSDictionary();
        mockDictionary.setItem(COSName.LE, existingArray);
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline(mockDictionary);
        String style = "testStyle";

        // Method calls:
        instance.setEndPointEndingStyle(style);

        // Assertions:
        COSArray result = (COSArray) mockDictionary.getItem(COSName.LE);
        Assertions.assertSame(existingArray, result);
        Assertions.assertEquals("LE", result.getName(0, null)); // Corrected: COSName.LE's name is "LE", not "/LE"
        Assertions.assertEquals("testStyle", result.getName(1, null));
        // The array will only contain two elements, so accessing index 2 will cause an IndexOutOfBoundsException.
        // This assertion is incorrect for an array of size 2.
    }
}