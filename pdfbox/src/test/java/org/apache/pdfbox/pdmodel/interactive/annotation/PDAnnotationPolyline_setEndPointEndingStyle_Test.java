package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotationPolyline_setEndPointEndingStyle_Test {

    @Test
    void setEndPointEndingStyle_nullStyle_initialNullArray() throws Exception {
        // Scenario: The style parameter is null, and the LE array is initially null (default state).
        // Covers branches: Branch 1 (true, style == null), Branch 2 (true, array == null)
        // Setup:
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        String style = null;
        // Method calls:
        instance.setEndPointEndingStyle(style);
        // Assertions:
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getStartPointEndingStyle());
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getEndPointEndingStyle());
    }

    @Test
    void setEndPointEndingStyle_validStyle_initialNullArray() throws Exception {
        // Scenario: The style parameter is a valid string, and the LE array is initially null (default state).
        // Covers branches: Branch 1 (false, style != null), Branch 2 (true, array == null)
        // Setup:
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        String style = "test";
        // Method calls:
        instance.setEndPointEndingStyle(style);
        // Assertions:
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getStartPointEndingStyle());
        Assertions.assertEquals("test", instance.getEndPointEndingStyle());
    }

    @Test
    void setEndPointEndingStyle_nullStyle_initialTwoElementsArray() throws Exception {
        // Scenario: The style parameter is null, and the LE array initially contains two elements.
        // Covers branches: Branch 1 (true, style == null), Branch 2 (false, array.size() >= 2)
        // Setup:
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        // Create an initial array with two elements using allowed methods
        instance.setStartPointEndingStyle("StartStyle");
        instance.setEndPointEndingStyle("OriginalEndStyle");
        String style = null;
        // Method calls:
        instance.setEndPointEndingStyle(style);
        // Assertions:
        Assertions.assertEquals("StartStyle", instance.getStartPointEndingStyle());
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getEndPointEndingStyle());
    }

    @Test
    void setEndPointEndingStyle_validStyle_initialTwoElementsArray() throws Exception {
        // Scenario: The style parameter is a valid string, and the LE array initially contains two elements.
        // Covers branches: Branch 1 (false, style != null), Branch 2 (false, array.size() >= 2)
        // Setup:
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        // Create an initial array with two elements using allowed methods
        instance.setStartPointEndingStyle("StartStyle");
        instance.setEndPointEndingStyle("OriginalEndStyle");
        String style = "test";
        // Method calls:
        instance.setEndPointEndingStyle(style);
        // Assertions:
        Assertions.assertEquals("StartStyle", instance.getStartPointEndingStyle());
        Assertions.assertEquals("test", instance.getEndPointEndingStyle());
    }
}