package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import java.io.IOException;
import java.util.Calendar;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.FDFAnnotationCaret;
import org.apache.pdfbox.pdmodel.interactive.annotation.FDFAnnotationCircle;
import org.apache.pdfbox.pdmodel.interactive.annotation.FDFAnnotationFreeText;
import org.apache.pdfbox.pdmodel.interactive.annotation.FDFAnnotationInk;
import org.apache.pdfbox.pdmodel.interactive.annotation.FDFAnnotationLine;
import org.apache.pdfbox.pdmodel.interactive.annotation.FDFAnnotationPolygon;
import org.apache.pdfbox.pdmodel.interactive.annotation.FDFAnnotationPolyline;
import org.apache.pdfbox.pdmodel.interactive.annotation.FDFAnnotationSquare;
import org.apache.pdfbox.pdmodel.interactive.annotation.FDFAnnotationText;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

public class FDFAnnotation_create_Test {

    @Test
    public void testCreateFDFAnnotationText() throws Exception {
        COSDictionary fdfDic = new COSDictionary();
        fdfDic.setName(COSName.SUBTYPE, "Text");
        FDFAnnotationText result = (FDFAnnotationText) FDFAnnotation.create(fdfDic);
        Assertions.assertTrue(result instanceof FDFAnnotationText);
    }

    @Test
    public void testCreateFDFAnnotationNull() throws Exception {
        Executable executable = () -> FDFAnnotation.create((COSDictionary) null);
        Assertions.assertThrows(NullPointerException.class, executable);
    }

    @Test
    public void testCreateFDFAnnotationUnknownSubtype() throws Exception {
        COSDictionary fdfDic = new COSDictionary();
        fdfDic.setName(COSName.SUBTYPE, "UnknownSubtype");
        FDFAnnotationText result = (FDFAnnotationText) FDFAnnotation.create(fdfDic);
        Assertions.assertNull(result);
    }
}