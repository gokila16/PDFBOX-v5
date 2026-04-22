package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

public class PDAnnotation_getRectangle_Test
{
    @Test
    public void getRectangle_noRectEntry_returnsNull() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        PDAnnotation annotation = new PDAnnotation(dictionary) {};
        PDRectangle result = annotation.getRectangle();
        Assertions.assertNull(result);
    }

    @Test
    public void getRectangle_validRectArray_returnsPDRectangle() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        COSArray rectArray = new COSArray();
        float x1 = 10.0f;
        float y1 = 20.0f;
        float x2 = 30.0f;
        float y2 = 40.0f;
        COSNumber num1 = COSNumber.get(String.valueOf(x1));
        COSNumber num2 = COSNumber.get(String.valueOf(y1));
        COSNumber num3 = COSNumber.get(String.valueOf(x2));
        COSNumber num4 = COSNumber.get(String.valueOf(y2));
        rectArray.add(num1);
        rectArray.add(num2);
        rectArray.add(num3);
        rectArray.add(num4);
        dictionary.setItem(COSName.RECT, rectArray);
        PDAnnotation annotation = new PDAnnotation(dictionary) {};
        PDRectangle result = annotation.getRectangle();
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.contains(x1, y1));
        Assertions.assertTrue(result.contains(x2, y2));
        Assertions.assertFalse(result.contains(x1 - 0.1f, y1 - 0.1f)); // Point just outside lower-left
        Assertions.assertFalse(result.contains(x2 + 0.1f, y2 + 0.1f)); // Point just outside upper-right
    }

    @Test
    public void getRectangle_rectArrayTooSmall_returnsNull() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        COSArray rectArray = new COSArray();
        COSNumber num1 = COSNumber.get("10.0");
        COSNumber num2 = COSNumber.get("20.0");
        COSNumber num3 = COSNumber.get("30.0");
        rectArray.add(num1);
        rectArray.add(num2);
        rectArray.add(num3); // Only 3 elements
        dictionary.setItem(COSName.RECT, rectArray);
        PDAnnotation annotation = new PDAnnotation(dictionary) {};
        PDRectangle result = annotation.getRectangle();
        Assertions.assertNull(result);
    }

    @Test
    public void getRectangle_rectArrayTooLarge_returnsNull() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        COSArray rectArray = new COSArray();
        COSNumber num1 = COSNumber.get("10.0");
        COSNumber num2 = COSNumber.get("20.0");
        COSNumber num3 = COSNumber.get("30.0");
        COSNumber num4 = COSNumber.get("40.0");
        COSNumber num5 = COSNumber.get("50.0");
        rectArray.add(num1);
        rectArray.add(num2);
        rectArray.add(num3);
        rectArray.add(num4);
        rectArray.add(num5); // 5 elements
        dictionary.setItem(COSName.RECT, rectArray);
        PDAnnotation annotation = new PDAnnotation(dictionary) {};
        PDRectangle result = annotation.getRectangle();
        Assertions.assertNull(result);
    }

    @Test
    public void getRectangle_rectArrayContainsNonNumber_returnsNull() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        COSArray rectArray = new COSArray();
        COSNumber num1 = COSNumber.get("10.0");
        COSNumber num2 = COSNumber.get("20.0");
        COSArray nonNumber = new COSArray(); // COSArray is a COSBase but not a COSNumber
        COSNumber num4 = COSNumber.get("40.0");
        rectArray.add(num1);
        rectArray.add(num2);
        rectArray.add(nonNumber); // Third element is not a COSNumber
        rectArray.add(num4);
        dictionary.setItem(COSName.RECT, rectArray);
        PDAnnotation annotation = new PDAnnotation(dictionary) {};
        PDRectangle result = annotation.getRectangle();
        Assertions.assertNull(result);
    }
}