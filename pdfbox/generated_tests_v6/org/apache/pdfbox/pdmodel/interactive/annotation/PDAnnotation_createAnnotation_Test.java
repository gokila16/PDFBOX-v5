package org.apache.pdfbox.pdmodel.interactive.annotation;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotation_createAnnotation_Test {

    @Test
    public void testCreateAnnotationWithValidSubtype() throws IOException {
        COSDictionary annotDic = new COSDictionary();
        annotDic.setName(COSName.SUBTYPE, "FileAttachment");
        PDAnnotation annotation = PDAnnotation.createAnnotation(annotDic);
        Assertions.assertTrue(annotation instanceof PDAnnotationFileAttachment);
    }

    @Test
    public void testCreateAnnotationWithUnknownSubtype() throws IOException {
        COSDictionary annotDic = new COSDictionary();
        annotDic.setName(COSName.SUBTYPE, "UnknownSubtype");
        PDAnnotation annotation = PDAnnotation.createAnnotation(annotDic);
        Assertions.assertTrue(annotation instanceof PDAnnotationUnknown);
    }

    @Test
    public void testCreateAnnotationWithNullInput() throws Exception {
        Assertions.assertThrows(IOException.class, () -> PDAnnotation.createAnnotation((COSBase) null));
    }
}