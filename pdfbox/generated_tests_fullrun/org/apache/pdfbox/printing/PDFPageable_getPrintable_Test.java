package org.apache.pdfbox.printing;

import java.awt.RenderingHints;
import java.awt.print.Printable;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.IndexOutOfBoundsException;

public class PDFPageable_getPrintable_Test {

    @Test
    public void getPrintableThrowsIndexOutOfBoundsExceptionWhenIndexIsTooHigh() throws Exception {
        // Setup:
        // Create an empty PDDocument to ensure numberOfPages is 0, as per the test plan's assumption.
        try (PDDocument document = new PDDocument()) {
            PDFPageable instance = new PDFPageable(document);
            int i = 0;

            // Method calls & Assertions:
            Assertions.assertThrows(IndexOutOfBoundsException.class, () -> instance.getPrintable(i));
        }
    }

    @Test
    public void getPrintableReturnsPDFPrintableWhenIndexIsInBounds() throws Exception {
        // Setup:
        // Create a PDDocument with one page to ensure numberOfPages is 1, as per the test plan's assumption.
        try (PDDocument document = new PDDocument()) {
            document.addPage(new PDPage()); // Add one page to make numberOfPages = 1
            PDFPageable instance = new PDFPageable(document);
            int i = 0;

            // Method calls:
            // This call is expected to return a Printable, not throw an exception,
            // based on the "implicitly 1 page" assumption for this test.
            Printable result = instance.getPrintable(i);

            // Assertions:
            Assertions.assertNotNull(result);
            Assertions.assertInstanceOf(PDFPrintable.class, result);
        }
    }
}