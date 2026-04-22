package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.fdf.FDFAnnotationPolyline;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;

public class FDFAnnotationPolyline_setEndPointEndingStyle_Test {

    @Test
    void setEndPointEndingStyle_nullStyle_initialCall() throws Exception {
        // Setup
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline();

        // Method calls
        instance.setEndPointEndingStyle((String) null);

        // Assertions
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getEndPointEndingStyle());
    }

    @Test
    void setEndPointEndingStyle_validStyle_initialCall() throws Exception {
        // Setup
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline();

        // Method calls
        instance.setEndPointEndingStyle(PDAnnotationLine.LE_CIRCLE);

        // Assertions
        Assertions.assertEquals(PDAnnotationLine.LE_CIRCLE, instance.getEndPointEndingStyle());
    }

    @Test
    void setEndPointEndingStyle_nullStyle_subsequentCall() throws Exception {
        // Setup
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline();
        instance.setEndPointEndingStyle(PDAnnotationLine.LE_SQUARE);

        // Method calls
        instance.setEndPointEndingStyle((String) null);

        // Assertions
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getEndPointEndingStyle());
    }

    @Test
    void setEndPointEndingStyle_validStyle_subsequentCall() throws Exception {
        // Setup
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline();
        instance.setEndPointEndingStyle(PDAnnotationLine.LE_SQUARE);

        // Method calls
        instance.setEndPointEndingStyle(PDAnnotationLine.LE_OPEN_ARROW);

        // Assertions
        Assertions.assertEquals(PDAnnotationLine.LE_OPEN_ARROW, instance.getEndPointEndingStyle());
    }
}