package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationPolyline;
import java.util.ArrayList;
import java.util.List;

public class PDAnnotationPolyline_getEndPointEndingStyle_Test {

    @Test
    void getEndPointEndingStyle_noLEEntryInDictionary() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDAnnotationPolyline instance = new PDAnnotationPolyline(dictionary);
        // Method calls:
        String result = instance.getEndPointEndingStyle();
        // Assertions:
        assertEquals(PDAnnotationLine.LE_NONE, result);
    }

    @Test
    void getEndPointEndingStyle_LEEntryIsEmptyArray() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray array = new COSArray();
        dictionary.setItem(COSName.LE, array);
        PDAnnotationPolyline instance = new PDAnnotationPolyline(dictionary);
        // Method calls:
        String result = instance.getEndPointEndingStyle();
        // Assertions:
        assertEquals(PDAnnotationLine.LE_NONE, result);
    }

    @Test
    void getEndPointEndingStyle_LEEntryIsArrayWithSizeOne() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        List<String> names = new ArrayList<>();
        names.add("Circle");
        COSArray array = COSArray.ofCOSNames(names);
        dictionary.setItem(COSName.LE, array);
        PDAnnotationPolyline instance = new PDAnnotationPolyline(dictionary);
        // Method calls:
        String result = instance.getEndPointEndingStyle();
        // Assertions:
        assertEquals(PDAnnotationLine.LE_NONE, result);
    }

    @Test
    void getEndPointEndingStyle_LEEntryIsArrayWithSizeTwo_validNameAtIndexOne() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        List<String> names = new ArrayList<>();
        names.add("StartStyle");
        names.add("Square");
        COSArray array = COSArray.ofCOSNames(names);
        dictionary.setItem(COSName.LE, array);
        PDAnnotationPolyline instance = new PDAnnotationPolyline(dictionary);
        // Method calls:
        String result = instance.getEndPointEndingStyle();
        // Assertions:
        assertEquals("Square", result);
    }

    @Test
    void getEndPointEndingStyle_LEEntryIsArrayWithSizeGreaterThanTwo() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        List<String> names = new ArrayList<>();
        names.add("StartStyle");
        names.add("OpenArrow");
        names.add("Extra");
        COSArray array = COSArray.ofCOSNames(names);
        dictionary.setItem(COSName.LE, array);
        PDAnnotationPolyline instance = new PDAnnotationPolyline(dictionary);
        // Method calls:
        String result = instance.getEndPointEndingStyle();
        // Assertions:
        assertEquals("OpenArrow", result);
    }
}