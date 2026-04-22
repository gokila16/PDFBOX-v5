package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;

public class FDFAnnotationPolyline_setStartPointEndingStyle_Test
{
    @Test
    void setStartPointEndingStyle_nullStyle_initialCall() throws Exception
    {
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline();
        instance.setStartPointEndingStyle(null);
        assertEquals(PDAnnotationLine.LE_NONE, instance.getStartPointEndingStyle());
    }

    @Test
    void setStartPointEndingStyle_validStyle_initialCall() throws Exception
    {
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline();
        String style = "Square";
        instance.setStartPointEndingStyle(style);
        assertEquals("Square", instance.getStartPointEndingStyle());
    }

    @Test
    void setStartPointEndingStyle_nullStyle_subsequentCall() throws Exception
    {
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline();
        String initialStyle = "Circle";
        instance.setStartPointEndingStyle(initialStyle); // First call to create the COSArray
        instance.setStartPointEndingStyle(null);
        assertEquals(PDAnnotationLine.LE_NONE, instance.getStartPointEndingStyle());
    }

    @Test
    void setStartPointEndingStyle_validStyle_subsequentCall() throws Exception
    {
        FDFAnnotationPolyline instance = new FDFAnnotationPolyline();
        String initialStyle = "OpenArrow";
        instance.setStartPointEndingStyle(initialStyle); // First call to create the COSArray
        String newStyle = "ClosedArrow";
        instance.setStartPointEndingStyle(newStyle);
        assertEquals("ClosedArrow", instance.getStartPointEndingStyle());
    }
}