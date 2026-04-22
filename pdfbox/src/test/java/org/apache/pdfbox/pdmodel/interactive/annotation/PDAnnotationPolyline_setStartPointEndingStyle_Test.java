package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;

public class PDAnnotationPolyline_setStartPointEndingStyle_Test
{
    @Test
    void setStartPointEndingStyle_nullStyle_initialCall() throws Exception
    {
        // Scenario: Verifies that when a null style is provided and the LE array is not present, a new array is created with LE_NONE for both start and end styles.
        // Covers branches: Branch 1 (true), Branch 2 (true)
        // Setup: PDAnnotationPolyline instance = new PDAnnotationPolyline();
        //        String style = null;
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        String style = null;

        // Method calls: instance.setStartPointEndingStyle(style);
        instance.setStartPointEndingStyle(style);

        // Assertions: Assertions.assertEquals(org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine.LE_NONE, instance.getStartPointEndingStyle());
        //             Assertions.assertEquals(org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine.LE_NONE, instance.getEndPointEndingStyle());
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getStartPointEndingStyle());
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getEndPointEndingStyle());
    }

    @Test
    void setStartPointEndingStyle_validStyle_initialCall() throws Exception
    {
        // Scenario: Verifies that when a valid style is provided and the LE array is not present, a new array is created with the given style for start and LE_NONE for end.
        // Covers branches: Branch 1 (false), Branch 2 (true)
        // Setup: PDAnnotationPolyline instance = new PDAnnotationPolyline();
        //        String style = "test";
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        String style = "test";

        // Method calls: instance.setStartPointEndingStyle(style);
        instance.setStartPointEndingStyle(style);

        // Assertions: Assertions.assertEquals("test", instance.getStartPointEndingStyle());
        //             Assertions.assertEquals(org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine.LE_NONE, instance.getEndPointEndingStyle());
        Assertions.assertEquals("test", instance.getStartPointEndingStyle());
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getEndPointEndingStyle());
    }

    @Test
    void setStartPointEndingStyle_nullStyle_subsequentCall() throws Exception
    {
        // Scenario: Verifies that when a null style is provided and the LE array already exists and is non-empty, the existing array's first element is updated to LE_NONE.
        // Covers branches: Branch 1 (true), Branch 2 (false)
        // Setup: PDAnnotationPolyline instance = new PDAnnotationPolyline();
        //        String initialStyle = "InitialStyle";
        //        instance.setStartPointEndingStyle(initialStyle);
        //        String style = null;
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        String initialStyle = "InitialStyle";
        instance.setStartPointEndingStyle(initialStyle);
        String style = null;

        // Method calls: instance.setStartPointEndingStyle(style);
        instance.setStartPointEndingStyle(style);

        // Assertions: Assertions.assertEquals(org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine.LE_NONE, instance.getStartPointEndingStyle());
        //             Assertions.assertEquals(org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine.LE_NONE, instance.getEndPointEndingStyle());
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getStartPointEndingStyle());
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getEndPointEndingStyle());
    }

    @Test
    void setStartPointEndingStyle_validStyle_subsequentCall() throws Exception
    {
        // Scenario: Verifies that when a valid style is provided and the LE array already exists and is non-empty, the existing array's first element is updated to the new style.
        // Covers branches: Branch 1 (false), Branch 2 (false)
        // Setup: PDAnnotationPolyline instance = new PDAnnotationPolyline();
        //        String initialStyle = "InitialStyle";
        //        instance.setStartPointEndingStyle(initialStyle);
        //        String style = "newTest";
        PDAnnotationPolyline instance = new PDAnnotationPolyline();
        String initialStyle = "InitialStyle";
        instance.setStartPointEndingStyle(initialStyle);
        String style = "newTest";

        // Method calls: instance.setStartPointEndingStyle(style);
        instance.setStartPointEndingStyle(style);

        // Assertions: Assertions.assertEquals("newTest", instance.getStartPointEndingStyle());
        //             Assertions.assertEquals(org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine.LE_NONE, instance.getEndPointEndingStyle());
        Assertions.assertEquals("newTest", instance.getStartPointEndingStyle());
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getEndPointEndingStyle());
    }
}