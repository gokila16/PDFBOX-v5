package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.apache.pdfbox.pdmodel.fdf.FDFAnnotationLine;

public class FDFAnnotationLine_setEndPointEndingStyle_Test {

    @Test
    public void setEndPointEndingStyle_nullStyle_noExistingArray() throws Exception {
        // Setup:
        FDFAnnotationLine instance = new FDFAnnotationLine();
        // Method calls:
        instance.setEndPointEndingStyle(null);
        // Assertions:
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getEndPointEndingStyle());
    }

    @Test
    public void setEndPointEndingStyle_validStyle_noExistingArray() throws Exception {
        // Setup:
        FDFAnnotationLine instance = new FDFAnnotationLine();
        String style = "Square";
        // Method calls:
        instance.setEndPointEndingStyle(style);
        // Assertions:
        Assertions.assertEquals("Square", instance.getEndPointEndingStyle());
    }

    @Test
    public void setEndPointEndingStyle_validStyle_existingArray() throws Exception {
        // Setup:
        FDFAnnotationLine instance = new FDFAnnotationLine();
        String initialStyle = "OpenArrow";
        instance.setEndPointEndingStyle(initialStyle); // This call creates the COSArray for LE
        String style = "ClosedArrow";
        // Method calls:
        instance.setEndPointEndingStyle(style);
        // Assertions:
        Assertions.assertEquals("ClosedArrow", instance.getEndPointEndingStyle());
    }

    @Test
    public void setEndPointEndingStyle_nullStyle_existingArray() throws Exception {
        // Setup:
        FDFAnnotationLine instance = new FDFAnnotationLine();
        String initialStyle = "OpenArrow";
        instance.setEndPointEndingStyle(initialStyle); // This call creates the COSArray for LE
        // Method calls:
        instance.setEndPointEndingStyle(null);
        // Assertions:
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getEndPointEndingStyle());
    }
}