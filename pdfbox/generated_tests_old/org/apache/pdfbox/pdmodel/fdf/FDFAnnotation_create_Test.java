package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;

public class FDFAnnotation_create_Test {

    @Test
    public void testCreateFDFAnnotationText() {
        COSDictionary fdfDictionary = new COSDictionary();
        fdfDictionary.setItem(COSName.SUBTYPE, COSName.getPDFName(FDFAnnotationText.SUBTYPE));
        
        FDFAnnotation annotation = FDFAnnotation.create(fdfDictionary);
        
        assertTrue(annotation instanceof FDFAnnotationText, "Expected FDFAnnotationText instance");
    }

    @Test
    public void testCreateFDFAnnotationHighlight() {
        COSDictionary fdfDictionary = new COSDictionary();
        fdfDictionary.setItem(COSName.SUBTYPE, COSName.getPDFName(FDFAnnotationHighlight.SUBTYPE));
        
        FDFAnnotation annotation = FDFAnnotation.create(fdfDictionary);
        
        assertTrue(annotation instanceof FDFAnnotationHighlight, "Expected FDFAnnotationHighlight instance");
    }

    @Test
    public void testCreateFDFAnnotationLink() {
        COSDictionary fdfDictionary = new COSDictionary();
        fdfDictionary.setItem(COSName.SUBTYPE, COSName.getPDFName(FDFAnnotationLink.SUBTYPE));
        
        FDFAnnotation annotation = FDFAnnotation.create(fdfDictionary);
        
        assertTrue(annotation instanceof FDFAnnotationLink, "Expected FDFAnnotationLink instance");
    }

    @Test
    public void testCreateFDFAnnotationUnknown() {
        COSDictionary fdfDictionary = new COSDictionary();
        fdfDictionary.setItem(COSName.SUBTYPE, COSName.getPDFName("UnknownSubtype"));
        
        FDFAnnotation annotation = FDFAnnotation.create(fdfDictionary);
        
        assertTrue(annotation == null, "Expected null for unknown annotation type");
    }

    @Test
    public void testCreateFDFAnnotationNullDictionary() {
        FDFAnnotation annotation = FDFAnnotation.create(null);
        
        assertTrue(annotation == null, "Expected null when input dictionary is null");
    }
}