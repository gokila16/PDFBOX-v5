package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFAnnotationPolyline_setStartPointEndingStyle_Test {

    @Test
    public void setStartPointEndingStyle_validStyle() throws Exception {
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline();
        instance.setStartPointEndingStyle("test");
        Assertions.assertEquals("test", instance.getStartPointEndingStyle());
    }

    @Test
    public void setStartPointEndingStyle_nullStyle() throws Exception {
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline();
        instance.setStartPointEndingStyle((String) null);
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getStartPointEndingStyle());
    }

    @Test
    public void setStartPointEndingStyle_emptyString() throws Exception {
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline();
        instance.setStartPointEndingStyle("");
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getStartPointEndingStyle());
    }
}