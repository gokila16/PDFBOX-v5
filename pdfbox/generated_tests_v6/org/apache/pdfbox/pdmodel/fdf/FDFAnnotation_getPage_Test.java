package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation; // Added import for PDAnnotation

class FDFAnnotation_getPage_Test {

    @Test
    void happyPathTestGetPage() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        COSNumber pageNumber = COSNumber.get("5");
        dictionary.setItem(COSName.PAGE, pageNumber);
        PDAnnotation annot = new PDAnnotation(dictionary); // Changed Annot to PDAnnotation
        Integer retval = annot.getPage();
        Assertions.assertEquals(5, retval);
    }

    @Test
    void nullPageTestGetPage() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        PDAnnotation annot = new PDAnnotation(dictionary); // Changed Annot to PDAnnotation
        Integer retval = annot.getPage();
        Assertions.assertNull(retval);
    }

    @Test
    void nullInputTestGetPage() throws Exception {
        PDAnnotation annot = null; // Changed Annot to PDAnnotation
        Assertions.assertThrows(NullPointerException.class, () -> {
            Integer retval = null;
            retval = annot.getPage();
        });
    }
}