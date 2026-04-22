package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.Arrays;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;

public class PDAnnotation_getBorder_Test
{
    @Test
    void getBorder_noBorderEntry_returnsDefaultArray() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDAnnotation annotation = new PDAnnotationSquare(dictionary);

        // Method calls:
        COSArray result = annotation.getBorder();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(Arrays.asList(0, 0, 1), result.toCOSNumberIntegerList());
    }

    @Test
    void getBorder_emptyBorderArray_padsWithZeros() throws Exception
    {
        // Setup:
        COSArray originalBorder = new COSArray();
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.BORDER, originalBorder);
        PDAnnotation annotation = new PDAnnotationSquare(dictionary);

        // Method calls:
        COSArray result = annotation.getBorder();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertNotSame(originalBorder, result);
        Assertions.assertEquals(Arrays.asList(0, 0, 0), result.toCOSNumberIntegerList());
    }

    @Test
    void getBorder_oneElementBorderArray_padsWithZeros() throws Exception
    {
        // Setup:
        COSArray originalBorder = new COSArray();
        originalBorder.add(COSInteger.get(5));
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.BORDER, originalBorder);
        PDAnnotation annotation = new PDAnnotationSquare(dictionary);

        // Method calls:
        COSArray result = annotation.getBorder();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertNotSame(originalBorder, result);
        Assertions.assertEquals(Arrays.asList(5, 0, 0), result.toCOSNumberIntegerList());
    }

    @Test
    void getBorder_twoElementBorderArray_padsWithZeros() throws Exception
    {
        // Setup:
        COSArray originalBorder = new COSArray();
        originalBorder.add(COSInteger.get(5));
        originalBorder.add(COSInteger.get(10));
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.BORDER, originalBorder);
        PDAnnotation annotation = new PDAnnotationSquare(dictionary);

        // Method calls:
        COSArray result = annotation.getBorder();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertNotSame(originalBorder, result);
        Assertions.assertEquals(Arrays.asList(5, 10, 0), result.toCOSNumberIntegerList());
    }

    @Test
    void getBorder_threeElementBorderArray_returnsOriginal() throws Exception
    {
        // Setup:
        COSArray originalBorder = new COSArray();
        originalBorder.add(COSInteger.get(5));
        originalBorder.add(COSInteger.get(10));
        originalBorder.add(COSInteger.get(1));
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.BORDER, originalBorder);
        PDAnnotation annotation = new PDAnnotationSquare(dictionary);

        // Method calls:
        COSArray result = annotation.getBorder();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertSame(originalBorder, result);
        Assertions.assertEquals(Arrays.asList(5, 10, 1), result.toCOSNumberIntegerList());
    }

    @Test
    void getBorder_fourElementBorderArray_returnsOriginal() throws Exception
    {
        // Setup:
        COSArray originalBorder = new COSArray();
        originalBorder.add(COSInteger.get(5));
        originalBorder.add(COSInteger.get(10));
        originalBorder.add(COSInteger.get(1));
        originalBorder.add(COSInteger.get(2));
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.BORDER, originalBorder);
        PDAnnotation annotation = new PDAnnotationSquare(dictionary);

        // Method calls:
        COSArray result = annotation.getBorder();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertSame(originalBorder, result);
        Assertions.assertEquals(Arrays.asList(5, 10, 1, 2), result.toCOSNumberIntegerList());
    }
}