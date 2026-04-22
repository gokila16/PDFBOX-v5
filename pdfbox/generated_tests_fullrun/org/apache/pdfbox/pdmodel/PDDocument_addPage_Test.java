package org.apache.pdfbox.pdmodel;

import java.util.List;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PDDocument_addPage_Test {

    @Test
    public void addPageSuccessfullyAddsPage() throws Exception {
        // Setup:
        PDDocument document = new PDDocument();
        PDPage page = new PDPage(new COSDictionary());
        // Corrected: PDPageTree does not have a size() method. Use PDDocument.getNumberOfPages().
        int initialPageCount = document.getNumberOfPages();

        // Method calls:
        document.addPage(page);

        // Assertions:
        // Corrected: PDPageTree does not have a size() method. Use PDDocument.getNumberOfPages().
        assertEquals(initialPageCount + 1, document.getNumberOfPages());
        // Corrected: PDPageTree does not have a contains() method.
        // Assuming addPage adds to the end, check the last page added.
        assertEquals(page, document.getPages().get(document.getNumberOfPages() - 1));
    }

    @Test
    public void addPageWithNullPageThrowsNullPointerException() throws Exception {
        // Setup:
        PDDocument document = new PDDocument();
        PDPage nullPage = null;

        // Method calls & Assertions:
        assertThrows(NullPointerException.class, () -> document.addPage(nullPage));
    }
}