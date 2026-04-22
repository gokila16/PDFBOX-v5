package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;

public class PDAnnotationLine_setStartPointEndingStyle_Test {

    @Test
    public void setStartPointEndingStyle_nullStyle_initialState() throws Exception {
        PDAnnotationLine instance = new PDAnnotationLine();
        String style = null;

        instance.setStartPointEndingStyle(style);
        
        // Verify the state using the public getter methods of PDAnnotationLine
        assertEquals(PDAnnotationLine.LE_NONE, instance.getStartPointEndingStyle());
        assertEquals(PDAnnotationLine.LE_NONE, instance.getEndPointEndingStyle());
    }

    @Test
    public void setStartPointEndingStyle_validStyle_initialState() throws Exception {
        PDAnnotationLine instance = new PDAnnotationLine();
        String style = "test";

        instance.setStartPointEndingStyle(style);
        
        // Verify the state using the public getter methods of PDAnnotationLine
        assertEquals("test", instance.getStartPointEndingStyle());
        assertEquals(PDAnnotationLine.LE_NONE, instance.getEndPointEndingStyle());
    }
}