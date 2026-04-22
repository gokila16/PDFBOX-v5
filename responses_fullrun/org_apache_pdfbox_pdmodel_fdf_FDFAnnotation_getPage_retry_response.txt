package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.fdf.FDFAnnotation; // Corrected import
import org.apache.pdfbox.pdmodel.fdf.FDFAnnotationText; // Added import for concrete class
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFAnnotation_getPage_Test
{
    @Test
    public void getPageReturnsCorrectValueWhenPageExists() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSNumber pageNumber = COSNumber.get("10");
        dictionary.setItem(COSName.PAGE, pageNumber); // Corrected method call
        FDFAnnotation annotation = new FDFAnnotationText(dictionary); // Corrected instantiation

        // Method calls:
        Integer result = annotation.getPage();

        // Assertions:
        Assertions.assertEquals(10, result);
    }

    @Test
    public void getPageReturnsNullWhenPageDoesNotExist() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        FDFAnnotation annotation = new FDFAnnotationText(dictionary); // Corrected instantiation

        // Method calls:
        Integer result = annotation.getPage();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getPageThrowsClassCastExceptionWhenPageValueIsNotCOSNumber() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSString nonNumber = new COSString("not a number");
        dictionary.setItem(COSName.PAGE, nonNumber); // Corrected method call
        FDFAnnotation annotation = new FDFAnnotationText(dictionary); // Corrected instantiation

        // Method calls & Assertions:
        Assertions.assertThrows(ClassCastException.class, () -> annotation.getPage());
    }
}