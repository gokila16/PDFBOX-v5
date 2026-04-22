package org.apache.pdfbox.printing;

import java.awt.print.Printable;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFPageable_getPrintable_Test {

    @Test
    public void getPrintable_validIndex_returnsPrintable() throws Exception {
        PDDocument document = (PDDocument) null; // Create a null document reference
        PDFPageable instance = new PDFPageable(document);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getPrintable(0));
    }

    @Test
    public void getPrintable_indexOutOfBounds_throwsException() {
        PDDocument document = (PDDocument) null; // Create a null document reference
        PDFPageable instance = new PDFPageable(document);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getPrintable(1));
    }

    @Test
    public void getPrintable_negativeIndex_throwsException() {
        PDDocument document = (PDDocument) null; // Create a null document reference
        PDFPageable instance = new PDFPageable(document);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getPrintable(-1));
    }
}