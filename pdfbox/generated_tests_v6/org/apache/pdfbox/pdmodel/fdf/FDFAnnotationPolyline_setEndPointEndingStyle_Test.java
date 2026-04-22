package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFAnnotationPolyline_setEndPointEndingStyle_Test {

    @Test
    public void setEndPointEndingStyle_validStyle() throws Exception {
        FDFAnnotationPolyline annot = new FDFAnnotationPolyline();
        String style = "test";
        annot.setEndPointEndingStyle(style);
        Assertions.assertEquals("test", annot.getEndPointEndingStyle());
    }

    @Test
    public void setEndPointEndingStyle_nullStyle() throws Exception {
        FDFAnnotationPolyline annot = new FDFAnnotationPolyline();
        String style = null;
        annot.setEndPointEndingStyle(style);
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, annot.getEndPointEndingStyle());
    }

    @Test
    public void setEndPointEndingStyle_emptyString() throws Exception {
        FDFAnnotationPolyline annot = new FDFAnnotationPolyline();
        String style = "";
        annot.setEndPointEndingStyle(style);
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, annot.getEndPointEndingStyle());
    }
}