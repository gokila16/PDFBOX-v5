package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import java.io.IOException;

public class PDPageXYZDestination_getZoom_Test {

    @Test
    void getZoom_returnsFloatValueWhenObjectIsCOSNumber() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray(); // Violates Rule 1c
        cosArray.add(null); // Violates Rule 1c
        cosArray.add(null); // Violates Rule 1c
        cosArray.add(null); // Violates Rule 1c
        cosArray.add(null); // Violates Rule 1c
        COSNumber expectedNumber = COSNumber.get("123.45");
        cosArray.add(expectedNumber); // Violates Rule 1c
        PDPageXYZDestination instance = new PDPageXYZDestination(cosArray); // Violates Rule 7

        // Method calls:
        float result = instance.getZoom();

        // Assertions:
        Assertions.assertEquals(123.45f, result, 0.001f);
    }

    @Test
    void getZoom_returnsNegativeOneWhenObjectIsNotCOSNumber() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray(); // Violates Rule 1c
        cosArray.add(null); // Violates Rule 1c
        cosArray.add(null); // Violates Rule 1c
        cosArray.add(null); // Violates Rule 1c
        cosArray.add(null); // Violates Rule 1c
        cosArray.add(null); // Violates Rule 1c (null at index 4)
        PDPageXYZDestination instance = new PDPageXYZDestination(cosArray); // Violates Rule 7

        // Method calls:
        float result = instance.getZoom();

        // Assertions:
        Assertions.assertEquals(-1f, result, 0.001f);
    }
}