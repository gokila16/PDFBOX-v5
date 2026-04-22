package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationPolyline;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class PDAnnotationPolyline_getStartPointEndingStyle_Test {

    @Test
    void leArrayIsMissing() throws Exception {
        // Scenario: Verifies that LE_NONE is returned when the LE entry is missing from the annotation's dictionary.
        // Covers branches: Branch 1 (false), Branch 2 (false)
        // Setup:
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        // The internal dictionary will not contain COSName.LE by default.
        // Method calls:
        String result = instance.getStartPointEndingStyle();
        // Assertions:
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, result);
    }

    @Test
    void leArrayIsEmpty() throws Exception {
        // Scenario: Verifies that LE_NONE is returned when the LE entry exists but is an empty COSArray.
        // Covers branches: Branch 1 (true), Branch 2 (false)
        // Setup:
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        COSDictionary dictionary = instance.getCOSObject();
        COSArray emptyArray = new COSArray();
        dictionary.setItem(COSName.LE, emptyArray);
        // Method calls:
        String result = instance.getStartPointEndingStyle();
        // Assertions:
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, result);
    }

    @Test
    void leArrayHasOneElement() throws Exception {
        // Scenario: Verifies that LE_NONE is returned when the LE entry exists and is a COSArray with only one element.
        // Covers branches: Branch 1 (true), Branch 2 (false)
        // Setup:
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        COSDictionary dictionary = instance.getCOSObject();
        // Fix: Use COSArray.ofCOSNames to create the array with COSName elements, as COSName constructor is private.
        List<String> names = new ArrayList<>();
        names.add("Square");
        COSArray oneElementArray = COSArray.ofCOSNames(names);
        dictionary.setItem(COSName.LE, oneElementArray);
        // Method calls:
        String result = instance.getStartPointEndingStyle();
        // Assertions:
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, result);
    }

    @Test
    void leArrayHasTwoElementsAndReturnsStyle() throws Exception {
        // Scenario: Verifies that the correct start point ending style is returned when the LE entry is a COSArray with at least two elements and the first element is a COSName.
        // Covers branches: Branch 1 (true), Branch 2 (true)
        // Setup:
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        COSDictionary dictionary = instance.getCOSObject();
        String expectedStyle = "Circle";
        // Fix: Use COSArray.ofCOSNames to create the array with COSName elements, as COSName constructor is private.
        List<String> names = new ArrayList<>();
        names.add(expectedStyle);
        names.add("OpenArrow"); // Second element to satisfy size >= 2
        COSArray twoElementArray = COSArray.ofCOSNames(names);
        dictionary.setItem(COSName.LE, twoElementArray);
        // Method calls:
        String result = instance.getStartPointEndingStyle();
        // Assertions:
        Assertions.assertEquals(expectedStyle, result);
    }
}