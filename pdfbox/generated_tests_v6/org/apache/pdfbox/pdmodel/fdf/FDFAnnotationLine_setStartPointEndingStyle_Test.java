package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFAnnotationLine_setStartPointEndingStyle_Test {

    @Test
    public void setStartPointEndingStyle_validStyle() throws Exception {
        PDAnnotationLine instance = new PDAnnotationLine();
        String style = "test";
        instance.setStartPointEndingStyle(style);
        Assertions.assertEquals("test", instance.getStartPointEndingStyle());
    }

    @Test
    public void setStartPointEndingStyle_nullStyle() throws Exception {
        PDAnnotationLine instance = new PDAnnotationLine();
        String style = null;
        instance.setStartPointEndingStyle(style);
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getStartPointEndingStyle());
    }

    @Test
    public void setStartPointEndingStyle_emptyString() throws Exception {
        PDAnnotationLine instance = new PDAnnotationLine();
        String style = "";
        instance.setStartPointEndingStyle(style);
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getStartPointEndingStyle());
    }
}