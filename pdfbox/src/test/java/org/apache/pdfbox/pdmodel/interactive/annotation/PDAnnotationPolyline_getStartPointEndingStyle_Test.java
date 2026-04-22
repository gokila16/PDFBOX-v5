package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationPolyline;

public class PDAnnotationPolyline_getStartPointEndingStyle_Test {

    @Test
    public void getStartPointEndingStyle_noStyleSet_returnsNone() throws Exception {
        // Scenario: Verifies that LE_NONE is returned when no start point ending style has been explicitly set.
        // Covers branches: Branch 1 (taken path: array is null), Branch 2 (not taken path: array is null makes the condition false)
        
        // Setup:
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        
        // Method calls:
        String result = instance.getStartPointEndingStyle();
        
        // Assertions:
        assertEquals(PDAnnotationLine.LE_NONE, result);
    }

    @Test
    public void getStartPointEndingStyle_styleSet_returnsCorrectStyle() throws Exception {
        // Scenario: Verifies that the correct start point ending style is returned when it has been set.
        // Covers branches: Branch 1 (not taken path: array is not null), Branch 2 (taken path: array is not null AND array.size() >= 2)
        
        // Setup:
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        String expectedStyle = "OpenArrow";
        instance.setStartPointEndingStyle(expectedStyle);
        
        // Method calls:
        String result = instance.getStartPointEndingStyle();
        
        // Assertions:
        assertEquals(expectedStyle, result);
    }
}